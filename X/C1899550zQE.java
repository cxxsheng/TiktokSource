package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import com.GlobalProxyLancet;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zQE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1899550zQE extends ReplacementSpan {
    public float a;
    public int b;
    public int c;
    public int d;
    public float e;

    public C1899550zQE(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = DuxUnitExtensionKt.LJIIIIZZ(8);
        this.c = 255;
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.TextPrimary);
    }

    public final void LIZ(C1725810uu0 config) {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        Intrinsics.checkNotNullParameter(config, "config");
        Integer num = config.LIZ;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = this.b;
        }
        this.b = iIntValue;
        Integer num2 = config.LIZIZ;
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        } else {
            iIntValue2 = this.d;
        }
        this.d = iIntValue2;
        Integer num3 = config.LIZJ;
        if (num3 != null) {
            iIntValue3 = num3.intValue();
        } else {
            iIntValue3 = this.c;
        }
        this.c = iIntValue3;
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        float fMeasureText = paint.measureText("a");
        int i3 = this.b;
        double d = fMeasureText;
        double d2 = (((i3 * 1.5d) / d) + 0.5d) * d;
        this.e = (((float) d2) - i3) / 2;
        return (int) d2;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(paint, "paint");
        int color = paint.getColor();
        int alpha = paint.getAlpha();
        this.a = ((paint.getFontMetrics().descent - paint.getFontMetrics().ascent) - this.b) / 2;
        paint.setColor(this.d);
        paint.setAlpha(this.c);
        canvas.save();
        canvas.translate(f + this.e, i4 + paint.getFontMetrics().ascent + this.a);
        float f2 = this.b;
        canvas.drawOval(0.0f, 0.0f, f2, f2, paint);
        canvas.restore();
        paint.setColor(color);
        paint.setAlpha(alpha);
    }
}
