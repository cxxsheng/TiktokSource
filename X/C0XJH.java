package X;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;

/* renamed from: X.0XJH, reason: invalid class name */
/* loaded from: classes14.dex */
public class C0XJH implements LineHeightSpan {
    public int a;

    public C0XJH(float f) {
        this.a = (int) Math.ceil(f);
    }

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        int i5 = fontMetricsInt.descent;
        int i6 = this.a;
        if (i5 > i6) {
            int iMin = Math.min(i6, i5);
            fontMetricsInt.descent = iMin;
            fontMetricsInt.bottom = iMin;
            fontMetricsInt.ascent = 0;
            fontMetricsInt.top = 0;
            return;
        }
        int i7 = fontMetricsInt.ascent;
        if ((-i7) + i5 > i6) {
            fontMetricsInt.bottom = i5;
            int i8 = (-i6) + i5;
            fontMetricsInt.ascent = i8;
            fontMetricsInt.top = i8;
            return;
        }
        int i9 = fontMetricsInt.bottom;
        if ((-i7) + i9 > i6) {
            fontMetricsInt.top = i7;
            fontMetricsInt.bottom = i7 + i6;
            return;
        }
        int i10 = fontMetricsInt.top;
        if ((-i10) + i9 > i6) {
            fontMetricsInt.top = i9 - i6;
            return;
        }
        double d = (i6 - ((-i10) + i9)) / 2.0f;
        fontMetricsInt.top = (int) (i10 - Math.ceil(d));
        int iFloor = (int) (fontMetricsInt.bottom + Math.floor(d));
        fontMetricsInt.bottom = iFloor;
        fontMetricsInt.ascent = fontMetricsInt.top;
        fontMetricsInt.descent = iFloor;
    }
}
