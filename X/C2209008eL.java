package X;

import android.text.TextPaint;
import android.widget.TextView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08eL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2209008eL {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(TextView textView, String prefixText, String postfixText, String labelText, float f, int i, int i2) {
        int measuredWidth;
        Intrinsics.checkNotNullParameter(prefixText, "prefixText");
        Intrinsics.checkNotNullParameter(postfixText, "postfixText");
        Intrinsics.checkNotNullParameter(labelText, "labelText");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(prefixText);
        sb.append(labelText);
        sb.append(postfixText);
        String strRelease = StringBuilderCache.release(sb);
        if (textView == null || (measuredWidth = textView.getMeasuredWidth()) <= 0) {
            return strRelease;
        }
        TextPaint paint = textView.getPaint();
        float fMeasureText = paint.measureText(prefixText);
        float fMeasureText2 = paint.measureText(postfixText);
        float textSize = paint.getTextSize();
        paint.setTextSize(f);
        float fMeasureText3 = paint.measureText(labelText);
        paint.setTextSize(textSize);
        float f2 = fMeasureText + fMeasureText3;
        float f3 = i * 2;
        float f4 = i2 * 2;
        float maxLines = measuredWidth * textView.getMaxLines();
        if (fMeasureText2 + f2 + f3 + f4 <= maxLines) {
            return strRelease;
        }
        int iBreakText = paint.breakText(postfixText, 0, postfixText.length(), true, maxLines - ((f2 + f3) + f4), null);
        StringBuilder sb2 = StringBuilderCache.get();
        String strSubstring = postfixText.substring(0, iBreakText - 3);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        sb2.append(strSubstring);
        sb2.append("...");
        String strRelease2 = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(prefixText);
        sb3.append(labelText);
        sb3.append(strRelease2);
        return StringBuilderCache.release(sb3);
    }
}
