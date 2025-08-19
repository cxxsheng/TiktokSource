package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("basic_mode_log_config")
/* renamed from: X.017d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3234017d {
    public static boolean LIZ() {
        boolean zLIZ = true;
        try {
            zLIZ = C385001Uv.LJ("ab_repo_cold_boot").LIZ("basic_mode_log_config", "com/ss/android/ugc/aweme/compliance/business/guestmode/setting/BaseModeLogConfigSettings", "ExpGroup2", true);
            return zLIZ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.bu.gue1.set.bas172", "isena", "java/lang/Exception", ProfileManager.VERSION);
            return zLIZ;
        }
    }
}
