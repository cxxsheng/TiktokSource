package X;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;

/* renamed from: X.0FPo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C393850FPo implements LineHeightSpan {
    public final float a;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final float f;
    public int k;
    public int l;
    public final int b = 0;
    public int g = Integer.MIN_VALUE;
    public int h = Integer.MIN_VALUE;
    public int i = Integer.MIN_VALUE;
    public int j = Integer.MIN_VALUE;

    public C393850FPo(float f, float f2, int i, boolean z, boolean z2) {
        this.a = f;
        this.c = i;
        this.d = z;
        this.e = z2;
        this.f = f2;
        if ((0.0f <= f2 && f2 <= 1.0f) || f2 == -1.0f) {
            return;
        }
        "topRatio should be in [0..1] range or -1".toString();
        throw new IllegalStateException("topRatio should be in [0..1] range or -1");
    }

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        boolean z;
        boolean z2;
        int i5;
        int i6;
        double dCeil;
        int i7 = fontMetricsInt.descent;
        int i8 = fontMetricsInt.ascent;
        if (i7 - i8 <= 0) {
            return;
        }
        if (i == this.b) {
            z = true;
        } else {
            z = false;
        }
        if (i2 == this.c) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z && z2 && this.d && this.e) {
            return;
        }
        if (this.g == Integer.MIN_VALUE) {
            int iCeil = (int) Math.ceil(this.a);
            int i9 = iCeil - (i7 - i8);
            float fAbs = this.f;
            if (fAbs == -1.0f) {
                fAbs = Math.abs(fontMetricsInt.ascent) / (fontMetricsInt.descent - fontMetricsInt.ascent);
            }
            if (i9 <= 0) {
                dCeil = Math.ceil(i9 * fAbs);
            } else {
                dCeil = Math.ceil(i9 * (1.0f - fAbs));
            }
            int i10 = fontMetricsInt.descent;
            int i11 = ((int) dCeil) + i10;
            this.i = i11;
            int i12 = i11 - iCeil;
            this.h = i12;
            if (this.d) {
                i12 = fontMetricsInt.ascent;
            }
            this.g = i12;
            if (this.e) {
                i11 = i10;
            }
            this.j = i11;
            this.k = fontMetricsInt.ascent - i12;
            this.l = i11 - i10;
        }
        if (z) {
            i5 = this.g;
        } else {
            i5 = this.h;
        }
        fontMetricsInt.ascent = i5;
        if (z2) {
            i6 = this.j;
        } else {
            i6 = this.i;
        }
        fontMetricsInt.descent = i6;
    }
}
