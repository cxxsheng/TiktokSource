package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* renamed from: X.0rYS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1597130rYS extends C1597150rYU {
    public float b;

    @Override // X.C1597000rYF
    public final float LIZ(float f) {
        return f;
    }

    public C1597130rYS(Drawable drawable) {
        super(drawable);
        this.b = 1.0f;
    }

    @Override // X.C1597000rYF
    public final float LIZIZ(int i, Paint paint) {
        Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
        return (((fontMetricsInt.descent + fontMetricsInt.ascent) / 2.0f) - ((getDrawable().getBounds().bottom * this.b) / 2.0f)) + i;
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
        canvas.save();
        canvas.translate(f, 0.0f);
        float f2 = this.b;
        canvas.scale(f2, f2);
        canvas.translate(0.0f, LIZIZ(i4, paint));
        drawable.draw(canvas);
        canvas.restore();
    }
}
