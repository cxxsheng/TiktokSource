package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.style.ImageSpan;
import android.widget.TextView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.text.TextSpanOpt;
import kotlin.Pair;

/* renamed from: X.08lQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2252908lQ extends ImageSpan {
    public final int a;
    public final float b;
    public final boolean c;
    public int d;
    public float e;
    public TextPaint f;

    public final TextPaint LIZ(Paint paint) {
        if (TextSpanOpt.LIZ()) {
            if (this.f == null) {
                this.f = new TextPaint();
            }
            this.f.set(paint);
            this.f.setTextSize(this.b);
            this.f.setColor(this.a);
            return this.f;
        }
        TextPaint textPaint = new TextPaint(paint);
        textPaint.set(paint);
        textPaint.setTextSize(this.b);
        textPaint.setColor(this.a);
        return textPaint;
    }

    public C2252908lQ(TextView textView, Drawable drawable, Pair pair) {
        super(drawable, 1);
        this.e = UnitUtils.dp2px(2.0d);
        this.a = textView.getCurrentTextColor();
        this.b = textView.getTextSize();
        this.c = true;
        getDrawable().setBounds(0, 0, Math.max(((Integer) pair.getFirst()).intValue(), 0), Math.max(((Integer) pair.getSecond()).intValue(), 0));
    }

    public C2252908lQ(TextView textView, int i, boolean z, Pair<Integer, Integer> pair) {
        super(textView.getResources().getDrawable(i), 1);
        this.e = UnitUtils.dp2px(2.0d);
        this.a = textView.getCurrentTextColor();
        this.b = textView.getTextSize();
        this.c = z;
        getDrawable().setBounds(0, 0, Math.max(pair.getFirst().intValue(), 0), Math.max(pair.getSecond().intValue(), 0));
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return (int) (getDrawable().getBounds().right + this.e + LIZ(paint).measureText(charSequence, i, i2));
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        Drawable drawable = getDrawable();
        float f2 = f + 0;
        int i6 = i4 + this.d;
        if (this.c) {
            f2 += getDrawable().getBounds().right + this.e;
        }
        TextPaint textPaintLIZ = LIZ(paint);
        Paint.FontMetricsInt fontMetricsInt = textPaintLIZ.getFontMetricsInt();
        canvas.drawText(charSequence, i, i2, f2, i6 - (((((fontMetricsInt.descent + i6) + i6) + fontMetricsInt.ascent) / 2.0f) - ((i5 + i3) / 2.0f)), textPaintLIZ);
        if (this.c) {
            canvas.translate((f2 - getDrawable().getBounds().right) - this.e, (i5 - drawable.getBounds().bottom) / 2.0f);
        } else {
            canvas.translate(f2 + textPaintLIZ.measureText(charSequence, i, i2) + this.e, (i5 - drawable.getBounds().bottom) / 2.0f);
        }
        drawable.draw(canvas);
    }
}
