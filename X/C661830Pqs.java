package X;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pqs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C661830Pqs extends AbstractC661840Pqt {
    public CharSequence LJIIJ;
    public Typeface LJIIJJI;
    public final TextPaint LJIIL;
    public float LJIILIIL;

    public C661830Pqs() {
        Typeface DEFAULT = Typeface.DEFAULT;
        Intrinsics.checkNotNullExpressionValue(DEFAULT, "DEFAULT");
        this.LJIIJJI = DEFAULT;
        TextPaint textPaint = new TextPaint();
        textPaint.setAntiAlias(true);
        this.LJIIL = textPaint;
    }

    public final void LIZIZ(Canvas canvas) {
        int iSave;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        CharSequence charSequence = this.LJIIJ;
        this.LJIIL.setTextAlign(Paint.Align.CENTER);
        this.LJIIL.setTypeface(this.LJIIJJI);
        if (charSequence != null && charSequence.length() != 0 && this.LJI && this.LIZ > 0.0f) {
            this.LJIIL.setAlpha((int) (this.LIZ * 255));
            this.LJIIIZ.reset();
            if (this.LJFF == 0.0f) {
                iSave = 0;
            } else {
                iSave = canvas.save();
                canvas.rotate(this.LJFF);
            }
            if (this.LIZLLL == 0.0f && this.LJ == 0.0f) {
                this.LJIIIIZZ.set(this.LJII);
            } else {
                this.LJIIIZ.setTranslate(this.LIZLLL, this.LJ);
                this.LJIIIZ.mapRect(this.LJIIIIZZ, this.LJII);
            }
            if (this.LIZIZ == 1.0f && this.LIZJ == 1.0f) {
                this.LJIIL.setTextSize(this.LJIILIIL);
            } else {
                this.LJIIIZ.reset();
                this.LJIIIZ.setScale(this.LIZIZ, this.LIZJ, this.LJIIIIZZ.centerX(), this.LJIIIIZZ.centerY());
                this.LJIIL.setTextSize(this.LJIILIIL * Math.max(this.LIZIZ, this.LIZJ));
                Matrix matrix = this.LJIIIZ;
                RectF rectF = this.LJIIIIZZ;
                matrix.mapRect(rectF, rectF);
            }
            int length = charSequence.length();
            Paint.FontMetrics fontMetrics = this.LJIIL.getFontMetrics();
            float fCenterX = this.LJIIIIZZ.centerX();
            RectF rectF2 = this.LJIIIIZZ;
            canvas.drawText(charSequence, 0, length, fCenterX, ((rectF2.top + (rectF2.height() / 2.0f)) - (fontMetrics.top / 2.0f)) - (fontMetrics.bottom / 2.0f), this.LJIIL);
            if (iSave > 0) {
                canvas.restoreToCount(iSave);
            }
        }
    }
}
