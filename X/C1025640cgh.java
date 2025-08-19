package X;

import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.feed.model.Video;
import kotlin.Pair;

/* renamed from: X.0cgh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1025640cgh {
    public static int LIZ;
    public static int LIZIZ;

    public static void LIZIZ(Context context) {
        if (C860380XiL.LIZ()) {
            if (context instanceof Activity) {
                ((Activity) context).getWindowManager().getDefaultDisplay().getRealMetrics(new DisplayMetrics());
            } else {
                UIUtils.getScreenHeight(context);
            }
            LIZIZ = C860380XiL.LIZIZ();
            LIZ = C860380XiL.LIZJ();
            return;
        }
        if (context instanceof Activity) {
            Display defaultDisplay = ((Activity) context).getWindowManager().getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getRealMetrics(displayMetrics);
            LIZIZ = displayMetrics.heightPixels;
            LIZ = displayMetrics.widthPixels;
            return;
        }
        LIZIZ = UIUtils.getScreenHeight(context);
        LIZ = UIUtils.getScreenWidth(context);
    }

    public static Pair LIZ(Context context, Video video, int i) {
        if (context == null) {
            return null;
        }
        if (LIZIZ == 0 || LIZ == 0) {
            LIZIZ(context);
        }
        int width = video.getWidth();
        int height = video.getHeight();
        if (i <= 0) {
            i = LIZIZ - UIUtils.getStatusBarHeight(context);
        }
        int i2 = LIZ;
        double d = i2;
        double d2 = d / LIZIZ;
        if (d2 <= 0.5d) {
            double d3 = width / height;
            double d4 = d / i;
            if (d3 <= 0.625d && d4 <= 0.625d && d3 >= 0.4699999988079071d) {
                if (width > 0 && height > 0) {
                    i2 = i;
                    i = (width * i) / height;
                } else {
                    i2 = i;
                }
            } else if (width > 0 && height > 0) {
                i = i2;
                i2 = (height * i2) / width;
            } else {
                i = i2;
            }
            return new Pair(Integer.valueOf(i), Integer.valueOf(i2));
        }
        if (d2 >= 0.6666666666666666d) {
            if (width / d > height / i) {
                if (width > 0 && height > 0) {
                    i = i2;
                    i2 = (height * i2) / width;
                } else {
                    i = i2;
                }
            } else if (width > 0 && height > 0) {
                i2 = i;
                i = (width * i) / height;
            } else {
                i2 = i;
            }
            return new Pair(Integer.valueOf(i), Integer.valueOf(i2));
        }
        double d5 = width / height;
        double d6 = d / i;
        if (d5 <= 0.5625d && d6 <= 0.5625d && d5 >= 0.4699999988079071d) {
            if (width > 0 && height > 0) {
                i2 = i;
                i = (width * i) / height;
            } else {
                i2 = i;
            }
        } else if (width > 0 && height > 0) {
            i = i2;
            i2 = (height * i2) / width;
        } else {
            i = i2;
        }
        return new Pair(Integer.valueOf(i), Integer.valueOf(i2));
    }

    public static void LIZJ(Context context, Video video, View view, int i) {
        Pair pairLIZ;
        if (view != null && (pairLIZ = LIZ(context, video, i)) != null) {
            UIUtils.updateLayout(view, ((Number) pairLIZ.getFirst()).intValue(), ((Number) pairLIZ.getSecond()).intValue());
        }
    }
}
