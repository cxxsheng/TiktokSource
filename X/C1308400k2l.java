package X;

import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.feed.model.Video;

/* renamed from: X.0k2l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1308400k2l {
    public static int LIZ;
    public static int LIZIZ;
    public static boolean LIZJ;

    public C1308400k2l() {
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

    public static void LJFF(int i, int i2, View view) {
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

    public static void LIZJ(Context context, Video video, View view, SmartImageView smartImageView) {
        if (video == null) {
            return;
        }
        if (view != null) {
            LJ(context, view, video.getWidth(), video.getHeight());
        }
        if (smartImageView != null) {
            LJ(context, smartImageView, video.getWidth(), video.getHeight());
        }
    }

    public static void LJ(Context context, View view, int i, int i2) {
        if (LIZIZ == 0 || LIZ == 0) {
            LIZ(context);
        }
        double d = i / i2;
        int i3 = LIZ;
        int i4 = LIZIZ;
        if (d > i3 / i4) {
            i4 = (i <= 0 || i2 <= 0) ? i3 : (i2 * i3) / i;
        } else {
            i3 = (i <= 0 || i2 <= 0) ? i4 : (i * i4) / i2;
        }
        LJFF(i4, i3, view);
    }

    public static void LIZIZ(Context context, Video video, View view, SmartImageView smartImageView, int i) {
        if (video == null) {
            return;
        }
        if (view != null) {
            LIZLLL(context, view, video.getWidth(), video.getHeight(), i);
        }
        if (smartImageView != null) {
            LIZLLL(context, smartImageView, video.getWidth(), video.getHeight(), i);
        }
    }

    public static void LIZLLL(Context context, View view, int i, int i2, int i3) {
        int i4 = i3;
        if (LIZIZ == 0 || LIZ == 0) {
            LIZ(context);
        }
        int i5 = C14HE.LJIIL;
        int i6 = C920003bv.LIZ.LIZJ;
        if (i4 <= 0 || i4 >= i6) {
            i4 = i6;
        }
        int i7 = LIZ;
        double d = i7;
        int i8 = LIZIZ;
        double d2 = d / i8;
        if (d2 <= 0.5d) {
            double d3 = i / i2;
            double d4 = d / i4;
            if (d3 <= 0.625d && d4 <= 0.625d && d3 >= 0.4699999988079071d) {
                i7 = (i <= 0 || i2 <= 0) ? i4 : (i * i4) / i2;
            } else if (i > 0 && i2 > 0) {
                i4 = (i2 * i7) / i;
            } else {
                i4 = i7;
            }
            LJFF(i4, i7, view);
            return;
        }
        if (d2 >= 0.6666666666666666d) {
            if (i / i2 > 1.0d) {
                if (i > 0 && i2 > 0) {
                    i8 = i7;
                    i7 = (i2 * i7) / i;
                } else {
                    i8 = i7;
                }
            } else if (i > 0 && i2 > 0) {
                i7 = i8;
                i8 = (i * i8) / i2;
            } else {
                i7 = i8;
            }
            LJFF(i7, i8, view);
            return;
        }
        double d5 = i / i2;
        double d6 = d / i4;
        if (d5 <= 0.5625d && d6 <= 0.5625d && d5 >= 0.4699999988079071d) {
            i7 = (i <= 0 || i2 <= 0) ? i4 : (i * i4) / i2;
        } else if (i > 0 && i2 > 0) {
            i4 = (i2 * i7) / i;
        } else {
            i4 = i7;
        }
        LJFF(i4, i7, view);
    }
}
