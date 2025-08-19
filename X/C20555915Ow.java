package X;

import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import kotlin.jvm.JvmStatic;

/* renamed from: X.15Ow, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20555915Ow {
    @JvmStatic
    public static StaticLayout LIZ(CharSequence charSequence, int i, TextPaint textPaint, int i2, Layout.Alignment alignment, TextUtils.TruncateAt truncateAt, int i3, int i4) {
        int i5 = Build.VERSION.SDK_INT;
        StaticLayout.Builder indents = StaticLayout.Builder.obtain(charSequence, 0, i, textPaint, i2).setAlignment(alignment).setLineSpacing(0.0f, 1.0f).setIncludePad(false).setEllipsize(truncateAt).setEllipsizedWidth(i3).setMaxLines(i4).setTextDirection(TextDirectionHeuristics.LTR).setBreakStrategy(0).setHyphenationFrequency(0).setIndents(null, null);
        if (i5 >= 26) {
            indents.setJustificationMode(0);
            if (i5 >= 28) {
                indents.setUseLineSpacingFromFallbacks(false);
            }
        }
        return indents.build();
    }
}
