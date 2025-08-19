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
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.aweme.pixelplastic.ItemCrop;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.0ez9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1113960ez9 {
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
    public final C1113950ez8 LJIJJ = new AbstractC1113980ezB() { // from class: X.0ez8
        @Override // X.C1II5
        public final void LIZIZ() {
            ToolsLogUtil.d(C1098190eZi.LIZIZ, "CutClipAreaHelper", "onScaleBegin");
        }

        @Override // X.C1II5
        public final void LIZJ() {
            ToolsLogUtil.d(C1098190eZi.LIZIZ, "CutClipAreaHelper", "onScaleEnd");
        }

        @Override // X.C1II5
        public final void LJFF() {
            ToolsLogUtil.d(C1098190eZi.LIZIZ, "CutClipAreaHelper", "onMoveBegin");
        }

        @Override // X.C1II5
        public final void onMoveEnd() {
            ToolsLogUtil.d(C1098190eZi.LIZIZ, "CutClipAreaHelper", "onMoveEnd");
        }

        @Override // X.C1II5
        public final void onDown(MotionEvent event) {
            Intrinsics.checkNotNullParameter(event, "event");
            ToolsLogUtil.d(C1098190eZi.LIZIZ, "CutClipAreaHelper", "onDown");
            Function0<Unit> function0 = this.LIZ.LIZIZ;
            if (function0 != null) {
                function0.invoke();
            }
        }

        @Override // X.C1II5
        public final boolean LJIIJ(C2385041IHz c2385041IHz) {
            C1113960ez9 c1113960ez9 = this.LIZ;
            if (c1113960ez9.LJIIJ * c1113960ez9.LJIILJJIL * c2385041IHz.LIZIZ() > 50.0f) {
                return true;
            }
            this.LIZ.LJIILJJIL *= c2385041IHz.LIZIZ();
            this.LIZ.LIZIZ(true);
            this.LIZ.LJIJ = true;
            return true;
        }

        @Override // X.C1II5
        public final void onUp(MotionEvent event) {
            Intrinsics.checkNotNullParameter(event, "event");
            ToolsLogUtil.d(C1098190eZi.LIZIZ, "CutClipAreaHelper", "onUp");
            C1113960ez9 c1113960ez9 = this.LIZ;
            if (Intrinsics.areEqual(c1113960ez9.LJIJI, "align_canvas")) {
                c1113960ez9.LIZJ(c1113960ez9.LJIIJJI, c1113960ez9.LJIIL, c1113960ez9.LJIILIIL);
                return;
            }
            float f = c1113960ez9.LJI;
            float f2 = 2;
            float f3 = c1113960ez9.LJIIIIZZ / f2;
            float f4 = f - f3;
            RectF rectF = c1113960ez9.LJ;
            if (f4 <= rectF.left && f + f3 >= rectF.right) {
                float f5 = c1113960ez9.LJII;
                float f6 = c1113960ez9.LJIIIZ / f2;
                if (f5 - f6 <= rectF.top && f5 + f6 >= rectF.bottom) {
                    Function0<Unit> function0 = c1113960ez9.LIZJ;
                    if (function0 == null) {
                        return;
                    }
                    function0.invoke();
                    return;
                }
            }
            c1113960ez9.LIZJ(1.0f, 0.0f, 0.0f);
        }

        @Override // X.C1II5
        public final boolean LJI(C1II0 detector) {
            boolean z;
            Intrinsics.checkNotNullParameter(detector, "detector");
            C1113960ez9 c1113960ez9 = this.LIZ;
            float f = c1113960ez9.LJI;
            PointF pointF = detector.LJIIL;
            float f2 = pointF.x;
            float f3 = f + f2;
            float f4 = c1113960ez9.LJII;
            float f5 = pointF.y;
            float f6 = f4 + f5;
            float f7 = c1113960ez9.LJIIIIZZ;
            float f8 = c1113960ez9.LJIIIZ;
            float f9 = 2;
            float f10 = f7 / f9;
            float f11 = f3 - f10;
            RectF rectF = c1113960ez9.LJ;
            if (f11 <= rectF.left && f3 + f10 >= rectF.right) {
                c1113960ez9.LJIILL += f2 / c1113960ez9.LIZLLL.x;
                z = true;
            } else {
                z = false;
            }
            float f12 = f8 / f9;
            if (f6 - f12 <= rectF.top && f6 + f12 >= rectF.bottom) {
                c1113960ez9.LJIILLIIL += f5 / c1113960ez9.LIZLLL.y;
                z = true;
            }
            C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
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
            ToolsLogUtil.d(c1098190eZi, "CutClipAreaHelper", StringBuilderCache.release(sb));
            if (z) {
                this.LIZ.LIZIZ(true);
                this.LIZ.LJIJ = true;
            }
            return true;
        }
    };

    public final ItemCrop LIZ() {
        float f = this.LJIIIIZZ;
        if (f != 0.0f && this.LJIIIZ != 0.0f) {
            float f2 = 2;
            float fLIZLLL = LIZLLL((this.LJ.left - (this.LJI - (f / f2))) / f);
            float f3 = this.LJ.top;
            float f4 = this.LJII;
            float f5 = this.LJIIIZ;
            float fLIZLLL2 = LIZLLL((f3 - (f4 - (f5 / f2))) / f5);
            float f6 = 1;
            float f7 = this.LJ.right;
            float f8 = this.LJI;
            float f9 = this.LJIIIIZZ;
            float fLIZLLL3 = LIZLLL(((f7 - (f8 + (f9 / f2))) / f9) + f6);
            float f10 = this.LJ.bottom;
            float f11 = this.LJII;
            float f12 = this.LJIIIZ;
            float fLIZLLL4 = LIZLLL(f6 + ((f10 - (f11 + (f12 / f2))) / f12));
            C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("left is ");
            sb.append(this.LJI - (this.LJIIIIZZ / f2));
            sb.append(" right is ");
            sb.append(this.LJI + (this.LJIIIIZZ / f2));
            sb.append(" boxRectF.left ");
            sb.append(this.LJ.left);
            sb.append(" boxRectF.right ");
            sb.append(this.LJ.right);
            sb.append("center x is ");
            sb.append(this.LJI);
            sb.append(" center y is ");
            sb.append(this.LJII);
            sb.append(" width is ");
            sb.append(this.LJIIIIZZ);
            sb.append(" height is ");
            sb.append(this.LJIIIZ);
            ToolsLogUtil.d(c1098190eZi, "CutClipAreaHelper", StringBuilderCache.release(sb));
            return new ItemCrop(fLIZLLL, fLIZLLL2, fLIZLLL3, fLIZLLL4);
        }
        return new ItemCrop(0.0f, 0.0f, 1.0f, 1.0f);
    }

    public static float LIZLLL(float f) {
        if (Float.isNaN(f)) {
            return 0.0f;
        }
        return MathKt__MathJVMKt.roundToInt(f * 100000) / 100000.0f;
    }

    public final void LIZIZ(boolean z) {
        this.LJI = this.LJFF.centerX() + (this.LJIILL * this.LIZLLL.x);
        this.LJII = this.LJFF.centerY() + (this.LJIILLIIL * this.LIZLLL.y);
        this.LJIIIIZZ = this.LJFF.width() * this.LJIILJJIL;
        this.LJIIIZ = this.LJFF.height() * this.LJIILJJIL;
        Function4<? super Boolean, ? super Float, ? super Float, ? super Float, Unit> function4 = this.LIZ;
        if (function4 != null) {
            function4.invoke(Boolean.valueOf(z), Float.valueOf(this.LJIIJ * this.LJIILJJIL), Float.valueOf(this.LJIILL), Float.valueOf(this.LJIILLIIL));
        }
    }

    public final void LIZJ(float f, float f2, float f3) {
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
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS0S0100006_25(this, f4, f, f5, f2, f6, f3, 1));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0ezA
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                C1113960ez9 c1113960ez9 = this.a;
                c1113960ez9.LJIIZILJ = false;
                Function0<Unit> function0 = c1113960ez9.LIZJ;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        });
        valueAnimatorOfFloat.start();
    }
}
