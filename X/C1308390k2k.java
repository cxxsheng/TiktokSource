package X;

import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;

/* renamed from: X.0k2k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1308390k2k {
    public static int LIZ;
    public static int LIZIZ;
    public static boolean LIZJ;

    public C1308390k2k() {
        if (!LIZJ) {
            int i = C14HE.LJIIL;
            C14HE c14he = C920003bv.LIZ;
            c14he.LJIL(c14he.LJJ());
            LIZJ = true;
        }
    }

    public static void LIZ(Context context) {
        Display defaultDisplay = ((Activity) context).getWindowManager().getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getRealMetrics(displayMetrics);
        LIZIZ = displayMetrics.heightPixels;
        LIZ = displayMetrics.widthPixels;
    }

    public static void LIZJ(int i, int i2, View view) {
        if (view == null) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (marginLayoutParams.width == i2 && marginLayoutParams.height == i) {
            return;
        }
        marginLayoutParams.width = i2;
        marginLayoutParams.height = i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
        view.setRotation(0.0f);
    }

    public static void LIZIZ(Context context, View view, int i, int i2) {
        if (LIZIZ == 0 || LIZ == 0) {
            LIZ(context);
        }
        int i3 = C14HE.LJIIL;
        int i4 = C920003bv.LIZ.LIZJ;
        int i5 = LIZ;
        double d = i5;
        int i6 = LIZIZ;
        double d2 = d / i6;
        if (d2 <= 0.5d) {
            double d3 = i / i2;
            double d4 = d / i4;
            if (d3 <= 0.625d && d4 <= 0.625d && d3 >= 0.4699999988079071d) {
                i5 = (i <= 0 || i2 <= 0) ? i4 : (i * i4) / i2;
            } else {
                i4 = (i <= 0 || i2 <= 0) ? i5 : (i2 * i5) / i;
            }
            if (view != null) {
                LIZJ(i4, i5, view);
                return;
            }
            return;
        }
        if (d2 >= 0.6666666666666666d) {
            if (i / i2 > 1.0d) {
                if (i > 0 && i2 > 0) {
                    i6 = i5;
                    i5 = (i2 * i5) / i;
                } else {
                    i6 = i5;
                }
            } else if (i > 0 && i2 > 0) {
                i5 = i6;
                i6 = (i * i6) / i2;
            } else {
                i5 = i6;
            }
            LIZJ(i5, i6, view);
            return;
        }
        double d5 = i / i2;
        double d6 = d / i4;
        if (d5 <= 0.5625d && d6 <= 0.5625d && d5 >= 0.4699999988079071d) {
            i5 = (i <= 0 || i2 <= 0) ? i4 : (i * i4) / i2;
        } else {
            i4 = (i <= 0 || i2 <= 0) ? i5 : (i2 * i5) / i;
        }
        if (view == null) {
            return;
        }
        LIZJ(i4, i5, view);
    }
}
