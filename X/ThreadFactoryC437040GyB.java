package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import java.util.concurrent.ThreadFactory;

/* renamed from: X.0GyB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class ThreadFactoryC437040GyB implements ThreadFactory {
    public final InterfaceC437060GyD a;
    public int b;

    public ThreadFactoryC437040GyB(C437070GyE c437070GyE) {
        this.a = c437070GyE;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final synchronized Thread newThread(final Runnable runnable) {
        TransmitThread transmitThread;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("platform-io");
        sb.append("-thread-");
        sb.append(this.b);
        final String strRelease = StringBuilderCache.release(sb);
        transmitThread = new TransmitThread(runnable, strRelease) { // from class: X.0GyC
            public CallbackRunnable _d_p;

            @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
            public final void run() {
                try {
                    StackCarrier.replay((IContextGetter) this);
                    if (this.u.a != null) {
                        try {
                            super.run();
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.pla.thr2.DefaultThreadFactory$1", "com_bytedance_platform_thread_DefaultThreadFactory$1_fork_by_async_run", "java/lang/Throwable", ProfileManager.VERSION);
                            ((C437070GyE) this.u.a).getClass();
                        }
                    } else {
                        super.run();
                    }
                } finally {
                    StackCarrier.restore((IContextGetter) this);
                }
            }
        };
        this.b++;
        return transmitThread;
    }
}
