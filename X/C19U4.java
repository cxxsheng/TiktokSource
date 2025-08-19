package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.style.ReplacementSpan;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.19U4, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19U4 extends ReplacementSpan {
    public static final C21588419Tz d = new Object() { // from class: X.19Tz
    };
    public final C19U5 a;
    public final Paint b;
    public final Paint c;

    public C19U4(C19U5 config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
        Paint paint = new Paint();
        paint.setColor(config.LIZJ);
        this.b = paint;
        Paint paint2 = new Paint();
        paint2.setTextSize(config.LJII);
        paint2.setColor(config.LIZ);
        paint2.setFakeBoldText(true);
        if (config.LIZIZ) {
            paint2.setTypeface(Typeface.DEFAULT_BOLD);
        }
        this.c = paint2;
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        if (charSequence == null) {
            return 0;
        }
        C19U5 c19u5 = this.a;
        int i3 = c19u5.LJIIIZ * 2;
        int length = c19u5.LJIIL.length();
        C19U5 c19u52 = this.a;
        return i3 + (length * c19u52.LJII) + c19u52.LJ + c19u52.LJI + c19u52.LJIIIIZZ;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(paint, "paint");
        if (charSequence == null) {
            return;
        }
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        float f2 = fontMetrics.descent - fontMetrics.ascent;
        Paint.FontMetrics fontMetrics2 = this.c.getFontMetrics();
        float f3 = fontMetrics2.descent - fontMetrics2.ascent;
        this.c.measureText(charSequence, i, i2);
        float f4 = 2;
        float f5 = (paint.getFontMetrics().descent - ((f2 - f3) / f4)) - this.c.getFontMetrics().descent;
        C19U5 c19u5 = this.a;
        float f6 = (c19u5.LJIIJ - f3) / f4;
        int i6 = c19u5.LJIIIZ;
        int length = c19u5.LJIIL.length();
        C19U5 c19u52 = this.a;
        int i7 = (length * c19u52.LJII) + c19u52.LJ + c19u52.LJI;
        float f7 = (f + ((i6 * 2) + (i7 + r3))) - c19u52.LJIIIIZZ;
        float f8 = i4 + f5;
        float f9 = (this.c.getFontMetrics().ascent + f8) - f6;
        float fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(f9, i3);
        float fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(this.a.LJIIJ + f9, i5);
        float f10 = this.a.LIZLLL;
        canvas.drawRoundRect(f, fCoerceAtLeast, f7, fCoerceAtMost, f10, f10, this.b);
        float f11 = f + i6;
        float f12 = ((fCoerceAtLeast + fCoerceAtMost) / f4) - (this.a.LJFF / 2);
        int iSave = canvas.save();
        try {
            canvas.translate(f11, f12);
            this.a.LJIIJJI.draw(canvas);
            canvas.restoreToCount(iSave);
            String string = charSequence.subSequence(i, i2).toString();
            C19U5 c19u53 = this.a;
            canvas.drawText(string, f11 + c19u53.LJ + c19u53.LJI, f8, this.c);
        } catch (Throwable th) {
            canvas.restoreToCount(iSave);
            throw th;
        }
    }
}
