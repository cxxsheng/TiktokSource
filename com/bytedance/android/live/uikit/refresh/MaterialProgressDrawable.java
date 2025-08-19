package com.bytedance.android.live.uikit.refresh;

import X.C1EPN;
import X.C1EPO;
import X.C1EPP;
import X.C1EPQ;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.Transformation;
import androidx.core.view.ViewCompat;
import com.bytedance.android.live.uikit.refresh.MaterialProgressDrawable;
import java.util.ArrayList;

/* loaded from: classes46.dex */
public final class MaterialProgressDrawable extends Drawable implements Animatable {
    public static final Interpolator k = new LinearInterpolator();
    public static final C1EPP l = new C1EPP();

    /* renamed from: m, reason: collision with root package name */
    public static final C1EPQ f6211m = new C1EPQ();
    public final ArrayList<Animation> a;
    public final C1EPN b;
    public float c;
    public final Resources d;
    public final View e;
    public C1EPO f;
    public float g;
    public double h;
    public double i;
    public boolean j;

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return (int) this.i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return (int) this.h;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.b.LJIJJ;
    }

    static {
        new AccelerateDecelerateInterpolator();
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        ArrayList<Animation> arrayList = this.a;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Animation animation = arrayList.get(i);
            if (animation.hasStarted() && !animation.hasEnded()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.e.clearAnimation();
        this.c = 0.0f;
        invalidateSelf();
        C1EPN c1epn = this.b;
        if (c1epn.LJIILJJIL) {
            c1epn.LJIILJJIL = false;
            c1epn.LIZ();
        }
        C1EPN c1epn2 = this.b;
        c1epn2.LJIIJ = 0;
        c1epn2.LJIIJJI = 0.0f;
        c1epn2.LJIIL = 0.0f;
        c1epn2.LJIILIIL = 0.0f;
        c1epn2.LJ = 0.0f;
        c1epn2.LIZ();
        c1epn2.LJFF = 0.0f;
        c1epn2.LIZ();
        c1epn2.LJI = 0.0f;
        c1epn2.LIZ();
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        reset();
        C1EPN c1epn = this.b;
        float f = c1epn.LJ;
        c1epn.LJIIJJI = f;
        float f2 = c1epn.LJFF;
        c1epn.LJIIL = f2;
        c1epn.LJIILIIL = c1epn.LJI;
        if (f2 != f) {
            this.j = true;
            setDuration(666L);
            this.e.startAnimation(this.f);
            return;
        }
        c1epn.LJIIJ = 0;
        c1epn.LJIIJJI = 0.0f;
        c1epn.LJIIL = 0.0f;
        c1epn.LJIILIIL = 0.0f;
        c1epn.LJ = 0.0f;
        c1epn.LIZ();
        c1epn.LJFF = 0.0f;
        c1epn.LIZ();
        c1epn.LJI = 0.0f;
        c1epn.LIZ();
        setDuration(1333L);
        this.e.startAnimation(this.f);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.b.LJIJJ = i;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        C1EPN c1epn = this.b;
        c1epn.LIZIZ.setColorFilter(colorFilter);
        c1epn.LIZ();
    }

    public final void LIZIZ(int i) {
        if (i == 0) {
            LIZ(56.0d, 56.0d, 12.5d, 3.0d, 12.0f, 6.0f);
        } else {
            LIZ(40.0d, 40.0d, 8.75d, 2.5d, 10.0f, 5.0f);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        int iSave = canvas.save();
        canvas.rotate(this.c, bounds.exactCenterX(), bounds.exactCenterY());
        C1EPN c1epn = this.b;
        RectF rectF = c1epn.LIZ;
        rectF.set(bounds);
        float f = c1epn.LJIIIIZZ;
        rectF.inset(f, f);
        float f2 = c1epn.LJ;
        float f3 = c1epn.LJI;
        float f4 = (f2 + f3) * 360.0f;
        float f5 = ((c1epn.LJFF + f3) * 360.0f) - f4;
        c1epn.LIZIZ.setColor(c1epn.LJIIIZ[c1epn.LJIIJ]);
        canvas.drawArc(rectF, f4, f5, false, c1epn.LIZIZ);
        if (c1epn.LJIILJJIL) {
            Path path = c1epn.LJIILL;
            if (path == null) {
                Path path2 = new Path();
                c1epn.LJIILL = path2;
                path2.setFillType(Path.FillType.EVEN_ODD);
            } else {
                path.reset();
            }
            float f6 = (((int) c1epn.LJIIIIZZ) / 2) * c1epn.LJIILLIIL;
            float fCos = (float) ((c1epn.LJIIZILJ * Math.cos(0.0d)) + bounds.exactCenterX());
            float fSin = (float) ((c1epn.LJIIZILJ * Math.sin(0.0d)) + bounds.exactCenterY());
            c1epn.LJIILL.moveTo(0.0f, 0.0f);
            c1epn.LJIILL.lineTo(c1epn.LJIJ * c1epn.LJIILLIIL, 0.0f);
            Path path3 = c1epn.LJIILL;
            float f7 = c1epn.LJIJ;
            float f8 = c1epn.LJIILLIIL;
            path3.lineTo((f7 * f8) / 2.0f, c1epn.LJIJI * f8);
            c1epn.LJIILL.offset(fCos - f6, fSin);
            c1epn.LJIILL.close();
            c1epn.LIZJ.setColor(c1epn.LJIIIZ[c1epn.LJIIJ]);
            canvas.rotate((f4 + f5) - 5.0f, bounds.exactCenterX(), bounds.exactCenterY());
            canvas.drawPath(c1epn.LJIILL, c1epn.LIZJ);
        }
        if (c1epn.LJIJJ < 255) {
            c1epn.LJIJJLI.setColor(c1epn.LJIL);
            c1epn.LJIJJLI.setAlpha(255 - c1epn.LJIJJ);
            canvas.drawCircle(bounds.exactCenterX(), bounds.exactCenterY(), bounds.width() / 2, c1epn.LJIJJLI);
        }
        canvas.restoreToCount(iSave);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.1EPR] */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.1EPO, android.view.animation.Animation] */
    public MaterialProgressDrawable(Context context, View view) {
        int[] iArr = {ViewCompat.MEASURED_STATE_MASK};
        this.a = new ArrayList<>();
        ?? r1 = new Drawable.Callback() { // from class: X.1EPR
            @Override // android.graphics.drawable.Drawable.Callback
            public final void invalidateDrawable(Drawable drawable) {
                this.a.invalidateSelf();
            }

            @Override // android.graphics.drawable.Drawable.Callback
            public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
                this.a.unscheduleSelf(runnable);
            }

            @Override // android.graphics.drawable.Drawable.Callback
            public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
                this.a.scheduleSelf(runnable, j);
            }
        };
        this.e = view;
        this.d = context.getResources();
        final C1EPN c1epn = new C1EPN(r1);
        this.b = c1epn;
        c1epn.LJIIIZ = iArr;
        c1epn.LJIIJ = 0;
        LIZIZ(1);
        ?? r12 = new Animation() { // from class: X.1EPO
            @Override // android.view.animation.Animation
            public final void applyTransformation(float f, Transformation transformation) {
                if (this.b.j) {
                    C1EPN c1epn2 = c1epn;
                    float fFloor = (float) (Math.floor(c1epn2.LJIILIIL / 0.8f) + 1.0d);
                    float f2 = c1epn2.LJIIJJI;
                    c1epn2.LJ = f2 + ((c1epn2.LJIIL - f2) * f);
                    c1epn2.LIZ();
                    float f3 = c1epn2.LJIILIIL;
                    c1epn2.LJI = f3 + ((fFloor - f3) * f);
                    c1epn2.LIZ();
                    return;
                }
                float radians = (float) Math.toRadians(r1.LJII / (c1epn.LJIIZILJ * 6.283185307179586d));
                C1EPN c1epn3 = c1epn;
                float f4 = c1epn3.LJIIL;
                float f5 = c1epn3.LJIIJJI;
                float f6 = c1epn3.LJIILIIL;
                float interpolation = f4 + ((0.8f - radians) * MaterialProgressDrawable.f6211m.getInterpolation(f));
                C1EPN c1epn4 = c1epn;
                c1epn4.LJFF = interpolation;
                c1epn4.LIZ();
                float interpolation2 = f5 + (MaterialProgressDrawable.l.getInterpolation(f) * 0.8f);
                C1EPN c1epn5 = c1epn;
                c1epn5.LJ = interpolation2;
                c1epn5.LIZ();
                C1EPN c1epn6 = c1epn;
                c1epn6.LJI = f6 + (0.25f * f);
                c1epn6.LIZ();
                MaterialProgressDrawable materialProgressDrawable = this.b;
                materialProgressDrawable.c = (f * 144.0f) + ((materialProgressDrawable.g / 5.0f) * 720.0f);
                materialProgressDrawable.invalidateSelf();
            }
        };
        r12.setRepeatCount(-1);
        r12.setRepeatMode(1);
        r12.setInterpolator(k);
        r12.setAnimationListener(new Animation.AnimationListener() { // from class: X.1EPM
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
                this.b.g = 0.0f;
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
                C1EPN c1epn2 = c1epn;
                c1epn2.LJIIJJI = c1epn2.LJ;
                float f = c1epn2.LJFF;
                c1epn2.LJIIL = f;
                c1epn2.LJIILIIL = c1epn2.LJI;
                c1epn2.LJIIJ = (c1epn2.LJIIJ + 1) % c1epn2.LJIIIZ.length;
                c1epn2.LJ = f;
                c1epn2.LIZ();
                MaterialProgressDrawable materialProgressDrawable = this.b;
                if (materialProgressDrawable.j) {
                    materialProgressDrawable.j = false;
                    animation.setDuration(1333L);
                    C1EPN c1epn3 = c1epn;
                    if (c1epn3.LJIILJJIL) {
                        c1epn3.LJIILJJIL = false;
                        c1epn3.LIZ();
                        return;
                    }
                    return;
                }
                materialProgressDrawable.g = (materialProgressDrawable.g + 1.0f) % 5.0f;
            }
        });
        this.f = r12;
    }

    public final void LIZ(double d, double d2, double d3, double d4, float f, float f2) {
        double dCeil;
        C1EPN c1epn = this.b;
        float f3 = this.d.getDisplayMetrics().density;
        double d5 = f3;
        this.h = d * d5;
        this.i = d2 * d5;
        float f4 = ((float) d4) * f3;
        c1epn.LJII = f4;
        c1epn.LIZIZ.setStrokeWidth(f4);
        c1epn.LIZ();
        c1epn.LJIIZILJ = d3 * d5;
        c1epn.LJIIJ = 0;
        c1epn.LJIJ = (int) (f * f3);
        c1epn.LJIJI = (int) (f2 * f3);
        float fMin = Math.min((int) this.h, (int) this.i);
        double d6 = c1epn.LJIIZILJ;
        if (d6 > 0.0d && fMin >= 0.0f) {
            dCeil = (fMin / 2.0f) - d6;
        } else {
            dCeil = Math.ceil(c1epn.LJII / 2.0f);
        }
        c1epn.LJIIIIZZ = (float) dCeil;
    }
}
