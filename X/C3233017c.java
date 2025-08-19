package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;

@ABKey("jsb2_internal_init_permission_config")
/* renamed from: X.017c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3233017c {
    public static boolean LIZ() {
        Object objCreateFailure;
        try {
            objCreateFailure = Boolean.valueOf(C385001Uv.LJ("ab_repo_cold_boot").LIZ("jsb2_internal_init_permission_config", "com/ss/android/ugc/aweme/bullet/experiments/Jsb2InitPermissionConfigInternal", "ExpGroup2", false));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bul.exp4.Jsb2InitPermissionConfigInternal", "ena", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = bool;
        }
        return ((Boolean) objCreateFailure).booleanValue();
    }
}
