package X;

import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.interactivity.api.barrage.model.BarrageSettingArea;
import com.bytedance.android.livesdk.interactivity.api.barrage.model.BarrageSettingFont;

/* renamed from: X.0rdW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1600270rdW extends AbstractC1600420rdl<C1600260rdV> {
    public static final int LJII = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80000000");
    public static final int LJIIIIZZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#D1F4FF");
    public static final int LJIIIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#8000315E");
    public static final int LJIIJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFE8AE");
    public static final int LJIIJJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#802F1600");
    public static final int LJIIL = C1600540rdx.LIZ(24.0f);
    public final C1600260rdV LIZLLL;
    public int[] LJ;
    public final int LJFF;
    public final int LJI;

    public final void LIZ(int i) {
        int[] iArr;
        int i2 = i - 1;
        if (this.LIZ == BarrageSettingArea.FULL) {
            int i3 = i2 / 2;
            iArr = new int[]{i3 - 1, i3};
        } else {
            iArr = new int[]{i2 - 1, i2};
        }
        this.LJ = iArr;
        if (i2 <= 0) {
            this.LJ = new int[]{0, 0};
        }
    }

    public C1600270rdW(BarrageSettingArea barrageSettingArea, BarrageSettingFont barrageSettingFont, float f) {
        int i;
        C1600260rdV c1600260rdV;
        super(barrageSettingArea, barrageSettingFont, f);
        if (barrageSettingFont == null) {
            i = -1;
        } else {
            i = C1600280rdX.LIZ[barrageSettingFont.ordinal()];
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    C1600540rdx.LIZ(28.0f);
                    int iLIZ = C1600540rdx.LIZ(16.0f);
                    int iLIZ2 = C1600540rdx.LIZ(24.0f);
                    int iLIZ3 = C1600540rdx.LIZ(13.0f);
                    int iLIZ4 = C1600540rdx.LIZ(16.0f);
                    int iLIZ5 = C1600540rdx.LIZ(24.0f);
                    int iLIZ6 = C1600540rdx.LIZ(100.0f);
                    int iLIZ7 = C1600540rdx.LIZ(75.0f);
                    C1600540rdx.LIZ(40.0f);
                    c1600260rdV = new C1600260rdV(iLIZ, iLIZ2, iLIZ3, iLIZ4, iLIZ5, iLIZ6, iLIZ7);
                } else {
                    C1600540rdx.LIZ(24.0f);
                    int iLIZ8 = C1600540rdx.LIZ(12.0f);
                    int iLIZ9 = C1600540rdx.LIZ(19.0f);
                    int iLIZ10 = C1600540rdx.LIZ(12.0f);
                    int iLIZ11 = C1600540rdx.LIZ(12.0f);
                    int iLIZ12 = C1600540rdx.LIZ(19.0f);
                    int iLIZ13 = C1600540rdx.LIZ(70.0f);
                    int iLIZ14 = C1600540rdx.LIZ(50.0f);
                    C1600540rdx.LIZ(40.0f);
                    c1600260rdV = new C1600260rdV(iLIZ8, iLIZ9, iLIZ10, iLIZ11, iLIZ12, iLIZ13, iLIZ14);
                }
            } else {
                C1600540rdx.LIZ(28.0f);
                int iLIZ15 = C1600540rdx.LIZ(16.0f);
                int iLIZ16 = C1600540rdx.LIZ(24.0f);
                int iLIZ17 = C1600540rdx.LIZ(13.0f);
                int iLIZ18 = C1600540rdx.LIZ(16.0f);
                int iLIZ19 = C1600540rdx.LIZ(24.0f);
                int iLIZ20 = C1600540rdx.LIZ(100.0f);
                int iLIZ21 = C1600540rdx.LIZ(75.0f);
                C1600540rdx.LIZ(45.0f);
                c1600260rdV = new C1600260rdV(iLIZ15, iLIZ16, iLIZ17, iLIZ18, iLIZ19, iLIZ20, iLIZ21);
            }
        } else {
            C1600540rdx.LIZ(32.0f);
            int iLIZ22 = C1600540rdx.LIZ(20.0f);
            int iLIZ23 = C1600540rdx.LIZ(30.0f);
            int iLIZ24 = C1600540rdx.LIZ(14.0f);
            int iLIZ25 = C1600540rdx.LIZ(20.0f);
            int iLIZ26 = C1600540rdx.LIZ(30.0f);
            int iLIZ27 = C1600540rdx.LIZ(130.0f);
            int iLIZ28 = C1600540rdx.LIZ(100.0f);
            C1600540rdx.LIZ(50.0f);
            c1600260rdV = new C1600260rdV(iLIZ22, iLIZ23, iLIZ24, iLIZ25, iLIZ26, iLIZ27, iLIZ28);
        }
        this.LIZLLL = c1600260rdV;
        this.LJ = new int[0];
        this.LJFF = C1600540rdx.LIZ(200.0f);
        C1600540rdx.LIZ(140.0f);
        this.LJI = C1600540rdx.LIZ(100.0f);
        C1600540rdx.LIZ(40.0f);
    }
}
