package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.utils.DateUtils;

/* renamed from: X.15p3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20678215p3 {
    public static void LIZIZ() {
        C2201991Azy.LIZIZ().LJII(String.format("share_bar_dou_plus_anim_for_message_%s", AccountProxyService.userService().getCurUser().getUid()), System.currentTimeMillis());
    }

    public static void LIZJ() {
        C2201991Azy.LIZIZ().LJII(String.format("share_bar_dou_plus_anim_time_%s", AccountProxyService.userService().getCurUser().getUid()), System.currentTimeMillis());
    }

    public static boolean LIZLLL() {
        boolean z = false;
        long jCurrentTimeMillis = System.currentTimeMillis() - C2201991Azy.LIZIZ().LIZIZ(String.format("share_bar_dou_plus_anim_for_message_%s", AccountProxyService.userService().getCurUser().getUid()), 0L);
        if (jCurrentTimeMillis > 82800000 || jCurrentTimeMillis < 0) {
            z = true;
        }
        return !z;
    }

    public static boolean LJ() {
        boolean z = false;
        long jCurrentTimeMillis = System.currentTimeMillis() - C2201991Azy.LIZIZ().LIZIZ(String.format("share_bar_dou_plus_anim_time_%s", AccountProxyService.userService().getCurUser().getUid()), 0L);
        if (jCurrentTimeMillis > 82800000 || jCurrentTimeMillis < 0) {
            z = true;
        }
        return !z;
    }

    public static void LIZ() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1221010hlo c1221010hloLIZIZ = C2201991Azy.LIZIZ();
        long jLIZIZ = c1221010hloLIZIZ.LIZIZ("KEY_SHARE_GUIDE_OFFSET_TIME", 86400000L);
        if (jLIZIZ == 86400000) {
            jLIZIZ = (long) ((Math.random() - 0.5d) * 8.64E7d);
            c1221010hloLIZIZ.LJII("KEY_SHARE_GUIDE_OFFSET_TIME", jLIZIZ);
        }
        int iLIZIZ = DateUtils.LIZIZ(jCurrentTimeMillis + jLIZIZ);
        C1221010hlo c1221010hloLIZIZ2 = C2201991Azy.LIZIZ();
        if (c1221010hloLIZIZ2.LIZ("share_guide_date_day", -1) != iLIZIZ) {
            c1221010hloLIZIZ2.LJI("share_guide_date_day", iLIZIZ);
            c1221010hloLIZIZ2.LJI("share_guide_show_times", 0);
            c1221010hloLIZIZ2.LJI("key_share_guide_digg_show_times", 0);
        }
    }
}
