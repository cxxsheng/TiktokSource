package X;

import com.bytedance.keva.Keva;

/* renamed from: X.01Yb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C393401Yb {
    public static Keva LIZ;
    public static Boolean LIZIZ;

    public static boolean LIZ() {
        boolean z = false;
        if (C385001Uv.LJ("ab_repo_cold_boot").LIZ("scalpel_enable_collecting_stage3", "com/ss/android/ugc/aweme/experiment/ScalpelEnableExperiment", "ExpGroup2", false)) {
            return true;
        }
        Boolean bool = LIZIZ;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (LIZ == null) {
            LIZ = Keva.getRepo("scalpel_repo");
        }
        if (System.currentTimeMillis() - LIZ.getLong("key_scalpel_enable_time", 0L) < 1209600000) {
            z = true;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        LIZIZ = boolValueOf;
        return boolValueOf.booleanValue();
    }
}
