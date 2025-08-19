package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;

@ABKey("ec_mall_preload_execute_opt")
/* renamed from: X.0177, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0177 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(int i) {
        Object objCreateFailure;
        try {
            boolean z = true;
            if (ABManager.getInstance().getIntValue(true, "ec_mall_preload_execute_opt", 31744, 0) != i) {
                z = false;
            }
            objCreateFailure = Boolean.valueOf(z);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ab.ECMallPreloadExecuteOpt", "ishit", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Boolean bool = (Boolean) objCreateFailure;
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }
}
