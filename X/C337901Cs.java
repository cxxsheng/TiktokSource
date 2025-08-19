package X;

import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("pythia_policy_opt_ab")
/* renamed from: X.01Cs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C337901Cs {
    public static final boolean LIZ;

    static {
        boolean z = false;
        if (C385001Uv.LJ("ab_repo_cold_boot").LIZJ(0, "pythia_policy_opt_ab", "com/ss/android/ugc/aweme/experiment/PythiaPolicyOptAB", "default") == 1) {
            z = true;
        }
        LIZ = z;
    }
}
