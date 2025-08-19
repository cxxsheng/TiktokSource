package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rY5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1596900rY5 extends ReplacementSpan implements InterfaceC1596920rY7 {
    public int a;
    public int b;
    public int c = 1;
    public int d;
    public int e;
    public int f;

    @Override // X.InterfaceC1596920rY7
    public final void LIZLLL(int i) {
    }

    @Override // X.InterfaceC1596920rY7
    public final void LJ(int i) {
    }

    @Override // X.InterfaceC1596920rY7
    public final void LJFF(int i) {
    }

    @Override // X.InterfaceC1596920rY7
    public final void LJI(boolean z) {
    }

    @Override // X.InterfaceC1596920rY7
    public final void LJII(float f) {
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(paint, "paint");
    }

    @Override // X.InterfaceC1596920rY7
    public final void setAlpha(int i) {
    }

    @Override // X.InterfaceC1596920rY7
    public final void LIZJ(int i) {
        this.c = i;
    }

    @Override // X.InterfaceC1596920rY7
    public final void Q8(int i) {
        this.d = i;
    }

    @Override // X.InterfaceC1596920rY7
    public final void LIZ(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override // X.InterfaceC1596920rY7
    public final void LIZIZ(int i, int i2) {
        this.e = i;
        this.f = i2;
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        int i3;
        int i4;
        int i5;
        Intrinsics.checkNotNullParameter(paint, "paint");
        int i6 = this.a + this.e + this.f;
        if (fontMetricsInt != null) {
            switch (this.c) {
                case 1:
                    i3 = (fontMetricsInt.bottom + fontMetricsInt.top) / 2;
                    i4 = this.b / 2;
                    i5 = i3 - i4;
                    break;
                case 2:
                    i3 = (fontMetricsInt.descent + fontMetricsInt.ascent) / 2;
                    i4 = this.b / 2;
                    i5 = i3 - i4;
                    break;
                case 3:
                    i5 = -this.b;
                    break;
                case 4:
                    i3 = fontMetricsInt.descent;
                    i4 = this.b;
                    i5 = i3 - i4;
                    break;
                case 5:
                    i5 = fontMetricsInt.top;
                    break;
                case 6:
                    i5 = fontMetricsInt.ascent;
                    break;
                default:
                    i3 = (fontMetricsInt.bottom + fontMetricsInt.top) / 2;
                    i4 = this.b / 2;
                    i5 = i3 - i4;
                    break;
            }
            int i7 = i5 + this.d;
            fontMetricsInt.top = i7;
            fontMetricsInt.ascent = i7;
            int i8 = this.b;
            fontMetricsInt.bottom = i8 + i7;
            fontMetricsInt.descent = i8 + i7;
        }
        return i6;
    }
}
