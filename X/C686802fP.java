package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02fP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C686802fP {
    public static final C400820Fgr LIZ(ABManager aBManager) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(aBManager, "<this>");
        try {
            if (!C686702fO.LIZ) {
                C686702fO.LIZIZ = (C400820Fgr) ABManager.getInstance().getValue(true, "switch_to_https", 31744, C400820Fgr.class);
                C686702fO.LIZ = true;
            }
            objCreateFailure = C686702fO.LIZIZ;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.swi14", "obtswthttexp5", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (C400820Fgr) objCreateFailure;
    }
}
