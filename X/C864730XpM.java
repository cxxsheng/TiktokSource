package X;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;

/* renamed from: X.0XpM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C864730XpM {
    public static final void LIZLLL(int i, View view) {
        LIZ(view, null, Integer.valueOf(i));
    }

    public static final void LJFF(int i, View view) {
        LIZ(view, Integer.valueOf(i), null);
    }

    public static final void LJII(int i, View view) {
        LIZIZ(view, null, null, null, Integer.valueOf(i));
    }

    public static final void LJIIIIZZ(int i, View view) {
        LIZIZ(view, Integer.valueOf(i), null, null, null);
    }

    public static final void LJIIIZ(int i, View view) {
        LIZIZ(view, null, null, Integer.valueOf(i), null);
    }

    public static final void LJIIJ(int i, View view) {
        LIZIZ(view, null, Integer.valueOf(i), null, null);
    }

    public static final void LJ(int i, int i2, View view) {
        LIZ(view, Integer.valueOf(i), Integer.valueOf(i2));
    }

    public static final void LIZ(View view, Integer num, Integer num2) {
        ViewGroup.LayoutParams layoutParams;
        int iIntValue;
        int iIntValue2;
        if (view != null && (layoutParams = view.getLayoutParams()) != null) {
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = layoutParams.width;
            }
            layoutParams.width = iIntValue;
            if (num2 != null) {
                iIntValue2 = num2.intValue();
            } else {
                iIntValue2 = layoutParams.height;
            }
            layoutParams.height = iIntValue2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
    }

    public static final void LJI(View view, int i, int i2, int i3) {
        LIZIZ(view, 0, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
    }

    public static final void LIZIZ(View view, Integer num, Integer num2, Integer num3, Integer num4) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = marginLayoutParams.leftMargin;
            }
            if (num2 != null) {
                iIntValue2 = num2.intValue();
            } else {
                iIntValue2 = marginLayoutParams.topMargin;
            }
            if (num3 != null) {
                iIntValue3 = num3.intValue();
            } else {
                iIntValue3 = marginLayoutParams.rightMargin;
            }
            if (num4 != null) {
                iIntValue4 = num4.intValue();
            } else {
                iIntValue4 = marginLayoutParams.bottomMargin;
            }
            marginLayoutParams.setMargins(iIntValue, iIntValue2, iIntValue3, iIntValue4);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
        }
    }
}
