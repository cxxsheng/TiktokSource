package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;

@ABKey("NpthAnrOptlAB")
/* renamed from: X.01G1, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01G1 {
    public static final boolean LIZ;

    static {
        boolean z;
        if (C01EV.LIZ()) {
            z = true;
        } else {
            z = Keva.getRepo("ab_repo_cold_boot").getBoolean("key_anr_opt_ab", false);
        }
        LIZ = z;
    }
}
