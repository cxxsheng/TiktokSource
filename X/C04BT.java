package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.style.ReplacementSpan;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.04BT, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04BT extends ReplacementSpan {
    public final int a;
    public final int b;
    public final Paint c;
    public int d;
    public final Boolean e;
    public final RectF f;
    public final boolean g;

    public C04BT(Context context, int i, int i2) {
        this.e = Boolean.FALSE;
        this.g = true;
        this.a = (int) TypedValue.applyDimension(1, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i2);
    }

    public C04BT(Context context, int i, Boolean bool) {
        this(context, i, R.color.TextSecondary);
        this.e = bool;
        Paint paint = new Paint();
        this.c = paint;
        this.f = new RectF();
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = this.g ? GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.BGInput) : R.color.BGInput;
        paint.setAntiAlias(true);
        paint.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        paint.setStyle(Paint.Style.FILL);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        CharSequence charSequenceSubSequence = charSequence.subSequence(i, i2);
        TextPaint textPaint = new TextPaint(paint);
        textPaint.setTextSize(this.a);
        int iMeasureText = (int) textPaint.measureText(charSequenceSubSequence.toString());
        this.d = iMeasureText;
        return iMeasureText;
    }

    public C04BT(Context context, int i, int i2, int i3, Boolean bool) {
        this.e = Boolean.FALSE;
        this.g = true;
        this.g = false;
        this.a = (int) TypedValue.applyDimension(1, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        this.b = i2;
        this.e = bool;
        Paint paint = new Paint();
        this.c = paint;
        this.f = new RectF();
        paint.setAntiAlias(true);
        paint.setColor(i3);
        paint.setStyle(Paint.Style.FILL);
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        if (this.e.booleanValue()) {
            float f2 = i4;
            this.f.set(f, paint.ascent() + f2, this.d + f, f2 + paint.descent());
            canvas.drawRoundRect(this.f, 8.0f, 8.0f, this.c);
        }
        CharSequence charSequenceSubSequence = charSequence.subSequence(i, i2);
        TextPaint textPaint = new TextPaint(paint);
        textPaint.setTextSize(this.a);
        textPaint.setColor(this.b);
        Paint.FontMetricsInt fontMetricsInt = textPaint.getFontMetricsInt();
        canvas.drawText(charSequenceSubSequence.toString(), f, i4 - ((((((fontMetricsInt.descent + i4) + i4) + fontMetricsInt.ascent) / 2) - ((i5 + i3) / 2)) / 2), textPaint);
    }
}
