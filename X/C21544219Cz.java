package X;

import Y.AUListenerS174S0300000_44;
import android.animation.Animator;
import android.content.Context;
import android.graphics.Camera;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.ViewPropertyAnimator;
import android.view.animation.Animation;
import android.view.animation.Interpolator;
import android.view.animation.Transformation;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ad.splash.utils.ScreenUtils;
import com.ss.android.ad.splash.utils.SplashAdLogger;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.19Cz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21544219Cz {
    public View LIZ;
    public ViewPropertyAnimator LIZIZ;
    public C847220X5h LIZJ;
    public final Interpolator LIZLLL;
    public float LJ;
    public int LJFF;
    public int LJI;
    public int LJII;
    public int LJIIIIZZ;
    public float LJIIIZ;
    public float LJIIJ;
    public int LJIIJJI;
    public int LJIIL;
    public float LJIILIIL;
    public float LJIILJJIL;

    public C21544219Cz() {
        this(0);
    }

    public final void LIZIZ() {
        this.LJ = 0.0f;
        View view = this.LIZ;
        if (view != null) {
            view.setClipToOutline(false);
        }
        View view2 = this.LIZ;
        if (view2 != null) {
            view2.setOutlineProvider(null);
        }
    }

    public final void LIZ() {
        View view = this.LIZ;
        if (view != null) {
            view.clearAnimation();
            Animation animation = view.getAnimation();
            if (animation != null) {
                animation.cancel();
            }
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
            LIZIZ();
        }
        ViewPropertyAnimator viewPropertyAnimator = this.LIZIZ;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        C847220X5h c847220X5h = this.LIZJ;
        if (c847220X5h != null) {
            c847220X5h.cancel();
        }
        this.LIZ = null;
    }

    public C21544219Cz(int i) {
        this.LIZLLL = PathInterpolatorCompat.create(1.0f, 0.0f, 1.0f, 0.87f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24, types: [X.19D1] */
    /* JADX WARN: Type inference failed for: r1v7, types: [X.0X5h, android.view.animation.Animation] */
    public final void LIZJ(final View target, final boolean z) {
        Intrinsics.checkNotNullParameter(target, "target");
        Context context = target.getContext();
        if (context == null) {
            return;
        }
        this.LIZ = target;
        this.LJI = ScreenUtils.LIZ(context);
        this.LJFF = ScreenUtils.LIZIZ(context, false);
        this.LJIIIZ = C0X7D.LIZJ(context, 52.0f);
        this.LJIIJ = C0X7D.LIZJ(context, 180.0f);
        this.LJ = C0X7D.LIZJ(context, 17.0f);
        final Ref.FloatRef floatRef = new Ref.FloatRef();
        final Ref.FloatRef floatRef2 = new Ref.FloatRef();
        float f = (this.LJFF - this.LJIIIZ) / (this.LJI - this.LJIIJ);
        final Ref.FloatRef floatRef3 = new Ref.FloatRef();
        floatRef3.element = 1.0f;
        if (f <= 0.513f) {
            float f2 = this.LJFF - this.LJIIIZ;
            floatRef.element = f2;
            float f3 = f2 / 0.513f;
            floatRef2.element = f3;
            floatRef3.element = f3 / this.LJI;
        } else {
            float f4 = this.LJI - this.LJIIJ;
            floatRef2.element = f4;
            float f5 = f4 * 0.513f;
            floatRef.element = f5;
            floatRef3.element = f5 / this.LJFF;
        }
        target.setOutlineProvider(new ViewOutlineProvider() { // from class: X.19D0
            public boolean LIZ;

            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view, Outline outline) {
                if (view != null) {
                    C21544219Cz c21544219Cz = this.LIZIZ;
                    Ref.FloatRef floatRef4 = floatRef;
                    Ref.FloatRef floatRef5 = floatRef2;
                    boolean z2 = z;
                    if (!this.LIZ) {
                        this.LIZ = true;
                        int i = (int) ((c21544219Cz.LJFF - floatRef4.element) / 2.0f);
                        c21544219Cz.LJII = i;
                        int i2 = (int) ((c21544219Cz.LJI - floatRef5.element) / 2.0f);
                        c21544219Cz.LJIIIIZZ = i2;
                        c21544219Cz.LJIILIIL = i;
                        c21544219Cz.LJIILJJIL = i2;
                    }
                    if (!z2) {
                        c21544219Cz.LJIIJJI = view.getWidth() - c21544219Cz.LJFF;
                        c21544219Cz.LJIIL = view.getHeight() - c21544219Cz.LJI;
                    }
                    if (outline != null) {
                        outline.setRoundRect(c21544219Cz.LJII + (c21544219Cz.LJIIJJI / 2), c21544219Cz.LJIIIIZZ + (c21544219Cz.LJIIL / 2), (view.getWidth() - c21544219Cz.LJII) - (c21544219Cz.LJIIJJI / 2), (view.getHeight() - c21544219Cz.LJIIIIZZ) - (c21544219Cz.LJIIL / 2), c21544219Cz.LJ);
                    }
                }
            }
        });
        target.setClipToOutline(true);
        target.setScaleX(floatRef3.element);
        target.setScaleY(floatRef3.element);
        final ?? r0 = new InterfaceC847250X5k() { // from class: X.19D1
            public boolean LIZ;

            @Override // X.InterfaceC847250X5k
            public final void LIZ(float f6) {
                if (0.4f <= f6 && f6 <= 1.0f && !this.LIZ) {
                    this.LIZ = true;
                    C21544219Cz c21544219Cz = this;
                    ViewPropertyAnimator viewPropertyAnimatorAnimate = target.animate();
                    final C21544219Cz c21544219Cz2 = this;
                    View view = target;
                    Ref.FloatRef floatRef4 = floatRef3;
                    ViewPropertyAnimator interpolator = viewPropertyAnimatorAnimate.setDuration(600L).setInterpolator(c21544219Cz2.LIZLLL);
                    interpolator.setUpdateListener(new AUListenerS174S0300000_44(view, floatRef4, c21544219Cz2, 2));
                    interpolator.setListener(new Animator.AnimatorListener() { // from class: X.19D2
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animator) {
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animator) {
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animator) {
                            c21544219Cz2.LIZIZ();
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                            c21544219Cz2.getClass();
                            c21544219Cz2.LIZIZ();
                        }
                    }).start();
                    c21544219Cz.LIZIZ = viewPropertyAnimatorAnimate;
                }
            }
        };
        ?? r1 = new Animation(r0) { // from class: X.0X5h
            public final float a;
            public final float b;
            public final InterfaceC847250X5k c;
            public Camera d;
            public float e;
            public float f;
            public final Interpolator g;
            public final Interpolator h;

            {
                Intrinsics.checkNotNullParameter(r0, "processCallback");
                this.a = -15.0f;
                this.b = 0.0f;
                this.c = r0;
                this.g = PathInterpolatorCompat.create(0.13f, 0.39f, 0.16f, 0.99f);
                this.h = PathInterpolatorCompat.create(0.0f, 0.11f, 0.14f, 1.0f);
            }

            @Override // android.view.animation.Animation
            public final void applyTransformation(float f6, Transformation transformation) {
                Matrix matrix;
                float f7;
                super.applyTransformation(f6, transformation);
                this.c.LIZ(f6);
                Camera camera = this.d;
                if (camera == null) {
                    return;
                }
                if (transformation != null) {
                    matrix = transformation.getMatrix();
                } else {
                    matrix = null;
                }
                camera.save();
                if (0.0f <= f6) {
                    if (f6 <= 0.68f) {
                        float interpolation = this.g.getInterpolation((f6 - 0.0f) / 0.68f);
                        float f8 = this.a;
                        float f9 = f8 + ((this.b - f8) * interpolation);
                        SplashAdLogger splashAdLogger = SplashAdLogger.SHOW;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("yzInterceptTime");
                        sb.append(interpolation);
                        sb.append(",interceptTime");
                        sb.append(f6);
                        SplashAdLogger.aLogD$default(splashAdLogger, "SplashAd3DAnimation", StringBuilderCache.release(sb), 0L, 4, null);
                        float f10 = this.f;
                        float fCos = (float) (((-f10) * 2.0f * (1 - interpolation)) + (f10 - (f10 * Math.cos(Math.toRadians(Math.abs(f9))))));
                        f7 = 0.0f;
                        camera.translate(0.0f, fCos, (float) (0.0f + (this.f * Math.sin(Math.toRadians(Math.abs(f9))))));
                    } else {
                        f7 = 0.0f;
                    }
                    if (0.0f <= f6 && f6 <= 0.96f) {
                        float interpolation2 = this.h.getInterpolation((f6 - f7) / 0.96f);
                        float f11 = this.a;
                        camera.rotateX(f11 + ((this.b - f11) * interpolation2));
                    }
                }
                camera.getMatrix(matrix);
                camera.restore();
                if (matrix != null) {
                    matrix.preTranslate(-this.e, -this.f);
                    matrix.postTranslate(this.e, this.f);
                }
            }

            @Override // android.view.animation.Animation
            public final void initialize(int i, int i2, int i3, int i4) {
                super.initialize(i, i2, i3, i4);
                this.d = new Camera();
                this.e = i / 2.0f;
                this.f = i2 / 2.0f;
                setDuration(1000L);
            }
        };
        this.LIZJ = r1;
        View view = this.LIZ;
        if (view != 0) {
            view.startAnimation(r1);
        }
    }
}
