package X;

import android.text.DynamicLayout;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Wl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21594819Wl {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final SpannableStringBuilder LIZ(SpannableStringBuilder spannableStringBuilder, TextPaint paint, int i, int i2) {
        float fMeasureText;
        int i3;
        Intrinsics.checkNotNullParameter(spannableStringBuilder, "spannableStringBuilder");
        Intrinsics.checkNotNullParameter(paint, "paint");
        DynamicLayout dynamicLayout = new DynamicLayout(spannableStringBuilder, paint, i, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
        if (dynamicLayout.getLineCount() <= 1) {
            return spannableStringBuilder;
        }
        CharSequence charSequenceSubSequence = spannableStringBuilder.subSequence(spannableStringBuilder.length() - i2, spannableStringBuilder.length());
        Intrinsics.checkNotNullExpressionValue(charSequenceSubSequence, "subSequence(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("...");
        sb.append((Object) charSequenceSubSequence);
        float fMeasureText2 = i - paint.measureText(StringBuilderCache.release(sb));
        int lineStart = dynamicLayout.getLineStart(0);
        while (lineStart < spannableStringBuilder.length() - i2) {
            if (Character.isHighSurrogate(spannableStringBuilder.charAt(lineStart))) {
                fMeasureText = paint.measureText(spannableStringBuilder, lineStart, lineStart + 2);
                i3 = 2;
            } else {
                fMeasureText = paint.measureText(spannableStringBuilder, lineStart, lineStart + 1);
                i3 = 1;
            }
            fMeasureText2 -= fMeasureText;
            if (fMeasureText2 <= 0.0f) {
                break;
            }
            lineStart += i3;
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder.subSequence(0, lineStart));
        spannableStringBuilder2.append((CharSequence) "...");
        spannableStringBuilder2.append(charSequenceSubSequence);
        return spannableStringBuilder2;
    }

    @JvmStatic
    public static final SpannableStringBuilder LIZIZ(SpannableStringBuilder spannableStringBuilder, TextPaint paint, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(spannableStringBuilder, "spannableStringBuilder");
        Intrinsics.checkNotNullParameter(paint, "paint");
        DynamicLayout dynamicLayout = new DynamicLayout(spannableStringBuilder, paint, i, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
        if (dynamicLayout.getLineCount() <= i2) {
            return spannableStringBuilder;
        }
        float fMeasureText = i - (paint.measureText("...") + i4);
        int lineStart = dynamicLayout.getLineStart(i2 - 1);
        while (lineStart < spannableStringBuilder.length() - i3 && '\n' != spannableStringBuilder.charAt(lineStart)) {
            int i5 = lineStart + 1;
            fMeasureText -= paint.measureText(spannableStringBuilder, lineStart, i5);
            if (fMeasureText <= 0.0f) {
                break;
            }
            lineStart = i5;
        }
        if (lineStart > 0 && Character.isHighSurrogate(spannableStringBuilder.charAt(lineStart - 1))) {
            lineStart++;
        }
        CharSequence charSequenceSubSequence = spannableStringBuilder.subSequence(spannableStringBuilder.length() - i3, spannableStringBuilder.length());
        Intrinsics.checkNotNullExpressionValue(charSequenceSubSequence, "subSequence(...)");
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder.subSequence(0, lineStart));
        spannableStringBuilder2.append((CharSequence) "...");
        spannableStringBuilder2.append(charSequenceSubSequence);
        return spannableStringBuilder2;
    }
}
