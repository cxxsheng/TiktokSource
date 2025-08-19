package X;

import Y.AUListenerS192S0100000_4;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.view.View;
import com.GlobalProxyLancet;

/* renamed from: X.08aB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2183208aB {
    public static final ValueAnimator LIZ(View view, Integer num) {
        Drawable background;
        GradientDrawable gradientDrawable;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        ColorStateList color;
        if (view != null) {
            background = view.getBackground();
        } else {
            background = null;
        }
        if (!(background instanceof GradientDrawable) || (gradientDrawable = (GradientDrawable) background) == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 24 && (color = gradientDrawable.getColor()) != null) {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = color.getDefaultColor();
        } else {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#4c3a3a3a");
        }
        if (num != null && iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor == num.intValue()) {
            return null;
        }
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor), num);
        valueAnimatorOfObject.addUpdateListener(new AUListenerS192S0100000_4(gradientDrawable, 67));
        return valueAnimatorOfObject;
    }
}
