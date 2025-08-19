package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.ReplacementSpan;
import com.ss.android.ugc.aweme.text.TextSpanOpt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04BI, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04BI extends ReplacementSpan {
    public final int a;
    public final int b;
    public TextPaint c;

    public final TextPaint LIZ(Paint paint) {
        TextPaint textPaint;
        if (!TextSpanOpt.LIZ() || (textPaint = this.c) == null) {
            this.c = new TextPaint(paint);
        } else {
            textPaint.set(paint);
        }
        TextPaint textPaint2 = this.c;
        if (textPaint2 != null) {
            textPaint2.setTextSize(this.a);
        }
        TextPaint textPaint3 = this.c;
        if (textPaint3 != null) {
            textPaint3.setColor(this.b);
        }
        TextPaint textPaint4 = this.c;
        if (textPaint4 == null) {
            return new TextPaint(paint);
        }
        return textPaint4;
    }

    public C04BI(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence text, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        Intrinsics.checkNotNullParameter(text, "text");
        String strSubstring = text.toString().substring(i, i2);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return (int) LIZ(paint).measureText(strSubstring);
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence text, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(paint, "paint");
        String strSubstring = text.toString().substring(i, i2);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
        TextPaint textPaintLIZ = LIZ(paint);
        Paint.FontMetricsInt fontMetricsInt2 = textPaintLIZ.getFontMetricsInt();
        int i6 = fontMetricsInt.descent;
        int i7 = ((i6 - fontMetricsInt.ascent) / 2) - i6;
        int i8 = fontMetricsInt2.descent;
        canvas.drawText(strSubstring, f, i4 - (i7 - (((i8 - fontMetricsInt2.ascent) / 2) - i8)), textPaintLIZ);
    }
}
