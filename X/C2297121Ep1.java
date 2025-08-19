package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.style.ClickableSpan;

/* renamed from: X.1Ep1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2297121Ep1 extends C2297101Eoz {
    public final ClickableSpan LJIIJ;

    @Override // X.C2297101Eoz, X.AbstractC2297081Eox
    public final void LIZ(Canvas canvas, TextPaint textPaint, Paint paint, CharSequence charSequence) {
        int color = textPaint.getColor();
        boolean zIsUnderlineText = textPaint.isUnderlineText();
        this.LJIIJ.updateDrawState(textPaint);
        boolean zIsUnderlineText2 = textPaint.isUnderlineText();
        textPaint.setUnderlineText(zIsUnderlineText);
        super.LIZ(canvas, textPaint, paint, charSequence);
        if (zIsUnderlineText2) {
            paint.setColor(textPaint.getColor());
            RectF rectF = this.LJII;
            float f = rectF.left;
            float f2 = this.LJFF;
            canvas.drawLine(f, f2, rectF.right, f2, paint);
        }
        textPaint.setColor(color);
    }

    public C2297121Ep1(Character ch, float f, int i, int i2, ClickableSpan clickableSpan) {
        super(ch, f, i, i2);
        this.LJIIJ = clickableSpan;
    }
}
