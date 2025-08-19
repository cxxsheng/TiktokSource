package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;

@ABKey("tempo_skeleton")
/* renamed from: X.016r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3222016r {
    public static final int LIZ;

    static {
        Object objCreateFailure;
        try {
            objCreateFailure = Integer.valueOf(ABManager.getInstance().getIntValue(true, "tempo_skeleton", 31744, 0));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.tem1.ba.TempoSkeletonExperiment", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = 0;
        }
        LIZ = ((Number) objCreateFailure).intValue();
    }
}
