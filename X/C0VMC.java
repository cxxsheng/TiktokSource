package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;

/* renamed from: X.0VMC, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VMC {
    public static boolean LIZ;
    public static long LIZIZ;
    public static boolean LIZJ;

    public static boolean LIZ() {
        if (!AccountProxyService.userService().isLogin() || LIZ || System.currentTimeMillis() - LIZIZ < 5000) {
            return true;
        }
        return false;
    }

    public static void LIZIZ(boolean z) {
        LIZ = z;
        if (!z) {
            LIZIZ = System.currentTimeMillis();
        }
    }
}
