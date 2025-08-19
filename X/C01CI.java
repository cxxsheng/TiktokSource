package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.keva.Keva;

@ABKey("NpthEnsureOptAB")
/* renamed from: X.01CI, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01CI {
    public static final boolean LIZ;
    public static final int LIZIZ;
    public static final int LIZJ;

    @Group(isDefault = true, value = "默认")
    public static final C337101Ck LIZLLL;

    static {
        boolean z;
        int i;
        int i2 = 0;
        if (C01EV.LIZIZ()) {
            z = true;
        } else {
            z = Keva.getRepo("ab_repo_cold_boot").getBoolean("key_npth_ensure_opt_enable", false);
        }
        LIZ = z;
        if (C01EV.LIZIZ()) {
            i = 0;
        } else {
            i = Keva.getRepo("ab_repo_cold_boot").getInt("key_npth_ensure_opt_max_chche_size", 50);
        }
        LIZIZ = i;
        if (!C01EV.LIZIZ()) {
            i2 = Keva.getRepo("ab_repo_cold_boot").getInt("key_npth_ensure_queue_limit_size", 15);
        }
        LIZJ = i2;
        LIZLLL = new C337101Ck();
    }
}
