package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;

@SettingsKey("disable_splash_ad_tracer")
/* renamed from: X.0174, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0174 {
    @JvmStatic
    public static final boolean LIZ() {
        Object objCreateFailure;
        try {
            objCreateFailure = Boolean.valueOf(C385001Uv.LJ("ab_repo_cold_boot").LIZ("disable_splash_ad_tracer", "com/bytedance/ies/ugc/aweme/commercialize/splash/ab/DisableSplashAdTracerSettings", "ExpGroup1", false));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.com1.spl.ab.dis28", "dis4", "java/lang/Throwable", ProfileManager.VERSION);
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
