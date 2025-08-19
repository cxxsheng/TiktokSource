package X;

import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;

/* renamed from: X.0v1H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1730320v1H {
    public static C375730EhU LIZ;
    public static C1730350v1K LIZIZ;
    public static C1730360v1L LIZJ;
    public static C1730380v1N LIZLLL;

    public static C375730EhU LIZ() {
        C375730EhU c375730EhU = LIZ;
        if (c375730EhU != null) {
            return c375730EhU;
        }
        C375730EhU c375730EhU2 = (C375730EhU) GsonUtil.LJ(C375730EhU.class, C1754050vdY.LJ().LIZIZ.getString("fans_group_active_setting_json", ""));
        LIZ = c375730EhU2;
        return c375730EhU2;
    }

    public static C1730350v1K LIZIZ() {
        C1730350v1K c1730350v1K = LIZIZ;
        if (c1730350v1K != null) {
            return c1730350v1K;
        }
        C1730350v1K c1730350v1K2 = (C1730350v1K) GsonUtil.LJ(C1730350v1K.class, C1754050vdY.LJ().LIZIZ.getString("group_club_setting_json", ""));
        LIZIZ = c1730350v1K2;
        return c1730350v1K2;
    }

    public static void LIZJ(C375730EhU c375730EhU) {
        LIZ = c375730EhU;
        C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
        c1754050vdYLJ.getClass();
        c1754050vdYLJ.LIZIZ.storeString("fans_group_active_setting_json", GsonUtil.LJIIJJI(c375730EhU));
    }
}
