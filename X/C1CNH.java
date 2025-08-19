package X;

import android.icu.text.DecimalFormatSymbols;
import android.text.PrecomputedText;
import android.widget.TextView;

/* renamed from: X.1CNH, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1CNH {
    public static CharSequence LIZ(PrecomputedText precomputedText) {
        return precomputedText;
    }

    public static String[] LIZIZ(DecimalFormatSymbols decimalFormatSymbols) {
        return decimalFormatSymbols.getDigitStrings();
    }

    public static PrecomputedText.Params LIZJ(TextView textView) {
        return textView.getTextMetricsParams();
    }

    public static void LIZLLL(TextView textView, int i) {
        textView.setFirstBaselineToTopHeight(i);
    }
}
