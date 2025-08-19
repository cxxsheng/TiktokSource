package X;

import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Scheduler;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02ZR, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02ZR {
    public final int LIZ;
    public final Scheduler LIZIZ;
    public final AtomicInteger LIZJ;

    public C02ZR() {
        Scheduler scheduler = Schedulers.computation();
        Intrinsics.checkNotNullParameter(scheduler, "scheduler");
        this.LIZ = 10;
        this.LIZIZ = scheduler;
        this.LIZJ = new AtomicInteger(0);
    }

    public final void LIZ(final Function0<Unit> runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (this.LIZJ.get() > this.LIZ) {
            runnable.invoke();
        } else {
            Intrinsics.checkNotNullExpressionValue(this.LIZIZ.scheduleDirect(new Runnable(this, runnable) { // from class: X.02ZQ
                public CallbackRunnable _d_p;
                public final Function0<Unit> a;
                public final /* synthetic */ C02ZR b;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        try {
                            this.a.invoke();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.hom.tab.bac33", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            ECExceptionMonitor.ensureNotReachHere(e);
                        }
                    } finally {
                        this.b.LIZJ.decrementAndGet();
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(runnable, "realRunnable");
                    this.b = this;
                    this.a = runnable;
                    this.LIZJ.incrementAndGet();
                }
            }), "scheduleDirect(...)");
        }
    }
}
