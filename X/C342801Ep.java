package X;

import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("disk_deep_clean_ui_new")
/* renamed from: X.01Ep, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C342801Ep {
    public static final boolean LIZ;
    public static final boolean LIZIZ;

    static {
        boolean z;
        boolean z2 = false;
        if (C385001Uv.LJ("ab_repo_cold_boot").LIZJ(0, "disk_deep_clean_ui_new", "com/ss/android/ugc/aweme/setting/ab/DiskDeepCleanUIExperiment", "default") == 1) {
            z = true;
        } else {
            z = false;
        }
        LIZ = z;
        if (C385001Uv.LJ("ab_repo_cold_boot").LIZJ(0, "disk_deep_clean_ui_new", "com/ss/android/ugc/aweme/setting/ab/DiskDeepCleanUIExperiment", "default") == 2) {
            z2 = true;
        }
        LIZIZ = z2;
    }
}
