package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.platform.godzilla.thread.UncaughtThrowableStrategy;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0Gwx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class ThreadFactoryC436280Gwx implements ThreadFactory {
    public final String a;
    public final UncaughtThrowableStrategy b;
    public final ThreadGroup c;
    public final AtomicInteger d = new AtomicInteger(1);

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(final Runnable runnable) {
        final ThreadGroup threadGroup = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.a);
        sb.append(this.d.getAndIncrement());
        final String strRelease = StringBuilderCache.release(sb);
        TransmitThread transmitThread = new TransmitThread(threadGroup, runnable, strRelease) { // from class: X.0Gwz
            public CallbackRunnable _d_p;

            @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
            public final void run() {
                try {
                    StackCarrier.replay((IContextGetter) this);
                    if (this.u.b != null) {
                        try {
                            super.run();
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.pla.god.thr2.DefaultThreadFactory$1", "com_bytedance_platform_godzilla_thread_DefaultThreadFactory$1_fork_by_async_run", "java/lang/Throwable", ProfileManager.VERSION);
                            this.u.b.handle(th);
                        }
                    } else {
                        super.run();
                    }
                } finally {
                    StackCarrier.restore((IContextGetter) this);
                }
            }
        };
        if (transmitThread.isDaemon()) {
            transmitThread.setDaemon(false);
        }
        if (transmitThread.getPriority() != 5) {
            ThreadMethodProxy.setPriority(transmitThread, 5);
        }
        return transmitThread;
    }

    public ThreadFactoryC436280Gwx(String str, UncaughtThrowableStrategy uncaughtThrowableStrategy) {
        ThreadGroup threadGroup;
        SecurityManager securityManager = System.getSecurityManager();
        if (securityManager != null) {
            threadGroup = securityManager.getThreadGroup();
        } else {
            threadGroup = ThreadMethodProxy.currentThread().getThreadGroup();
        }
        this.c = threadGroup;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("-thread-");
        this.a = StringBuilderCache.release(sb);
        this.b = uncaughtThrowableStrategy;
    }
}
