package X;

import android.os.Process;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.ThreadFactory;

/* renamed from: X.0jR3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class ThreadFactoryC1285020jR3 implements ThreadFactory {
    public final String a;
    public InterfaceC1286320jT9 b;

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(final Runnable runnable) {
        return new TransmitThread(new Runnable() { // from class: X.0jQs
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws SecurityException, IllegalArgumentException {
                Process.setThreadPriority(10);
                InterfaceC1286320jT9 interfaceC1286320jT9 = this.b.b;
                if (interfaceC1286320jT9 != null) {
                    interfaceC1286320jT9.LIZ(ThreadMethodProxy.currentThread().getId());
                }
                try {
                    Runnable runnable2 = runnable;
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.mon.uti.thr2.inn1.ApmInnerThreadFactory$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    C1286230jT0.LIZ.LIZ(th, "APM_INNER_ERROR_async_task");
                    this.b.getClass();
                }
            }
        }, this.a);
    }

    public ThreadFactoryC1285020jR3(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("APM_");
        sb.append(str);
        this.a = StringBuilderCache.release(sb);
    }
}
