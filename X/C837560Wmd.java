package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;

/* renamed from: X.0Wmd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C837560Wmd extends ReplacementSpan {
    public final Integer a;

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
    }

    public C837560Wmd() {
        this(null);
    }

    public C837560Wmd(Integer num) {
        this.a = num;
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Integer num = this.a;
        if (num != null) {
            return num.intValue();
        }
        if (charSequence != null) {
            return (int) paint.measureText(charSequence, i, i2);
        }
        return 0;
    }
}
