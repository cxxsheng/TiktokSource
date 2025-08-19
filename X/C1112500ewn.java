package X;

import Y.AUListenerS0S0100006_25;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.animation.OvershootInterpolator;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.0ewn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1112500ewn {
    public Function4<? super Boolean, ? super Float, ? super Float, ? super Float, Unit> LIZ;
    public Function0<Unit> LIZIZ;
    public Function0<Unit> LIZJ;
    public float LJI;
    public float LJII;
    public float LJIIIIZZ;
    public float LJIIIZ;
    public float LJIIL;
    public float LJIILIIL;
    public float LJIILL;
    public float LJIILLIIL;
    public boolean LJIIZILJ;
    public boolean LJIJ;
    public Point LIZLLL = new Point(0, 0);
    public final RectF LJ = new RectF();
    public final RectF LJFF = new RectF();
    public float LJIIJ = 1.0f;
    public float LJIIJJI = 0.3f;
    public float LJIILJJIL = 0.3f;
    public String LJIJI = "align_canvas";
    public final C1112510ewo LJIJJ = new AbstractC1112530ewq() { // from class: X.0ewo
        @Override // X.InterfaceC2384981IHt
        public final void LIZIZ() {
            C1113830eyw.LIZ("CutClipAreaHelper", "onScaleBegin");
        }

        @Override // X.InterfaceC2384981IHt
        public final void LIZJ() {
            C1113830eyw.LIZ("CutClipAreaHelper", "onScaleEnd");
        }

        @Override // X.InterfaceC2384981IHt
        public final void LJFF() {
            C1113830eyw.LIZ("CutClipAreaHelper", "onMoveBegin");
        }

        @Override // X.InterfaceC2384981IHt
        public final void onMoveEnd() {
            C1113830eyw.LIZ("CutClipAreaHelper", "onMoveEnd");
        }

        @Override // X.InterfaceC2384981IHt
        public final void onDown(MotionEvent event) {
            Intrinsics.checkNotNullParameter(event, "event");
            C1113830eyw.LIZ("CutClipAreaHelper", "onDown");
            Function0<Unit> function0 = this.LIZ.LIZIZ;
            if (function0 != null) {
                function0.invoke();
            }
        }

        @Override // X.InterfaceC2384981IHt
        public final boolean LJIIJ(C2384991IHu c2384991IHu) {
            C1112500ewn c1112500ewn = this.LIZ;
            if (c1112500ewn.LJIIJ * c1112500ewn.LJIILJJIL * c2384991IHu.LIZIZ() > 50.0f) {
                return true;
            }
            this.LIZ.LJIILJJIL *= c2384991IHu.LIZIZ();
            this.LIZ.LIZ(true);
            this.LIZ.LJIJ = true;
            return true;
        }

        @Override // X.InterfaceC2384981IHt
        public final void onUp(MotionEvent event) {
            Intrinsics.checkNotNullParameter(event, "event");
            C1113830eyw.LIZ("CutClipAreaHelper", "onUp");
            C1112500ewn c1112500ewn = this.LIZ;
            if (Intrinsics.areEqual(c1112500ewn.LJIJI, "align_canvas")) {
                c1112500ewn.LIZIZ(c1112500ewn.LJIIJJI, c1112500ewn.LJIIL, c1112500ewn.LJIILIIL);
                return;
            }
            float f = c1112500ewn.LJI;
            float f2 = 2;
            float f3 = c1112500ewn.LJIIIIZZ / f2;
            float f4 = f - f3;
            RectF rectF = c1112500ewn.LJ;
            if (f4 <= rectF.left && f + f3 >= rectF.right) {
                float f5 = c1112500ewn.LJII;
                float f6 = c1112500ewn.LJIIIZ / f2;
                if (f5 - f6 <= rectF.top && f5 + f6 >= rectF.bottom) {
                    Function0<Unit> function0 = c1112500ewn.LIZJ;
                    if (function0 == null) {
                        return;
                    }
                    function0.invoke();
                    return;
                }
            }
            c1112500ewn.LIZIZ(1.0f, 0.0f, 0.0f);
        }

        @Override // X.InterfaceC2384981IHt
        public final boolean LJI(C2384961IHr detector) {
            boolean z;
            Intrinsics.checkNotNullParameter(detector, "detector");
            C1112500ewn c1112500ewn = this.LIZ;
            float f = c1112500ewn.LJI;
            PointF pointF = detector.LJIIL;
            float f2 = pointF.x;
            float f3 = f + f2;
            float f4 = c1112500ewn.LJII;
            float f5 = pointF.y;
            float f6 = f4 + f5;
            float f7 = c1112500ewn.LJIIIIZZ;
            float f8 = c1112500ewn.LJIIIZ;
            float f9 = 2;
            float f10 = f7 / f9;
            float f11 = f3 - f10;
            RectF rectF = c1112500ewn.LJ;
            if (f11 <= rectF.left && f3 + f10 >= rectF.right) {
                c1112500ewn.LJIILL += f2 / c1112500ewn.LIZLLL.x;
                z = true;
            } else {
                z = false;
            }
            float f12 = f8 / f9;
            if (f6 - f12 <= rectF.top && f6 + f12 >= rectF.bottom) {
                c1112500ewn.LJIILLIIL += f5 / c1112500ewn.LIZLLL.y;
                z = true;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("on move left is ");
            sb.append(f11);
            sb.append(" right is ");
            sb.append(f10 + f3);
            sb.append(" boxRectF.left ");
            sb.append(this.LIZ.LJ.left);
            sb.append(" boxRectF.right ");
            sb.append(this.LIZ.LJ.right);
            sb.append(" tempCenterX ");
            sb.append(f3);
            sb.append(" center x ");
            sb.append(this.LIZ.LJI);
            sb.append(" is translate ");
            sb.append(z);
            sb.append(" detector.focusDelta.x ");
            sb.append(detector.LJIIL.x);
            C1113830eyw.LIZ("CutClipAreaHelper", StringBuilderCache.release(sb));
            if (z) {
                this.LIZ.LIZ(true);
                this.LIZ.LJIJ = true;
            }
            return true;
        }
    };

    public static float LIZJ(float f) {
        if (Float.isNaN(f)) {
            return 0.0f;
        }
        return MathKt__MathJVMKt.roundToInt(f * 100000) / 100000.0f;
    }

    public final void LIZ(boolean z) {
        this.LJI = this.LJFF.centerX() + (this.LJIILL * this.LIZLLL.x);
        this.LJII = this.LJFF.centerY() + (this.LJIILLIIL * this.LIZLLL.y);
        this.LJIIIIZZ = this.LJFF.width() * this.LJIILJJIL;
        this.LJIIIZ = this.LJFF.height() * this.LJIILJJIL;
        Function4<? super Boolean, ? super Float, ? super Float, ? super Float, Unit> function4 = this.LIZ;
        if (function4 != null) {
            function4.invoke(Boolean.valueOf(z), Float.valueOf(this.LJIIJ * this.LJIILJJIL), Float.valueOf(this.LJIILL), Float.valueOf(this.LJIILLIIL));
        }
    }

    public final void LIZIZ(float f, float f2, float f3) {
        if (this.LJIIZILJ) {
            return;
        }
        this.LJIIZILJ = true;
        float f4 = this.LJIILJJIL;
        float f5 = this.LJIILL;
        float f6 = this.LJIILLIIL;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(new OvershootInterpolator(1.0f));
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS0S0100006_25(this, f4, f, f5, f2, f6, f3, 0));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0ewp
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                C1112500ewn c1112500ewn = this.a;
                c1112500ewn.LJIIZILJ = false;
                Function0<Unit> function0 = c1112500ewn.LIZJ;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        });
        valueAnimatorOfFloat.start();
    }
}
