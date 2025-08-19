package androidx.swiperefreshlayout.widget;

import X.C2287401EYl;
import Y.AUListenerS234S0200000_49;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.core.view.ViewCompat;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import androidx.swiperefreshlayout.widget.CircularProgressDrawable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public final class CircularProgressDrawable extends Drawable implements Animatable {
    public static final Interpolator g = new LinearInterpolator();
    public static final FastOutSlowInInterpolator h = new FastOutSlowInInterpolator();
    public static final int[] i = {ViewCompat.MEASURED_STATE_MASK};
    public final C2287401EYl a;
    public float b;
    public final Resources c;
    public Animator d;
    public float e;
    public boolean f;

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.a.LJIJI;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.d.isRunning();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.d.cancel();
        this.b = 0.0f;
        C2287401EYl c2287401EYl = this.a;
        if (c2287401EYl.LJIILIIL) {
            c2287401EYl.LJIILIIL = false;
        }
        c2287401EYl.LIZ(0);
        C2287401EYl c2287401EYl2 = this.a;
        c2287401EYl2.LJIIJ = 0.0f;
        c2287401EYl2.LJIIJJI = 0.0f;
        c2287401EYl2.LJIIL = 0.0f;
        c2287401EYl2.LJ = 0.0f;
        c2287401EYl2.LJFF = 0.0f;
        c2287401EYl2.LJI = 0.0f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        this.d.cancel();
        C2287401EYl c2287401EYl = this.a;
        float f = c2287401EYl.LJ;
        c2287401EYl.LJIIJ = f;
        float f2 = c2287401EYl.LJFF;
        c2287401EYl.LJIIJJI = f2;
        c2287401EYl.LJIIL = c2287401EYl.LJI;
        if (f2 != f) {
            this.f = true;
            this.d.setDuration(666L);
            this.d.start();
            return;
        }
        c2287401EYl.LIZ(0);
        C2287401EYl c2287401EYl2 = this.a;
        c2287401EYl2.LJIIJ = 0.0f;
        c2287401EYl2.LJIIJJI = 0.0f;
        c2287401EYl2.LJIIL = 0.0f;
        c2287401EYl2.LJ = 0.0f;
        c2287401EYl2.LJFF = 0.0f;
        c2287401EYl2.LJI = 0.0f;
        this.d.setDuration(1332L);
        this.d.start();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        this.a.LJIJI = i2;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.a.LIZIZ.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public final void LIZJ(int i2) {
        if (i2 == 0) {
            LIZIZ(11.0f, 3.0f, 12.0f, 6.0f);
        } else {
            LIZIZ(7.5f, 2.5f, 10.0f, 5.0f);
        }
        invalidateSelf();
    }

    public CircularProgressDrawable(Context context) {
        context.getClass();
        this.c = context.getResources();
        final C2287401EYl c2287401EYl = new C2287401EYl();
        this.a = c2287401EYl;
        c2287401EYl.LJIIIIZZ = i;
        c2287401EYl.LIZ(0);
        c2287401EYl.LJII = 2.5f;
        c2287401EYl.LIZIZ.setStrokeWidth(2.5f);
        invalidateSelf();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS234S0200000_49(c2287401EYl, this, 0));
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setRepeatMode(1);
        valueAnimatorOfFloat.setInterpolator(g);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.1EYm
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                this.b.e = 0.0f;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
                this.b.LIZ(1.0f, c2287401EYl, true);
                C2287401EYl c2287401EYl2 = c2287401EYl;
                c2287401EYl2.LJIIJ = c2287401EYl2.LJ;
                c2287401EYl2.LJIIJJI = c2287401EYl2.LJFF;
                c2287401EYl2.LJIIL = c2287401EYl2.LJI;
                c2287401EYl2.LIZ((c2287401EYl2.LJIIIZ + 1) % c2287401EYl2.LJIIIIZZ.length);
                CircularProgressDrawable circularProgressDrawable = this.b;
                if (circularProgressDrawable.f) {
                    circularProgressDrawable.f = false;
                    animator.cancel();
                    animator.setDuration(1332L);
                    animator.start();
                    C2287401EYl c2287401EYl3 = c2287401EYl;
                    if (c2287401EYl3.LJIILIIL) {
                        c2287401EYl3.LJIILIIL = false;
                        return;
                    }
                    return;
                }
                circularProgressDrawable.e += 1.0f;
            }
        });
        this.d = valueAnimatorOfFloat;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.b, bounds.exactCenterX(), bounds.exactCenterY());
        C2287401EYl c2287401EYl = this.a;
        RectF rectF = c2287401EYl.LIZ;
        float f = c2287401EYl.LJIILLIIL;
        float fMin = (c2287401EYl.LJII / 2.0f) + f;
        if (f <= 0.0f) {
            fMin = (Math.min(bounds.width(), bounds.height()) / 2.0f) - Math.max((c2287401EYl.LJIIZILJ * c2287401EYl.LJIILL) / 2.0f, c2287401EYl.LJII / 2.0f);
        }
        rectF.set(bounds.centerX() - fMin, bounds.centerY() - fMin, bounds.centerX() + fMin, bounds.centerY() + fMin);
        float f2 = c2287401EYl.LJ;
        float f3 = c2287401EYl.LJI;
        float f4 = (f2 + f3) * 360.0f;
        float f5 = ((c2287401EYl.LJFF + f3) * 360.0f) - f4;
        c2287401EYl.LIZIZ.setColor(c2287401EYl.LJIJJ);
        c2287401EYl.LIZIZ.setAlpha(c2287401EYl.LJIJI);
        float f6 = c2287401EYl.LJII / 2.0f;
        rectF.inset(f6, f6);
        canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, c2287401EYl.LIZLLL);
        float f7 = -f6;
        rectF.inset(f7, f7);
        canvas.drawArc(rectF, f4, f5, false, c2287401EYl.LIZIZ);
        if (c2287401EYl.LJIILIIL) {
            Path path = c2287401EYl.LJIILJJIL;
            if (path == null) {
                Path path2 = new Path();
                c2287401EYl.LJIILJJIL = path2;
                path2.setFillType(Path.FillType.EVEN_ODD);
            } else {
                path.reset();
            }
            float fMin2 = Math.min(rectF.width(), rectF.height()) / 2.0f;
            float f8 = (c2287401EYl.LJIIZILJ * c2287401EYl.LJIILL) / 2.0f;
            c2287401EYl.LJIILJJIL.moveTo(0.0f, 0.0f);
            c2287401EYl.LJIILJJIL.lineTo(c2287401EYl.LJIIZILJ * c2287401EYl.LJIILL, 0.0f);
            Path path3 = c2287401EYl.LJIILJJIL;
            float f9 = c2287401EYl.LJIIZILJ;
            float f10 = c2287401EYl.LJIILL;
            path3.lineTo((f9 * f10) / 2.0f, c2287401EYl.LJIJ * f10);
            c2287401EYl.LJIILJJIL.offset((fMin2 + rectF.centerX()) - f8, rectF.centerY() + (c2287401EYl.LJII / 2.0f));
            c2287401EYl.LJIILJJIL.close();
            c2287401EYl.LIZJ.setColor(c2287401EYl.LJIJJ);
            c2287401EYl.LIZJ.setAlpha(c2287401EYl.LJIJI);
            canvas.save();
            canvas.rotate(f4 + f5, rectF.centerX(), rectF.centerY());
            canvas.drawPath(c2287401EYl.LJIILJJIL, c2287401EYl.LIZJ);
            canvas.restore();
        }
        canvas.restore();
    }

    public static void LIZLLL(float f, C2287401EYl c2287401EYl) {
        if (f > 0.75f) {
            float f2 = (f - 0.75f) / 0.25f;
            int[] iArr = c2287401EYl.LJIIIIZZ;
            int i2 = c2287401EYl.LJIIIZ;
            int i3 = iArr[i2];
            int i4 = iArr[(i2 + 1) % iArr.length];
            c2287401EYl.LJIJJ = ((((i3 >> 24) & 255) + ((int) ((((i4 >> 24) & 255) - r8) * f2))) << 24) | ((((i3 >> 16) & 255) + ((int) ((((i4 >> 16) & 255) - r7) * f2))) << 16) | ((((i3 >> 8) & 255) + ((int) ((((i4 >> 8) & 255) - r6) * f2))) << 8) | ((i3 & 255) + ((int) (f2 * ((i4 & 255) - r4))));
            return;
        }
        c2287401EYl.LJIJJ = c2287401EYl.LJIIIIZZ[c2287401EYl.LJIIIZ];
    }

    public final void LIZ(float f, C2287401EYl c2287401EYl, boolean z) {
        float interpolation;
        float interpolation2;
        if (this.f) {
            LIZLLL(f, c2287401EYl);
            float fFloor = (float) (Math.floor(c2287401EYl.LJIIL / 0.8f) + 1.0d);
            float f2 = c2287401EYl.LJIIJ;
            float f3 = c2287401EYl.LJIIJJI;
            c2287401EYl.LJ = f2 + (((f3 - 0.01f) - f2) * f);
            c2287401EYl.LJFF = f3;
            float f4 = c2287401EYl.LJIIL;
            c2287401EYl.LJI = f4 + ((fFloor - f4) * f);
            return;
        }
        if (f == 1.0f && !z) {
            return;
        }
        float f5 = c2287401EYl.LJIIL;
        if (f < 0.5f) {
            interpolation2 = c2287401EYl.LJIIJ;
            interpolation = (h.getInterpolation(f / 0.5f) * 0.79f) + 0.01f + interpolation2;
        } else {
            interpolation = c2287401EYl.LJIIJ + 0.79f;
            interpolation2 = interpolation - (((1.0f - h.getInterpolation((f - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
        }
        float f6 = f5 + (0.20999998f * f);
        float f7 = (f + this.e) * 216.0f;
        c2287401EYl.LJ = interpolation2;
        c2287401EYl.LJFF = interpolation;
        c2287401EYl.LJI = f6;
        this.b = f7;
    }

    public final void LIZIZ(float f, float f2, float f3, float f4) {
        C2287401EYl c2287401EYl = this.a;
        float f5 = this.c.getDisplayMetrics().density;
        float f6 = f2 * f5;
        c2287401EYl.LJII = f6;
        c2287401EYl.LIZIZ.setStrokeWidth(f6);
        c2287401EYl.LJIILLIIL = f * f5;
        c2287401EYl.LIZ(0);
        c2287401EYl.LJIIZILJ = (int) (f3 * f5);
        c2287401EYl.LJIJ = (int) (f4 * f5);
    }
}
