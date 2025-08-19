package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dqx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2272841Dqx<R> extends AbstractRunnableC2272891Dr2<R> {
    public CallbackRunnable _d_p;
    public final Function0<? extends R> h;

    @Override // X.AbstractRunnableC2272891Dr2
    public final R LJFF() {
        return this.h.invoke();
    }

    @Override // X.AbstractRunnableC2272891Dr2, java.lang.Runnable
    public final void run() {
        C1150804Vj c1150804Vj;
        if (this.d != 1) {
            return;
        }
        this.d = 2;
        try {
            this.b = LJFF();
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.su.nor22", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        R r = this.b;
        int i = 5;
        if (r == null) {
            this.d = 5;
            return;
        }
        if (!(r instanceof C1150804Vj) && 0 == 0) {
            this.d = 4;
            return;
        }
        if (r instanceof C1150804Vj) {
            this.f.incrementAndGet();
            R r2 = this.b;
            if ((r2 instanceof C1150804Vj) && (c1150804Vj = (C1150804Vj) r2) != null) {
                Boolean boolValueOf = Boolean.valueOf(c1150804Vj.LIZ);
                if (boolValueOf.booleanValue()) {
                    boolValueOf.booleanValue();
                    this.e.incrementAndGet();
                }
            }
        } else {
            i = 4;
        }
        this.d = i;
    }

    public C2272841Dqx(Function0<? extends R> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.h = action;
        String simpleName = action.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        this.g = simpleName;
    }
}
