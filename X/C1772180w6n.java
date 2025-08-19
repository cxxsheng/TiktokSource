package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0w6n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1772180w6n {
    public static final C1772180w6n LIZ = new C1772180w6n();
    public static final Keva LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("now_permission", 1);

    public static String LJ() {
        C1775560wCF curUser = C1795780wir.LIZ().getAccountService().getCurUser();
        if (curUser != null) {
            return curUser.LIZJ();
        }
        return null;
    }

    public static boolean LJFF() {
        Keva keva = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJ());
        sb.append("has_publish_notes_before");
        return keva.getBoolean(StringBuilderCache.release(sb), false);
    }

    public static void LIZ() {
        if (C1795780wir.LIZ().LJIIIIZZ().LIZLLL()) {
            int iLIZJ = LIZJ(false);
            int i = C1772470w7G.LIZJ;
            if (iLIZJ == i) {
                C1771850w6G.LJI("NowPermissionKV", "forceChangePermissionForMate path 0");
                LJI(C1772470w7G.LJFF, "last_time_publish_permission", false);
            }
            if (LIZJ(true) == i) {
                C1771850w6G.LJI("NowPermissionKV", "forceChangePermissionForMate path 1");
                LJI(C1772470w7G.LJFF, "last_time_publish_permission", true);
                return;
            }
            return;
        }
        int iLIZLLL = LIZLLL(false);
        int i2 = C1772470w7G.LJFF;
        if (iLIZLLL == i2) {
            C1771850w6G.LJI("NowPermissionKV", "forceChangePermissionForMate path 2");
            LJI(C1772470w7G.LIZJ, "last_choose_permission_in_one_process", false);
        }
        if (LIZLLL(true) != i2) {
            return;
        }
        C1771850w6G.LJI("NowPermissionKV", "forceChangePermissionForMate path 3");
        LJI(C1772470w7G.LIZJ, "last_choose_permission_in_one_process", true);
    }

    public static int LIZJ(boolean z) {
        return LIZIZ(C1772470w7G.LIZ, "last_time_publish_permission", z);
    }

    public static int LIZLLL(boolean z) {
        return LIZIZ(C1772470w7G.LIZ, "last_choose_permission_in_one_process", z);
    }

    public static int LIZIZ(int i, String str, boolean z) {
        if (z) {
            Keva keva = LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LJ());
            sb.append(str);
            sb.append("_from_notes");
            return keva.getInt(StringBuilderCache.release(sb), i);
        }
        Keva keva2 = LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(LJ());
        sb2.append(str);
        return keva2.getInt(StringBuilderCache.release(sb2), i);
    }

    public static void LJI(int i, String str, boolean z) {
        if (z) {
            Keva keva = LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LJ());
            sb.append(str);
            sb.append("_from_notes");
            keva.storeInt(StringBuilderCache.release(sb), i);
            return;
        }
        Keva keva2 = LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(LJ());
        sb2.append(str);
        keva2.storeInt(StringBuilderCache.release(sb2), i);
    }
}
