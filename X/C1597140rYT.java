package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* renamed from: X.0rYT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1597140rYT extends C1597150rYU {
    public float b;

    @Override // X.C1597000rYF
    public final float LIZ(float f) {
        return f;
    }

    @Override // X.C1597000rYF
    public final float LIZIZ(int i, Paint paint) {
        return 0.0f;
    }

    public C1597140rYT(Drawable drawable) {
        super(drawable);
        this.b = 1.0f;
    }

    @Override // X.C1597000rYF, android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Rect bounds = getDrawable().getBounds();
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
            int i3 = fontMetricsInt2.bottom - fontMetricsInt2.top;
            int i4 = bounds.bottom - bounds.top;
            this.b = paint.getTextSize() / i4;
            int i5 = i4 / 2;
            int i6 = i3 / 4;
            int i7 = i5 - i6;
            int i8 = -(i5 + i6);
            fontMetricsInt.ascent = i8;
            fontMetricsInt.top = i8;
            fontMetricsInt.bottom = i7;
            fontMetricsInt.descent = i7;
        }
        return (int) ((bounds.right * this.b) + 0);
    }

    @Override // X.C1597000rYF, android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        Drawable drawable = getDrawable();
        float f2 = (drawable.getBounds().bottom - drawable.getBounds().top) * this.b;
        canvas.save();
        canvas.translate(f, (i3 + ((i5 - i3) / 2.0f)) - (f2 / 2.0f));
        float f3 = this.b;
        canvas.scale(f3, f3);
        drawable.draw(canvas);
        canvas.restore();
    }
}
