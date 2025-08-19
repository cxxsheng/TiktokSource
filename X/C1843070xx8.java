package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("im_share_msglist_size_setting")
/* renamed from: X.0xx8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1843070xx8 {
    public static final int LIZ;
    public static final int LIZIZ;
    public static final int LIZJ;
    public static final int LIZLLL;
    public static final int LJ;
    public static final int LJFF;
    public static final int LJI;
    public static final float LJII;

    static {
        C1843080xx9 c1843080xx9 = new C1843080xx9(72, 56, 16, 22, 72, 28, 13, 0.8f);
        C1843080xx9 c1843080xx92 = (C1843080xx9) SettingsManager.getInstance().getValueSafely("im_share_msglist_size_setting", C1843080xx9.class, c1843080xx9);
        if (c1843080xx92 != null) {
            c1843080xx9 = c1843080xx92;
        }
        LIZ = c1843080xx9.LIZIZ();
        LIZIZ = c1843080xx9.LIZ();
        LIZJ = c1843080xx9.LIZJ();
        LIZLLL = c1843080xx9.LJIIIIZZ();
        LJ = c1843080xx9.LIZLLL();
        LJFF = c1843080xx9.LJFF();
        LJI = c1843080xx9.LJ();
        LJII = c1843080xx9.LJI();
    }
}
