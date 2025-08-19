package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextPaint;
import android.view.View;
import android.widget.TextView;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* renamed from: X.0DXr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C345000DXr {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(long j) {
        if (j >= 100000000) {
            DecimalFormat decimalFormat = new DecimalFormat("0.0");
            decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
            return C333640Cvn.LIZLLL(R.string.__res_0x7f11177e, decimalFormat.format(Float.valueOf(j / 1.0E8f)));
        }
        if (j >= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            DecimalFormat decimalFormat2 = new DecimalFormat("0.0");
            decimalFormat2.setRoundingMode(RoundingMode.HALF_UP);
            return C333640Cvn.LIZLLL(R.string.__res_0x7f111780, decimalFormat2.format(Float.valueOf(j / 10000.0f)));
        }
        return String.valueOf(j);
    }

    public static String LIZIZ(long j) {
        float f = j;
        if (j >= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            f += 0.5f;
        }
        if (j >= 100000000) {
            DecimalFormat decimalFormat = new DecimalFormat("0.0");
            decimalFormat.setRoundingMode(RoundingMode.FLOOR);
            return C333640Cvn.LIZLLL(R.string.__res_0x7f11177f, decimalFormat.format(Float.valueOf(f / 1.0E8f)));
        }
        if (j >= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            DecimalFormat decimalFormat2 = new DecimalFormat("0.0");
            decimalFormat2.setRoundingMode(RoundingMode.FLOOR);
            return C333640Cvn.LIZLLL(R.string.__res_0x7f111781, decimalFormat2.format(Float.valueOf(f / 10000.0f)));
        }
        return String.valueOf(j);
    }

    public static void LIZJ(final View view, boolean z) {
        GradientDrawable gradientDrawable;
        Intrinsics.checkNotNullParameter(view, "view");
        Drawable background = view.getBackground();
        if ((background instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) background) != null) {
            float fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(view.getWidth(), view.getHeight()) / 2.0f;
            if (fCoerceAtMost <= 0.0f) {
                if (z) {
                    TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0DXs
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C345000DXr.LIZJ(view, false);
                        }
                    });
                    return;
                }
                return;
            }
            gradientDrawable.setCornerRadius(fCoerceAtMost);
        }
    }

    public static void LIZLLL(TextView textView, String str, float f) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        if (str == null) {
            return;
        }
        TextPaint paint = textView.getPaint();
        ResourceHelper.Companion companion = ResourceHelper.Companion;
        Context context = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (textView.getPaint().measureText(str) <= f - paint.measureText(companion.getString(context, R.string.__res_0x7f11171c, ""))) {
            textView.setText(str);
            return;
        }
        String strSubstring = str;
        while (textView.getPaint().measureText(str) > f && StringUtilsKt.isNonNullOrEmpty(strSubstring)) {
            strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            ResourceHelper.Companion companion2 = ResourceHelper.Companion;
            Context context2 = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            str = companion2.getString(context2, R.string.__res_0x7f11171c, strSubstring);
        }
        textView.setText(str);
    }
}
