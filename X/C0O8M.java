package X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.core.view.ViewCompat;
import com.bytedance.android.replay.ReplayContext;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* renamed from: X.0O8M, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O8M extends AbstractC2287641EZj implements InterfaceC564930Lyy {
    public int d;
    public int e;
    public boolean f;
    public boolean g;
    public boolean h;
    public final boolean i;
    public final Path j;
    public final Paint k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f1905m;
    public int n;
    public int o;
    public float p;
    public float q;
    public final float r;
    public float s;

    /* renamed from: t, reason: collision with root package name */
    public int f1906t;
    public final float u;
    public final float v;
    public float w;
    public Animator x;
    public final RectF y;

    @Override // X.AbstractC2287641EZj, X.InterfaceC2287771EZw
    public final boolean LJ() {
        return this.i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Animator animator = this.x;
        if (animator != null) {
            animator.removeAllListeners();
            this.x.end();
            this.x = null;
        }
    }

    @Override // X.AbstractC2287641EZj, X.InterfaceC2287771EZw
    public void setPrimaryColors(int... iArr) {
        if (iArr.length > 0 && !this.f) {
            this.e = iArr[0];
            this.f = false;
        }
        if (iArr.length > 1 && !this.g) {
            this.d = iArr[1];
            this.g = false;
        }
    }

    @Override // X.AbstractC2287641EZj, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C0O8M(Context context) {
        super(context, null, 0);
        this.n = -1;
        this.y = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        this.b = C2287831Ea2.LIZLLL;
        this.j = new Path();
        Paint paint = new Paint();
        this.k = paint;
        paint.setAntiAlias(true);
        this.r = InterpolatorC2287511EYw.LIZJ(7.0f);
        this.u = InterpolatorC2287511EYw.LIZJ(20.0f);
        this.v = InterpolatorC2287511EYw.LIZJ(7.0f);
        paint.setStrokeWidth(InterpolatorC2287511EYw.LIZJ(3.0f));
        setMinimumHeight(InterpolatorC2287511EYw.LIZJ(100.0f));
        if (isInEditMode()) {
            this.l = 1000;
            this.w = 1.0f;
            this.f1906t = 270;
        } else {
            this.w = 0.0f;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, new int[]{R.attr.__res_0x7f040c94, R.attr.__res_0x7f040ca7, R.attr.__res_0x7f040cc6});
        this.i = typedArrayObtainStyledAttributes.getBoolean(1, this.i);
        this.d = typedArrayObtainStyledAttributes.getColor(0, -1);
        this.g = true;
        this.e = typedArrayObtainStyledAttributes.getColor(2, -14540254);
        this.f = true;
        this.g = typedArrayObtainStyledAttributes.hasValue(0);
        this.f = typedArrayObtainStyledAttributes.hasValue(2);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int height;
        float f;
        float f2;
        float f3;
        int width = getWidth();
        if (isInEditMode()) {
            height = getHeight();
        } else {
            height = this.o;
        }
        this.j.reset();
        this.j.lineTo(0.0f, this.l);
        Path path = this.j;
        int i = this.n;
        float f4 = 2.0f;
        if (i >= 0) {
            f = i;
        } else {
            f = width / 2.0f;
        }
        float f5 = width;
        path.quadTo(f, this.f1905m + r3, f5, this.l);
        this.j.lineTo(f5, 0.0f);
        this.k.setColor(this.e);
        canvas.drawPath(this.j, this.k);
        if (this.p > 0.0f) {
            this.k.setColor(this.d);
            float f6 = height;
            float f7 = f6 / InterpolatorC2287511EYw.LIZIZ;
            float f8 = 1.0f;
            float f9 = 7.0f;
            float f10 = (f5 * 1.0f) / 7.0f;
            float f11 = this.q;
            float f12 = f10 * f11;
            if (f11 > 1.0f) {
                f2 = ((f11 - 1.0f) * f10) / f11;
            } else {
                f2 = 0.0f;
            }
            float f13 = f12 - f2;
            if (f11 > 1.0f) {
                f3 = (((f11 - 1.0f) * f6) / 2.0f) / f11;
            } else {
                f3 = 0.0f;
            }
            float f14 = f6 - f3;
            int i2 = 0;
            do {
                this.k.setAlpha((int) (this.p * (f8 - ((Math.abs(r13) / f9) * f4)) * 255.0f * (1.0d - (1.0d / Math.pow((f7 / 800.0d) + 1.0d, 15.0d)))));
                float f15 = this.r * (1.0f - (1.0f / ((f7 / 10.0f) + 1.0f)));
                canvas.drawCircle(((f5 / 2.0f) - (f15 / 2.0f)) + (((i2 + f8) - 4.0f) * f13), f14 / 2.0f, f15, this.k);
                i2++;
                f8 = 1.0f;
                f9 = 7.0f;
                f4 = 2.0f;
            } while (i2 < 7);
            this.k.setAlpha(255);
        }
        if (this.x != null || isInEditMode()) {
            float f16 = this.u;
            float f17 = this.w;
            float f18 = f16 * f17;
            float f19 = this.v * f17;
            this.k.setColor(this.d);
            this.k.setStyle(Paint.Style.FILL);
            float f20 = f5 / f4;
            float f21 = height / f4;
            canvas.drawCircle(f20, f21, f18, this.k);
            this.k.setStyle(Paint.Style.STROKE);
            float f22 = f19 + f18;
            canvas.drawCircle(f20, f21, f22, this.k);
            this.k.setColor((this.e & ViewCompat.MEASURED_SIZE_MASK) | 1426063360);
            this.k.setStyle(Paint.Style.FILL);
            this.y.set(f20 - f18, f21 - f18, f20 + f18, f18 + f21);
            canvas.drawArc(this.y, 270.0f, this.f1906t, true, this.k);
            this.k.setStyle(Paint.Style.STROKE);
            this.y.set(f20 - f22, f21 - f22, f20 + f22, f21 + f22);
            canvas.drawArc(this.y, 270.0f, this.f1906t, false, this.k);
            this.k.setStyle(Paint.Style.FILL);
        }
        if (this.s > 0.0f) {
            this.k.setColor(this.d);
            canvas.drawCircle(f5 / 2.0f, height / 2.0f, this.s, this.k);
        }
        super.dispatchDraw(canvas);
    }

    @Override // X.AbstractC2287641EZj, X.InterfaceC2287771EZw
    public final int LJIILL(SmartRefreshLayout smartRefreshLayout, boolean z) {
        Animator animator = this.x;
        if (animator != null) {
            animator.removeAllListeners();
            this.x.end();
            this.x = null;
        }
        int width = getWidth();
        int i = this.o;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.u, (float) Math.sqrt((width * width) + (i * i)));
        valueAnimatorOfFloat.setDuration(400L);
        valueAnimatorOfFloat.addUpdateListener(new C0O8N(this, (byte) 3));
        valueAnimatorOfFloat.start();
        return 400;
    }

    @Override // X.AbstractC2287641EZj, X.InterfaceC2287771EZw
    public final void LJIIIIZZ(float f, int i, int i2) {
        this.n = i;
        invalidate();
    }

    @Override // X.AbstractC2287641EZj, X.InterfaceC2287841Ea3
    public final void LJIILLIIL(RefreshLayout refreshLayout, RefreshState refreshState, RefreshState refreshState2) {
        int i = C0O8O.LIZ[refreshState2.ordinal()];
        if (i != 1 && i != 2) {
            return;
        }
        this.p = 1.0f;
        this.w = 0.0f;
        this.s = 0.0f;
    }

    @Override // X.AbstractC2287641EZj, X.InterfaceC2287771EZw
    public final void LJIIJ(RefreshLayout refreshLayout, int i, int i2) {
        this.l = i - 1;
        this.h = false;
        InterpolatorC2287511EYw interpolatorC2287511EYw = new InterpolatorC2287511EYw(1);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setInterpolator(interpolatorC2287511EYw);
        valueAnimatorOfFloat.addUpdateListener(new C0O8N(this, (byte) 2));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(interpolatorC2287511EYw);
        valueAnimatorOfFloat2.addUpdateListener(new C0O8N(this, (byte) 0));
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 360);
        valueAnimatorOfInt.setDuration(720L);
        valueAnimatorOfInt.setRepeatCount(-1);
        valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfInt.addUpdateListener(new C0O8N(this, (byte) 4));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(valueAnimatorOfFloat, valueAnimatorOfFloat2, valueAnimatorOfInt);
        animatorSet.start();
        int i3 = this.f1905m;
        float f = i3;
        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(i3, 0, -((int) (0.8f * f)), 0, -((int) (f * 0.4f)), 0);
        valueAnimatorOfInt2.addUpdateListener(new C0O8N(this, (byte) 1));
        valueAnimatorOfInt2.setInterpolator(new InterpolatorC2287511EYw(1));
        valueAnimatorOfInt2.setDuration(800L);
        valueAnimatorOfInt2.start();
        this.x = animatorSet;
    }

    @Override // X.AbstractC2287641EZj, X.InterfaceC2287771EZw
    public final void LIZ(float f, int i, int i2, boolean z, int i3) {
        this.o = i;
        if (z || this.h) {
            this.h = true;
            this.l = Math.min(i2, i);
            this.f1905m = (int) (Math.max(0, i - i2) * 1.9f);
            this.q = f;
            invalidate();
        }
    }
}
