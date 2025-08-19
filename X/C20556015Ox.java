package X;

import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Ox, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20556015Ox {
    @JvmStatic
    public static StaticLayout LIZ(CharSequence text, int i, TextPaint paint, int i2, Layout.Alignment alignment, TextUtils.TruncateAt truncateAt, int i3, int i4) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(paint, "paint");
        Intrinsics.checkNotNullParameter(alignment, "alignment");
        int i5 = Build.VERSION.SDK_INT;
        StaticLayout.Builder indents = StaticLayout.Builder.obtain(text, 0, i, paint, i2).setAlignment(alignment).setLineSpacing(0.0f, 1.0f).setIncludePad(false).setEllipsize(truncateAt).setEllipsizedWidth(i3).setMaxLines(i4).setTextDirection(TextDirectionHeuristics.FIRSTSTRONG_LTR).setBreakStrategy(0).setHyphenationFrequency(0).setIndents(null, null);
        Intrinsics.checkNotNullExpressionValue(indents, "obtain(text, start, end,…eftIndents, rightIndents)");
        if (i5 >= 26) {
            indents.setJustificationMode(0);
            if (i5 >= 28) {
                indents.setUseLineSpacingFromFallbacks(false);
            }
        }
        return indents.build();
    }
}
