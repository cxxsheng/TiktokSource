package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("enable_guest_mode")
/* renamed from: X.00oo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C235500oo {
    public static boolean LIZ() {
        boolean zLIZ = true;
        try {
            zLIZ = C385001Uv.LJ("ab_repo_cold_boot").LIZ("enable_guest_mode", "com/ss/android/ugc/aweme/compliance_protection_business_api/guest_mode/settings/GuestModeSettings", "ExpGroup1", true);
            return zLIZ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com58.gue32.set1.gue33", "isena", "java/lang/Exception", ProfileManager.VERSION);
            return zLIZ;
        }
    }
}
