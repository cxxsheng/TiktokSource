package X;

import android.text.DynamicLayout;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;

/* renamed from: X.08co, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2199508co {
    public static SpannableStringBuilder LIZ(SpannableStringBuilder spannableStringBuilder, TextPaint textPaint, int i, int i2, int i3, int i4) {
        return LIZIZ(spannableStringBuilder, textPaint, i, i2, i3, i4, true);
    }

    public static SpannableStringBuilder LIZIZ(SpannableStringBuilder spannableStringBuilder, TextPaint textPaint, int i, int i2, int i3, int i4, boolean z) {
        DynamicLayout dynamicLayout = new DynamicLayout(spannableStringBuilder, textPaint, i, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
        if (dynamicLayout.getLineCount() <= i2) {
            if (z || spannableStringBuilder.length() - 1 < i3 || dynamicLayout.getLineStart(dynamicLayout.getLineCount() - 1) != spannableStringBuilder.length() - i3) {
                return spannableStringBuilder;
            }
            CharSequence charSequenceSubSequence = spannableStringBuilder.subSequence((spannableStringBuilder.length() - i3) - 1, spannableStringBuilder.length());
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder.subSequence(0, (spannableStringBuilder.length() - i3) - 1));
            spannableStringBuilder2.append((CharSequence) "\n");
            spannableStringBuilder2.append(charSequenceSubSequence);
            return spannableStringBuilder2;
        }
        float fMeasureText = i - (textPaint.measureText("... ") + i4);
        int lineStart = dynamicLayout.getLineStart(i2 - 1);
        while (lineStart < spannableStringBuilder.length() - i3 && '\n' != spannableStringBuilder.charAt(lineStart)) {
            int i5 = lineStart + 1;
            fMeasureText -= textPaint.measureText(spannableStringBuilder, lineStart, i5);
            if (fMeasureText <= 0.0f) {
                break;
            }
            lineStart = i5;
        }
        CharSequence charSequenceSubSequence2 = spannableStringBuilder.subSequence(spannableStringBuilder.length() - i3, spannableStringBuilder.length());
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(spannableStringBuilder.subSequence(0, lineStart));
        spannableStringBuilder3.append((CharSequence) "... ");
        spannableStringBuilder3.append(charSequenceSubSequence2);
        return spannableStringBuilder3;
    }
}
