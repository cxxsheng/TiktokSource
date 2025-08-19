package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18UT, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18UT<T> {
    public final Function0<T> LIZ;
    public Function0<Unit> LIZIZ;
    public Function1<? super T, Unit> LIZJ;

    public final T LIZ() {
        Object objCreateFailure;
        Function0<Unit> function0 = this.LIZIZ;
        if (function0 != null) {
            try {
                objCreateFailure = function0.invoke();
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.com1.spl.mon.mon20", "app1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
        T tInvoke = this.LIZ.invoke();
        Function1<? super T, Unit> function1 = this.LIZJ;
        if (function1 != null) {
            try {
                function1.invoke(tInvoke);
                Result.m1866constructorimpl(Unit.INSTANCE);
                return tInvoke;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.ie.u.aw.com1.spl.mon.mon20", "app1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
            }
        }
        return tInvoke;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C18UT(Function0<? extends T> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.LIZ = action;
    }
}
