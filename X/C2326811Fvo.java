package X;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.1Fvo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2326811Fvo implements LineHeightSpan {
    public final int a;

    public C2326811Fvo(int i) {
        this.a = i;
    }

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        if (fontMetricsInt == null) {
            return;
        }
        C2324781FsX.LIZ("LineSpaceSpan", String.valueOf(fontMetricsInt));
        int i5 = fontMetricsInt.descent;
        int i6 = i5 - fontMetricsInt.ascent;
        if (i6 <= 0) {
            return;
        }
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(i5 * ((this.a * 1.0f) / i6));
        fontMetricsInt.descent = iRoundToInt;
        fontMetricsInt.ascent = iRoundToInt - this.a;
    }
}
