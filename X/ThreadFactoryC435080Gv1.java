package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0Gv1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class ThreadFactoryC435080Gv1 implements ThreadFactory {
    public final AtomicInteger a = new AtomicInteger();
    public final String b;

    public ThreadFactoryC435080Gv1(String str) {
        this.b = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        int iIncrementAndGet = this.a.incrementAndGet();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("btm-");
        sb.append(this.b);
        sb.append('-');
        sb.append(iIncrementAndGet);
        TransmitThread transmitThread = new TransmitThread(runnable, StringBuilderCache.release(sb));
        if (transmitThread.isDaemon()) {
            transmitThread.setDaemon(false);
        }
        if (transmitThread.getPriority() != 5) {
            ThreadMethodProxy.setPriority(transmitThread, 5);
        }
        return transmitThread;
    }
}
