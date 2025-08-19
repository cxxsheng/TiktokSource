package X;

import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gy8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class ThreadFactoryC437010Gy8 implements ThreadFactory {
    public static final AtomicInteger d = new AtomicInteger(1);
    public final ThreadGroup a;
    public final AtomicInteger b;
    public final String c;

    public ThreadFactoryC437010Gy8(String namePrefix) {
        Intrinsics.checkNotNullParameter(namePrefix, "namePrefix");
        ThreadGroup threadGroup = ThreadMethodProxy.currentThread().getThreadGroup();
        if (threadGroup == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.ThreadGroup");
        }
        this.a = threadGroup;
        this.b = new AtomicInteger(1);
        this.c = namePrefix + "-pool-" + d.getAndIncrement() + "-thread-";
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        TransmitThread transmitThread = new TransmitThread(this.a, runnable, Intrinsics.stringPlus(this.c, Integer.valueOf(this.b.getAndIncrement())), 0L);
        if (transmitThread.isDaemon()) {
            transmitThread.setDaemon(false);
        }
        if (transmitThread.getPriority() != 5) {
            ThreadMethodProxy.setPriority(transmitThread, 5);
        }
        return transmitThread;
    }
}
