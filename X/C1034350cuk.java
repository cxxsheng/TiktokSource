package X;

import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.util.TypedValue;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.ad.base.settings.ButtonTextConfig;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0cuk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1034350cuk {
    public static final void LIZ(TextView textView, ButtonTextConfig config) {
        Typeface typeface;
        Intrinsics.checkNotNullParameter(config, "config");
        if (textView == null) {
            return;
        }
        textView.setTextSize(1, config.getTextSize());
        if (Intrinsics.areEqual(config.isBold(), Boolean.TRUE)) {
            typeface = Typeface.DEFAULT_BOLD;
        } else {
            typeface = Typeface.DEFAULT;
        }
        textView.setTypeface(typeface);
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, config.getCornerRadius(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        Drawable background = textView.getBackground();
        if (background instanceof GradientDrawable) {
            ((GradientDrawable) background).setCornerRadius(iRoundToInt);
            return;
        }
        if (!(background instanceof StateListDrawable) || Build.VERSION.SDK_INT < 29) {
            return;
        }
        StateListDrawable stateListDrawable = (StateListDrawable) background;
        int stateCount = stateListDrawable.getStateCount();
        for (int i = 0; i < stateCount; i++) {
            Drawable stateDrawable = stateListDrawable.getStateDrawable(i);
            if (stateDrawable instanceof GradientDrawable) {
                ((GradientDrawable) stateDrawable).setCornerRadius(iRoundToInt);
            }
        }
    }
}
