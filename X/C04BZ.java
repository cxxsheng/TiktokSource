package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.ReplacementSpan;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04BZ, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04BZ extends ReplacementSpan {
    public final int a;
    public final float b;

    public C04BZ(int i, float f) {
        this.a = i;
        this.b = f;
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence text, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        Intrinsics.checkNotNullParameter(text, "text");
        CharSequence charSequenceSubSequence = text.subSequence(i, i2);
        TextPaint textPaint = new TextPaint(paint);
        textPaint.setTextSize(this.a);
        return (int) textPaint.measureText(charSequenceSubSequence.toString());
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence text, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(paint, "paint");
        CharSequence charSequenceSubSequence = text.subSequence(i, i2);
        TextPaint textPaint = new TextPaint(paint);
        textPaint.setTextSize(this.a);
        canvas.drawText(charSequenceSubSequence.toString(), f, i4 + this.b, textPaint);
    }
}
