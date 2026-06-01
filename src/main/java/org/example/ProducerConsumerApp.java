package org.example;

import java.util.LinkedList;
import java.util.Queue;

public class ProducerConsumerApp {
    private static class SynchronizedBuffer {
        private final Queue<Integer> queue = new LinkedList<>();
        private final int capacity;

        public SynchronizedBuffer(int capacity) { this.capacity = capacity; }

        public synchronized void produce(int value) throws InterruptedException {
            while (queue.size() == capacity) wait();
            queue.add(value);
            System.out.println("-> Produced: " + value);
            notifyAll();
        }

        public synchronized int consume() throws InterruptedException {
            while (queue.isEmpty()) wait();
            int value = queue.poll();
            System.out.println("<- Consumed: " + value);
            notifyAll();
            return value;
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Project 3: Producer-Consumer Thread Coordination ===");
        SynchronizedBuffer buffer = new SynchronizedBuffer(2);

        Thread producer = new Thread(() -> {
            try { for (int i = 1; i <= 5; i++) { buffer.produce(i); Thread.sleep(100); } }
            catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        });

        Thread consumer = new Thread(() -> {
            try { for (int i = 1; i <= 5; i++) { buffer.consume(); Thread.sleep(300); } }
            catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        });

        producer.start();
        consumer.start();
    }
}
