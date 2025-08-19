package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.ReplacementSpan;
import com.ss.android.ugc.aweme.experiment.RefreshOpt;

/* renamed from: X.08eO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2209308eO extends ReplacementSpan {
    public final float a;
    public final Integer b;
    public TextPaint c;

    public C2209308eO(float f) {
        this.a = f;
    }

    public final TextPaint LIZ(Paint paint) {
        TextPaint textPaint;
        if (RefreshOpt.LIZ()) {
            TextPaint textPaint2 = this.c;
            if (textPaint2 == null) {
                this.c = new TextPaint(paint);
            } else {
                textPaint2.set(paint);
            }
            textPaint = this.c;
        } else {
            textPaint = new TextPaint(paint);
        }
        textPaint.setTextSize(this.a);
        Integer num = this.b;
        if (num != null) {
            textPaint.setColor(num.intValue());
        }
        return textPaint;
    }

    public C2209308eO(float f, int i) {
        this.a = f;
        this.b = Integer.valueOf(i);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        CharSequence charSequenceSubSequence;
        if (RefreshOpt.LIZ()) {
            charSequenceSubSequence = charSequence.toString().subSequence(i, i2);
        } else {
            charSequenceSubSequence = charSequence.subSequence(i, i2);
        }
        return (int) LIZ(paint).measureText(charSequenceSubSequence.toString());
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        CharSequence charSequenceSubSequence;
        if (RefreshOpt.LIZ()) {
            charSequenceSubSequence = charSequence.toString().subSequence(i, i2);
        } else {
            charSequenceSubSequence = charSequence.subSequence(i, i2);
        }
        TextPaint textPaintLIZ = LIZ(paint);
        Paint.FontMetricsInt fontMetricsInt = textPaintLIZ.getFontMetricsInt();
        Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
        canvas.drawText(charSequenceSubSequence.toString(), f, (i4 - (((((fontMetricsInt.descent + i4) + i4) + fontMetricsInt.ascent) / 2.0f) - ((((fontMetricsInt2.top + i4) + i4) + fontMetricsInt2.bottom) / 2.0f))) - 0, textPaintLIZ);
    }
}
