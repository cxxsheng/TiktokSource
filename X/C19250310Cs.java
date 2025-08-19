package X;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Cs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19250310Cs {
    public static Keva LIZIZ;
    public static int LIZJ;
    public static int LIZLLL;
    public static int LJ;
    public static boolean LJFF;
    public static int LJIILIIL;
    public static int LJIILJJIL;
    public static int LJIIZILJ;
    public static final C19250310Cs LIZ = new C19250310Cs();
    public static String LJI = "";
    public static String LJII = "";
    public static String LJIIIIZZ = "";
    public static int LJIIIZ = -1;
    public static boolean LJIIJ = true;
    public static int LJIIJJI = -1;
    public static String LJIIL = "";
    public static String LJIILL = "";
    public static String LJIILLIIL = "";

    public static void LIZLLL() {
        Keva keva = LIZIZ;
        if (keva != null) {
            keva.storeInt("gender_choice", LIZJ);
            keva.storeInt("birthday_year", LIZLLL);
            keva.storeInt("birthday_month", LJ);
            keva.storeBoolean("is_completed", LJFF);
            keva.storeString("birthday_str", LJI);
            keva.storeString("short_birthday_str", LJII);
            keva.storeString("age_str", LJIIIIZZ);
            keva.storeInt("age", LJIIIZ);
            keva.storeBoolean("enable_auto_show", LJIIJ);
        }
    }

    public final void LIZJ(boolean z) {
        String curUserId = AccountProxyService.userService().getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
        try {
            Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(O.C("pad_children_age_gender_", curUserId), 1);
            LIZIZ = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
            if (z && kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo != null) {
                LIZ(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.chi.sky.uti.rep89", "grep5", "java/lang/Exception", ProfileManager.VERSION);
            C109X.LIZIZ("RepoUtil", O.C("get repo failed: ", e.getMessage()));
        }
    }

    public static void LIZ(Keva keva) {
        LIZLLL = keva.getInt("birthday_year", 0);
        LJ = keva.getInt("birthday_month", 0);
        LJFF = keva.getBoolean("is_completed", false);
        String string = keva.getString("birthday_str", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        LJI = string;
        String string2 = keva.getString("short_birthday_str", "");
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        LJII = string2;
        String string3 = keva.getString("age_str", "");
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        LJIIIIZZ = string3;
        LJIIIZ = keva.getInt("age", -1);
        LIZJ = keva.getInt("gender_choice", -1);
        LJIIJ = keva.getBoolean("enable_auto_show", true);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Pair LIZIZ(int r8, int r9) {
        /*
            kotlin.Triple r2 = X.C19250410Ct.LIZIZ()
            java.lang.Object r0 = r2.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            int r1 = r0.intValue()
            java.lang.Object r0 = r2.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r6 = 12
            int r7 = r1 * 12
            int r7 = r7 + r0
            int r0 = r8 * 12
            int r0 = r0 + r9
            int r7 = r7 - r0
            int r4 = r7 / 12
            int r3 = r7 % 12
            if (r4 != 0) goto L3b
            java.lang.String r5 = "1岁内"
        L29:
            kotlin.Pair r4 = new kotlin.Pair
            double r2 = (double) r7
            double r0 = (double) r6
            double r2 = r2 / r0
            double r1 = java.lang.Math.ceil(r2)
            int r0 = (int) r1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r4.<init>(r0, r5)
            return r4
        L3b:
            r2 = 6
            r0 = 1
            if (r0 > r4) goto L7f
            if (r4 >= r2) goto L57
            r0 = 1
        L42:
            r1 = 23681(0x5c81, float:3.3184E-41)
            if (r0 == 0) goto L6a
            if (r3 >= r2) goto L59
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r4)
            r0.append(r1)
            java.lang.String r5 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            goto L29
        L57:
            r0 = 0
            goto L42
        L59:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r4)
            java.lang.String r0 = "岁半"
            r1.append(r0)
            java.lang.String r5 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            goto L29
        L6a:
            if (r2 > r4) goto L7f
            r0 = 19
            if (r4 >= r0) goto L7f
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r4)
            r0.append(r1)
            java.lang.String r5 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            goto L29
        L7f:
            java.lang.String r5 = "18岁以上"
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19250310Cs.LIZIZ(int, int):kotlin.Pair");
    }
}
