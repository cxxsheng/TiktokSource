package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("teen_mode_feature_settings")
/* renamed from: X.01QW, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01QW {

    @Group(isDefault = true)
    public static final C01QZ LIZ = new C01QZ(Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, 0);

    public static boolean LIZIZ() {
        Boolean boolLIZIZ = LIZ().LIZIZ();
        if (boolLIZIZ != null) {
            return boolLIZIZ.booleanValue();
        }
        return true;
    }

    public static C01QZ LIZ() {
        try {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            C01QZ c01qz = LIZ;
            C01QZ c01qz2 = (C01QZ) c385001UvLJ.LJII("teen_mode_feature_settings", "com/ss/android/ugc/aweme/compliance_protection_common_api/common/settings/TeenModeFeatureSettings", C01QZ.class, c01qz, "ExpGroup1");
            if (c01qz2 != null) {
                return c01qz2;
            }
            return c01qz;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com141.com.set1.tee48", "gcon", "java/lang/Exception", ProfileManager.VERSION);
            return LIZ;
        }
    }
}
