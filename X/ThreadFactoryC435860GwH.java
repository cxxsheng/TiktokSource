package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0GwH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class ThreadFactoryC435860GwH implements ThreadFactory {
    public static final AtomicInteger d = new AtomicInteger(1);
    public final ThreadGroup a;
    public final AtomicInteger b = new AtomicInteger(1);
    public final String c;

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        ThreadGroup threadGroup = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.c);
        sb.append(this.b.getAndIncrement());
        TransmitThread transmitThread = new TransmitThread(threadGroup, runnable, StringBuilderCache.release(sb), 0L);
        if (transmitThread.isDaemon()) {
            transmitThread.setDaemon(false);
        }
        if (transmitThread.getPriority() != 5) {
            ThreadMethodProxy.setPriority(transmitThread, 5);
        }
        return transmitThread;
    }

    public ThreadFactoryC435860GwH(String str) {
        ThreadGroup threadGroup;
        SecurityManager securityManager = System.getSecurityManager();
        if (securityManager != null) {
            threadGroup = securityManager.getThreadGroup();
        } else {
            threadGroup = ThreadMethodProxy.currentThread().getThreadGroup();
        }
        this.a = threadGroup;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb.append(d.getAndIncrement());
        sb.append('-');
        this.c = StringBuilderCache.release(sb);
    }
}
