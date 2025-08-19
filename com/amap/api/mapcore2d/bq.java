package com.amap.api.mapcore2d;

import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* loaded from: classes41.dex */
public class bq {
    public Thread[] a;

    public void a() {
        try {
            for (Thread thread : this.a) {
                thread.setDaemon(true);
                ThreadMethodProxy.start(thread);
            }
        } catch (Throwable th) {
            cm.a(th, "ThreadPool", "start");
        }
    }

    public void b() {
        Thread[] threadArr = this.a;
        if (threadArr == null) {
            return;
        }
        int length = threadArr.length;
        for (int i = 0; i < length; i++) {
            this.a[i].interrupt();
            this.a[i] = null;
        }
        this.a = null;
    }

    public bq(int i, Runnable runnable, Runnable runnable2) {
        this.a = new Thread[i];
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 == 0 && i > 1) {
                this.a[i2] = new TransmitThread(runnable);
            } else {
                this.a[i2] = new TransmitThread(runnable2);
            }
        }
    }
}
