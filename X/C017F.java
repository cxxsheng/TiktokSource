package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;

@SettingsKey("ad_log_file_switch")
/* renamed from: X.017F, reason: invalid class name */
/* loaded from: classes.dex */
public final class C017F {
    @JvmStatic
    public static final boolean LIZ() {
        Object objCreateFailure;
        try {
            objCreateFailure = Boolean.valueOf(C385001Uv.LJ("ab_repo_cold_boot").LIZ("ad_log_file_switch", "com/ss/android/ugc/aweme/ad/base/log/AdLogFileWriterSwitch", "ExpGroup1", false));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.ba.log.adl15", "ena", "java/lang/Throwable", ProfileManager.VERSION);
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
