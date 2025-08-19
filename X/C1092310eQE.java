package X;

import android.widget.LinearLayout;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;

/* renamed from: X.0eQE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1092310eQE {
    public static int LJ;
    public static int LJFF;
    public static boolean LJII;
    public static int LJIIIIZZ;
    public static final int LIZ = UnitUtils.dp2px(80.0d);
    public static final int LIZIZ = UnitUtils.dp2px(80.0d);
    public static final int LIZJ = UnitUtils.dp2px(12.0d);
    public static final int LIZLLL = UnitUtils.dp2px(8.0d);
    public static String LJI = "";

    public static void LIZ(int i, int i2) {
        int i3;
        if (UnitUtils.dp2px(i) < 720) {
            LJFF = LIZIZ;
            LJ = LIZ;
        } else {
            if (i2 > 4 && !C1092430eQQ.LIZJ(LJI, LJII)) {
                i3 = (((i - 12) - 32) * 6) / 25;
            } else {
                i3 = ((i - 24) - 24) / 4;
            }
            LJ = i3;
            LJ = UnitUtils.dp2px(i3);
            if (i2 == 1) {
                LJFF = UnitUtils.dp2px(64.0d);
            } else {
                LJFF = UnitUtils.dp2px(80.0d);
            }
        }
        if (IPadCommonServiceDelegate.INSTANCE.isPad()) {
            LJ = UnitUtils.dp2px(120.0d);
        }
    }

    public static LinearLayout.LayoutParams LIZIZ(int i, int i2, int i3) {
        int i4;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        int iDp2px = UnitUtils.dp2px(4.0d);
        int iDp2px2 = UnitUtils.dp2px(8.0d);
        int iDp2px3 = UnitUtils.dp2px(12.0d);
        int iDp2px4 = UnitUtils.dp2px(8.0d);
        layoutParams.topMargin = iDp2px;
        layoutParams.bottomMargin = iDp2px2;
        if (UnitUtils.dp2px(i) < 720) {
            layoutParams.width = LJ;
            layoutParams.height = LJFF;
            if (i3 == 0) {
                i4 = LIZJ;
            } else {
                i4 = LIZLLL;
            }
            layoutParams.leftMargin = i4;
            return layoutParams;
        }
        if (i2 <= 4) {
            if (i2 == 1) {
                layoutParams.width = 0;
                layoutParams.height = UnitUtils.dp2px(64.0d);
                layoutParams.gravity = 3;
                layoutParams.weight = 1.0f;
                layoutParams.rightMargin = UnitUtils.dp2px(12.0d);
            } else {
                layoutParams.width = 0;
                layoutParams.height = UnitUtils.dp2px(80.0d);
                layoutParams.weight = 1.0f;
            }
            if (C1092430eQQ.LIZJ(LJI, LJII) && LJIIIIZZ > 6) {
                layoutParams.width = LJ;
                layoutParams.height = UnitUtils.dp2px(80.0d);
                layoutParams.rightMargin = 0;
                layoutParams.weight = 0.0f;
            }
        } else {
            layoutParams.width = LJ;
            layoutParams.height = UnitUtils.dp2px(80.0d);
            layoutParams.rightMargin = 0;
        }
        if (i3 == 0) {
            layoutParams.leftMargin = iDp2px3;
            return layoutParams;
        }
        if (i3 == i2 - 1) {
            layoutParams.leftMargin = iDp2px4;
            layoutParams.rightMargin = iDp2px3;
            return layoutParams;
        }
        layoutParams.leftMargin = iDp2px4;
        return layoutParams;
    }
}
