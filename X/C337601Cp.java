package X;

import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("fresco_memory_policy")
/* renamed from: X.01Cp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C337601Cp {
    public static final boolean LIZ;

    static {
        boolean z = false;
        if (C385001Uv.LJ("ab_repo_cold_boot").LIZJ(0, "fresco_memory_policy", "com/ss/android/ugc/aweme/experiment/FrescoMemoryOptAB", "default") == 1) {
            z = true;
        }
        LIZ = z;
    }
}
