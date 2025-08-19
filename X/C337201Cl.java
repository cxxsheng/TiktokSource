package X;

import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("boot_protector_print_log_opt")
/* renamed from: X.01Cl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C337201Cl {
    public static final boolean LIZ;

    static {
        boolean z = false;
        if (C385001Uv.LJ("ab_repo_cold_boot").LIZJ(0, "boot_protector_print_log_opt", "com/bytedance/ies/safemode/PrintLogOptExp", "default") == 1) {
            z = true;
        }
        LIZ = z;
    }
}
