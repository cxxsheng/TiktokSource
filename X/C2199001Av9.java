package X;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.AbsSeekBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.minilunaplayer.views.seek.SeekBar;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.1Av9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2199001Av9 extends Drawable implements Animatable {
    public static final int d = C1098904Bk.LIZIZ(ReportExperiment.MASK_REPORT);
    public static final int e = C1098904Bk.LIZIZ(80);
    public ValueAnimator a;
    public final float b = C1098904Bk.LIZIZ(3);
    public final Paint c;

    @Override // android.graphics.drawable.Drawable
    @Deprecated(message = "Deprecated in Java")
    public final int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        ValueAnimator valueAnimator = this.a;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        ValueAnimator valueAnimator = this.a;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return false;
        }
        return true;
    }

    public C2199001Av9() {
        Paint paint = new Paint();
        this.c = paint;
        paint.setColor(C1900440zRf.LIZ(R.color.__res_0x7f0608f6, null));
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        View view;
        ValueAnimator valueAnimator = this.a;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(2000L);
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setInterpolator(new InterpolatorC299830BiM(19));
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        this.a = valueAnimatorOfFloat;
        valueAnimatorOfFloat.start();
        Drawable.Callback callback = getCallback();
        if ((callback instanceof SeekBar) && (view = (View) callback) != null) {
            view.invalidate();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        AbsSeekBar absSeekBar;
        Float f;
        View view;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Drawable.Callback callback = getCallback();
        Object animatedValue = null;
        if ((callback instanceof SeekBar) && (absSeekBar = (AbsSeekBar) callback) != null) {
            ValueAnimator valueAnimator = this.a;
            if (valueAnimator != null) {
                animatedValue = valueAnimator.getAnimatedValue();
            }
            if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
                float fFloatValue = f.floatValue();
                float width = (absSeekBar.getWidth() - absSeekBar.getPaddingRight()) - absSeekBar.getPaddingLeft();
                if (width < 0.0f) {
                    width = 0.0f;
                }
                int width2 = (absSeekBar.getWidth() - absSeekBar.getPaddingStart()) - absSeekBar.getPaddingEnd();
                float f2 = (width2 + r4) * fFloatValue;
                float f3 = d;
                float f4 = f2 - f3;
                float fCoerceIn = RangesKt___RangesKt.coerceIn(f4, 0.0f, width);
                float fCoerceIn2 = RangesKt___RangesKt.coerceIn((f3 - ((r4 - e) * fFloatValue)) + f4, 0.0f, width);
                Rect bounds = absSeekBar.getThumb().getBounds();
                Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
                float f5 = (bounds.bottom - bounds.top) / 2;
                float f6 = this.b / 2;
                float f7 = SeekBar.z;
                canvas.drawRoundRect(fCoerceIn, f5 - f6, fCoerceIn2, f6 + f5, f7, f7, this.c);
                ValueAnimator valueAnimator2 = this.a;
                if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                    Drawable.Callback callback2 = getCallback();
                    if ((callback2 instanceof SeekBar) && (view = (View) callback2) != null) {
                        view.invalidate();
                    }
                }
            }
        }
    }
}
