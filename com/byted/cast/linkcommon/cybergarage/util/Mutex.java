package com.byted.cast.linkcommon.cybergarage.util;

/* loaded from: classes43.dex */
public class Mutex {
    public boolean syncLock;

    public synchronized void unlock() {
        this.syncLock = false;
        notifyAll();
    }

    public synchronized void lock() {
        while (this.syncLock) {
            try {
                wait();
            } catch (Exception e) {
                Debug.warning(e);
            }
        }
        this.syncLock = true;
    }
}
