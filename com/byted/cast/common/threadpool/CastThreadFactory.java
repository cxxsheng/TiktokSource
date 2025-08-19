package com.byted.cast.common.threadpool;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes3.dex */
public class CastThreadFactory implements ThreadFactory {
    public final ThreadGroup mGroup;
    public final String mNamePrefix;
    public final AtomicInteger mThreadNumber = new AtomicInteger(1);

    public String getNamePrefix() {
        return this.mNamePrefix;
    }

    public CastThreadFactory(String str) {
        ThreadGroup threadGroup;
        SecurityManager securityManager = System.getSecurityManager();
        if (securityManager != null) {
            threadGroup = securityManager.getThreadGroup();
        } else {
            threadGroup = ThreadMethodProxy.currentThread().getThreadGroup();
        }
        this.mGroup = threadGroup;
        this.mNamePrefix = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        ThreadGroup threadGroup = this.mGroup;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ByteCast#");
        sb.append(this.mNamePrefix);
        sb.append("#");
        sb.append(this.mThreadNumber.getAndIncrement());
        TransmitThread transmitThread = new TransmitThread(threadGroup, runnable, StringBuilderCache.release(sb), 0L);
        if (transmitThread.isDaemon()) {
            transmitThread.setDaemon(false);
        }
        if (transmitThread.getPriority() != 5) {
            ThreadMethodProxy.setPriority(transmitThread, 5);
        }
        return transmitThread;
    }
}
