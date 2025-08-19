package X;

import com.GlobalProxyLancet;
import com.bytedance.android.sdk.bdticketguard.NonRetryableException;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Voy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C813530Voy<T> {
    public final ScheduledExecutorService LIZ;
    public final int LIZIZ;
    public final long LIZJ;
    public final Function1<Integer, T> LIZLLL;
    public final Function3<Result<? extends T>, Integer, Boolean, Unit> LJ;

    public final synchronized void LIZ(final int i) {
        Object objCreateFailure;
        boolean z = true;
        try {
            objCreateFailure = this.LIZLLL.invoke(Integer.valueOf(i));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sd.bdticketguard.uti.RetryExecutor", "exeta", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1873isSuccessimpl(objCreateFailure)) {
            Function3<Result<? extends T>, Integer, Boolean, Unit> function3 = this.LJ;
            if (function3 != null) {
                function3.invoke(Result.m1865boximpl(objCreateFailure), Integer.valueOf(i), Boolean.TRUE);
            }
            this.LIZ.shutdown();
        } else {
            if ((Result.m1869exceptionOrNullimpl(objCreateFailure) == null || (!(r0 instanceof NonRetryableException))) && i < this.LIZIZ - 1) {
                z = false;
            }
            Function3<Result<? extends T>, Integer, Boolean, Unit> function32 = this.LJ;
            if (function32 != null) {
                function32.invoke(Result.m1865boximpl(objCreateFailure), Integer.valueOf(i), Boolean.valueOf(z));
            }
            if (!z) {
                this.LIZ.schedule(new Runnable() { // from class: X.0Vox
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LIZ(i + 1);
                    }
                }, this.LIZJ, TimeUnit.MILLISECONDS);
            } else {
                this.LIZ.shutdown();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C813530Voy(long j, int i, long j2, Function1<? super Integer, ? extends T> function1, Function3<? super Result<? extends T>, ? super Integer, ? super Boolean, Unit> function3) {
        this.LIZIZ = i;
        this.LIZJ = j2;
        this.LIZLLL = function1;
        this.LJ = function3;
        ScheduledExecutorService scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor();
        Intrinsics.checkExpressionValueIsNotNull(scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor, "Executors.newSingleThreadScheduledExecutor()");
        this.LIZ = scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor;
        if (j >= 0) {
            if (i > 0) {
                if (j2 >= 0) {
                    return;
                }
                "Retry interval must be non-negative".toString();
                throw new IllegalArgumentException("Retry interval must be non-negative");
            }
            "Max attempts must be positive".toString();
            throw new IllegalArgumentException("Max attempts must be positive");
        }
        "Initial delay must be non-negative".toString();
        throw new IllegalArgumentException("Initial delay must be non-negative");
    }
}
