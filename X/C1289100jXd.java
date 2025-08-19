package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;

@ABKey("app_compat_init_opt")
/* renamed from: X.0jXd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1289100jXd {
    public static boolean LIZ;
    public static int LIZIZ = -1;
    public static int LIZJ = 0;

    public static boolean LIZ() {
        if (LIZ) {
            if (LIZJ != 1) {
                return false;
            }
        } else {
            int i = LIZIZ;
            if (i == -1) {
                if (C01EV.LIZIZ()) {
                    LIZIZ = 1;
                } else {
                    LIZIZ = Keva.getRepo("ab_repo_cold_boot").getInt("key_app_compat_init_opt", 0);
                }
                if (LIZIZ != 1) {
                    return false;
                }
            } else if (i != 1) {
                return false;
            }
        }
        return true;
    }
}
