package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import java.util.concurrent.TimeUnit;

@SettingsKey("aweme_sms_self_solve_config")
/* renamed from: X.0V9H, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V9H {
    public static final C0V9I LIZ = new C0V9I(false, "aweme://webview/?url=https%3A%2F%2Fapi.amemv.com%2Fucenter_web%2Fapp%2Faweme%2Faccount_rebind_auth_verify%2F%3Faid%3D1128%26hide_nav_bar%3D1%26enter_from%3Dsms_login_failed%26append_common_params%3D1%26disable_pop_gesture%3D1", 15, "https://helpdesk.bytedance.com/sites/standalone/helpcenter/question-detail/?biz_id=2&question_id=1407&hide_nav_bar=1&should_full_screen=1");

    public static C0V9I LIZ() {
        try {
            return (C0V9I) SettingsManager.getInstance().getValue("aweme_sms_self_solve_config", C0V9I.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ac.bu.set1.sel22", "g", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(th, "aweme-account-throwable");
            return LIZ;
        }
    }

    public static long LIZIZ() {
        long jLIZ;
        C0V9I c0v9iLIZ = LIZ();
        if (c0v9iLIZ != null) {
            jLIZ = c0v9iLIZ.LIZ();
            if (jLIZ <= 0) {
                return TimeUnit.SECONDS.toMillis(15L);
            }
        } else {
            jLIZ = 15;
        }
        return TimeUnit.SECONDS.toMillis(jLIZ);
    }
}
