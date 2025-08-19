package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;

@ABKey("offline_comment_cache")
/* renamed from: X.0178, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0178 {
    public static boolean LIZ() {
        Object objCreateFailure;
        try {
            objCreateFailure = Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "offline_comment_cache", 31744, false));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.off17", "isena", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Boolean bool = (Boolean) objCreateFailure;
        if (bool == null) {
            return true;
        }
        return bool.booleanValue();
    }
}
