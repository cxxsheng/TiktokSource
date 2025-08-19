package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.convergence.scheduler.PriorityRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.scheduler.Scheduler;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iZc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1251890iZc implements Scheduler {
    public final Executor LIZ;
    public final Thread LIZIZ;

    public C1251890iZc(ExecutorC1251970iZk executor) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.LIZ = executor;
        Thread looperThread = ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        Intrinsics.checkNotNullExpressionValue(looperThread, "getThread(...)");
        this.LIZIZ = looperThread;
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.scheduler.Scheduler
    public final boolean scheduling(int i, PriorityRunnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (Intrinsics.areEqual(this.LIZIZ, ThreadMethodProxy.currentThread())) {
            this.LIZ.execute(runnable);
            return true;
        }
        return false;
    }
}
