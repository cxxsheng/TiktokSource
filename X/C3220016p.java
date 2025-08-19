package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;

@ABKey("ddpf_anr_freemem_adjust_gc")
/* renamed from: X.016p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3220016p {
    public static int LIZ() {
        Object objCreateFailure;
        try {
            objCreateFailure = Integer.valueOf(ABManager.getInstance().getIntValue(true, "ddpf_anr_freemem_adjust_gc", 31744, 0));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dp.sce5.anr8", "hea7levcon10", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = 0;
        }
        return ((Number) objCreateFailure).intValue();
    }
}
