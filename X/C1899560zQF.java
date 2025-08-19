package X;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import com.GlobalProxyLancet;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMFormatFpsOptExp;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zQF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1899560zQF extends ReplacementSpan {
    public Animator a;
    public float b;
    public final int c;
    public int d;
    public final int e;
    public float f;
    public final boolean g;
    public long h;

    public final void LIZ() {
        ValueAnimator valueAnimator;
        Animator animator = this.a;
        if (animator != null) {
            animator.removeAllListeners();
            if ((animator instanceof ValueAnimator) && (valueAnimator = (ValueAnimator) animator) != null) {
                valueAnimator.removeAllUpdateListeners();
            }
            animator.cancel();
        }
    }

    public C1899560zQF(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = DuxUnitExtensionKt.LJIIIIZZ(8);
        this.d = 255;
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f0603d9);
        Lazy lazy = IMFormatFpsOptExp.LIZ;
        this.g = IMFormatFpsOptExp.LJ;
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        float fMeasureText = paint.measureText("a");
        int i3 = this.c;
        double d = fMeasureText;
        double d2 = (((i3 * 1.5d) / d) + 0.5d) * d;
        this.f = (((float) d2) - i3) / 2;
        return (int) d2;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(paint, "paint");
        int color = paint.getColor();
        int alpha = paint.getAlpha();
        this.b = ((paint.getFontMetrics().descent - paint.getFontMetrics().ascent) - this.c) / 2;
        paint.setColor(this.e);
        paint.setAlpha(this.d);
        float f2 = f + this.f;
        float f3 = i4 + paint.getFontMetrics().ascent + this.b;
        int iSave = canvas.save();
        canvas.translate(f2, f3);
        try {
            float f4 = this.c;
            canvas.drawOval(0.0f, 0.0f, f4, f4, paint);
            canvas.restoreToCount(iSave);
            paint.setColor(color);
            paint.setAlpha(alpha);
        } catch (Throwable th) {
            canvas.restoreToCount(iSave);
            throw th;
        }
    }
}
