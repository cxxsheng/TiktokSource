package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* renamed from: X.1Eoz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2297101Eoz extends AbstractC2297081Eox<Character> {
    public MetricAffectingSpan LJIIIZ;

    public C2297101Eoz(Character ch, float f, int i, int i2) {
        super(f, i, i2, ch);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC2297081Eox
    public void LIZ(Canvas canvas, TextPaint textPaint, Paint paint, CharSequence charSequence) {
        TextPaint textPaint2;
        if (this.LJIIIZ != null) {
            textPaint2 = new TextPaint(textPaint);
            this.LJIIIZ.updateDrawState(textPaint2);
        } else {
            textPaint2 = textPaint;
        }
        canvas.drawText(new char[]{((Character) this.LIZ).charValue()}, 0, 1, this.LJ, this.LJFF, textPaint2);
    }
}
