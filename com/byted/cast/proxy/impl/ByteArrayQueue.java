package com.byted.cast.proxy.impl;

/* loaded from: classes3.dex */
public class ByteArrayQueue {
    public int leftPointer;
    public int length;
    public byte[] queue;
    public int rightPointer;
    public int size;

    public int size() {
        return this.size;
    }

    public void clear() {
        this.leftPointer = 0;
        this.rightPointer = 0;
        this.size = 0;
    }

    public byte poll() throws InterruptedException {
        while (true) {
            int i = this.size;
            if (i <= 0) {
                try {
                    Thread.sleep(200L);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            } else {
                byte[] bArr = this.queue;
                int i2 = this.leftPointer;
                byte b = bArr[i2];
                int i3 = i2 + 1;
                this.leftPointer = i3;
                this.leftPointer = i3 % this.length;
                this.size = i - 1;
                return b;
            }
        }
    }

    public ByteArrayQueue(int i) {
        this.queue = new byte[i];
        this.length = i;
    }

    public void offer(byte b) throws InterruptedException {
        while (true) {
            int i = this.size;
            int i2 = this.length;
            if (i >= i2) {
                try {
                    Thread.sleep(200L);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            } else {
                byte[] bArr = this.queue;
                int i3 = this.rightPointer;
                bArr[i3] = b;
                int i4 = i3 + 1;
                this.rightPointer = i4;
                this.rightPointer = i4 % i2;
                this.size = i + 1;
                return;
            }
        }
    }
}
