package X;

import com.bytedance.keva.Keva;

/* renamed from: X.02ct, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C671202ct {
    public static void LIZIZ(String str) {
        Keva.getRepo("ab_repo_cold_boot").storeLong(str, System.currentTimeMillis());
    }

    public static boolean LIZ(int i, String str) {
        if (i != -1) {
            if (System.currentTimeMillis() - Keva.getRepo("ab_repo_cold_boot").getLong(str, 0L) > i * 24 * 60 * 60 * 1000) {
                return false;
            }
            return true;
        }
        return true;
    }
}
