package X;

import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08zy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2343108zy {
    public static final void LIZ(String serviceName, Function1<? super C2343008zx, Unit> function1) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        try {
            C2343008zx c2343008zx = new C2343008zx();
            if (function1 != null) {
                function1.invoke(c2343008zx);
            }
            C1285320jRX c1285320jRX = new C1285320jRX();
            c1285320jRX.LIZ = serviceName;
            c1285320jRX.LIZJ = c2343008zx.LIZ;
            c1285320jRX.LIZLLL = c2343008zx.LIZIZ;
            c1285320jRX.LJ = null;
            ApmAgent.monitorEvent(new C1285280jRT(c1285320jRX));
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lon.lan.ut.apm2", "moe", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1869exceptionOrNullimpl(objCreateFailure);
    }
}
