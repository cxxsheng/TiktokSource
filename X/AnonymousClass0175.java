package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;

@ABKey("ezpermission_callback_when_result_empty")
/* renamed from: X.0175, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0175 {
    public static boolean LIZ = true;
    public static final boolean LIZIZ;

    static {
        Object objCreateFailure;
        boolean zBooleanValue = true;
        try {
            objCreateFailure = Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ezpermission_callback_when_result_empty", 31744, true));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.ez.ex.PermissionResultOptimizeAB", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Boolean bool = (Boolean) objCreateFailure;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        }
        LIZIZ = zBooleanValue;
    }
}
