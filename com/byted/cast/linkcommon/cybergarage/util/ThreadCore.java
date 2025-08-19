package com.byted.cast.linkcommon.cybergarage.util;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* loaded from: classes43.dex */
public class ThreadCore implements Runnable {
    public CallbackRunnable _d_p;
    public Thread mThreadObject;

    @Override // java.lang.Runnable
    public void run() {
    }

    public Thread getThreadObject() {
        return this.mThreadObject;
    }

    public void restart() {
        stop();
        start();
    }

    public boolean isRunnable() {
        if (ThreadMethodProxy.currentThread() == getThreadObject()) {
            return true;
        }
        return false;
    }

    public void stop() {
        Thread threadObject = getThreadObject();
        if (threadObject != null) {
            threadObject.interrupt();
            setThreadObject(null);
        }
    }

    public void start() {
        if (getThreadObject() == null) {
            TransmitThread transmitThread = new TransmitThread(this, "Cyber.ThreadCore");
            setThreadObject(transmitThread);
            ThreadMethodProxy.start(transmitThread);
        }
    }

    public void setThreadObject(Thread thread) {
        this.mThreadObject = thread;
    }
}
