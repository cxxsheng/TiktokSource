package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;

@ABKey("_main_looper_opt_ab")
/* renamed from: X.01Gd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C346801Gd {
    public static boolean LIZ;
    public static int LIZIZ;

    public static boolean LIZ() {
        int i = LIZIZ;
        if (!LIZ) {
            i = Keva.getRepo("ab_repo_cold_boot").getInt("_main_looper_opt_2", 0);
            LIZIZ = i;
            LIZ = true;
        }
        if (i != 0) {
            return true;
        }
        return false;
    }

    public static void LIZIZ() {
        Keva.getRepo("ab_repo_cold_boot").storeInt("_main_looper_opt_2", ABManager.getInstance().getIntValue(true, "_main_looper_opt_ab", 31744, 0));
    }
}
