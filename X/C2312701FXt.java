package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.FloatEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1FXt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2312701FXt implements InterfaceC2312681FXr {
    public final ViewGroup LIZ;
    public final InterfaceC2236741CZp LIZIZ;
    public final InterfaceC557400Lmp LIZJ;
    public ViewGroup LIZLLL;
    public TextView LJ;
    public View LJFF;
    public final C2312711FXu LJI;
    public final boolean LJII;
    public boolean LJIIIIZZ;
    public ValueAnimator LJIIIZ;
    public ViewPropertyAnimator LJIIJ;
    public ViewPropertyAnimator LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public float LJIILJJIL;
    public final float LJIILL;
    public float LJIILLIIL;
    public final C2312751FXy LJIIZILJ;
    public final C2312741FXx LJIJ;
    public final C2312721FXv LJIJI;
    public final C2312761FXz LJIJJ;
    public final C2312731FXw LJIJJLI;
    public final C2312691FXs LJIL;
    public final C1DZ6 LJJ;

    @Override // X.InterfaceC2312681FXr
    public final boolean getVisible() {
        return this.LJIIIIZZ;
    }

    public final TextView LIZ() {
        TextView textView = this.LJ;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bubbleView");
        return null;
    }

    public final ViewGroup LIZIZ() {
        ViewGroup viewGroup = this.LIZLLL;
        if (viewGroup != null) {
            return viewGroup;
        }
        Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_CONTENT);
        return null;
    }

    public final View LIZLLL() {
        View view = this.LJFF;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("handleView");
        return null;
    }

    public final void LJ() {
        ValueAnimator valueAnimator = this.LJIIIZ;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            valueAnimator.removeAllUpdateListeners();
            this.LJIIIZ = null;
        }
        if (this.LJI.LIZ) {
            LIZ().setTranslationX(0.0f);
            LJIIIIZZ(LIZJ(this.LJI.LIZLLL), LIZLLL());
        }
        this.LJIIL = false;
    }

    public final void LJFF() {
        C0U20.LIZIZ(LIZIZ(), false);
        if (!this.LJI.LIZ) {
            C0U20.LIZJ(LIZ(), false);
            LJIIIIZZ(LIZJ(this.LJI.LIZJ), LIZLLL());
        }
        this.LJIIJ = null;
    }

    public final void LJI() {
        ViewGroup viewGroupLIZIZ = LIZIZ();
        viewGroupLIZIZ.setTranslationX(0.0f);
        viewGroupLIZIZ.setAlpha(1.0f);
        if (this.LJI.LIZ) {
            ViewPropertyAnimator viewPropertyAnimator = this.LJIIJJI;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
            }
            this.LJIIJJI = null;
            TextView textViewLIZ = LIZ();
            textViewLIZ.setTranslationX(0.0f);
            textViewLIZ.setAlpha(1.0f);
        }
    }

    public final float LIZJ(float f) {
        Context context = this.LIZ.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return UIUtils.dip2Px(context, f);
    }

    public final void LJII(boolean z) {
        float f;
        long j;
        TextView textViewLIZ = LIZ();
        Intrinsics.checkNotNullParameter(textViewLIZ, "<this>");
        if (textViewLIZ.getVisibility() == 0) {
            return;
        }
        this.LJIILIIL = true;
        TextView textViewLIZ2 = LIZ();
        textViewLIZ2.setAlpha(0.0f);
        C0U20.LIZJ(textViewLIZ2, true);
        textViewLIZ2.setTranslationX(LIZJ(this.LJIILL));
        ViewPropertyAnimator viewPropertyAnimatorAnimate = LIZ().animate();
        viewPropertyAnimatorAnimate.translationX(0.0f);
        viewPropertyAnimatorAnimate.alpha(1.0f);
        viewPropertyAnimatorAnimate.setDuration(this.LJI.LJFF);
        viewPropertyAnimatorAnimate.setStartDelay(this.LJI.LJIIIIZZ);
        viewPropertyAnimatorAnimate.setListener(this.LJIJJLI);
        this.LJIIJJI = viewPropertyAnimatorAnimate;
        float fLIZJ = LIZJ(this.LJI.LIZJ);
        C2312711FXu c2312711FXu = this.LJI;
        if (z) {
            f = c2312711FXu.LJ;
        } else {
            f = c2312711FXu.LIZLLL;
        }
        float fLIZJ2 = LIZJ(f);
        if (z) {
            j = this.LJI.LJI;
        } else {
            j = this.LJI.LJFF;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fLIZJ, fLIZJ2);
        valueAnimatorOfFloat.setDuration(j);
        valueAnimatorOfFloat.setEvaluator(this.LJJ);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, this.LJIJI);
        valueAnimatorOfFloat.start();
        this.LJIIIZ = valueAnimatorOfFloat;
    }

    @Override // X.InterfaceC2312681FXr
    public final void setVisible(boolean z) {
        long j;
        this.LJIIIIZZ = z;
        if (z) {
            ViewGroup viewGroupLIZIZ = LIZIZ();
            viewGroupLIZIZ.setAlpha(0.0f);
            C0U20.LIZIZ(viewGroupLIZIZ, true);
            viewGroupLIZIZ.setTranslationX(LIZJ(this.LJIILLIIL));
            ViewPropertyAnimator viewPropertyAnimatorAnimate = LIZIZ().animate();
            viewPropertyAnimatorAnimate.translationX(0.0f);
            viewPropertyAnimatorAnimate.alpha(1.0f);
            viewPropertyAnimatorAnimate.setDuration(this.LJI.LJI);
            viewPropertyAnimatorAnimate.setListener(this.LJIIZILJ);
            this.LJIIJ = viewPropertyAnimatorAnimate;
            C2312711FXu c2312711FXu = this.LJI;
            if (c2312711FXu.LIZ) {
                if (LIZ().getWidth() == 0 || LIZLLL().getWidth() == 0) {
                    float f = c2312711FXu.LIZLLL - c2312711FXu.LIZIZ;
                    LJIIIIZZ(LIZJ(f), LIZ());
                    LJII(false);
                    return;
                }
                return;
            }
            return;
        }
        C2312711FXu c2312711FXu2 = this.LJI;
        if (c2312711FXu2.LIZ) {
            j = c2312711FXu2.LJIIIIZZ;
        } else {
            j = 0;
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate2 = LIZIZ().animate();
        viewPropertyAnimatorAnimate2.translationX(LIZJ(this.LJIILLIIL));
        viewPropertyAnimatorAnimate2.alpha(0.0f);
        viewPropertyAnimatorAnimate2.setDuration(this.LJI.LJII);
        viewPropertyAnimatorAnimate2.setStartDelay(j);
        viewPropertyAnimatorAnimate2.setListener(this.LJIJ);
        this.LJIIJ = viewPropertyAnimatorAnimate2;
        if (!this.LJI.LIZ) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate3 = LIZ().animate();
        viewPropertyAnimatorAnimate3.translationX(LIZJ(this.LJIILL));
        viewPropertyAnimatorAnimate3.alpha(0.0f);
        viewPropertyAnimatorAnimate3.setDuration(this.LJI.LJFF);
    }

    public static void LJIIIIZZ(float f, View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = (int) f;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.1FXv] */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.1FXz] */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.1FXw] */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.1FXs] */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.1DZ6] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.1FXy] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.1FXx] */
    public C2312701FXt(C832480WeR root, InterfaceC2236741CZp listScroller, InterfaceC557400Lmp sectionIndexer, Function1 function1) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(listScroller, "listScroller");
        Intrinsics.checkNotNullParameter(sectionIndexer, "sectionIndexer");
        this.LIZ = root;
        this.LIZIZ = listScroller;
        this.LIZJ = sectionIndexer;
        C2312711FXu c2312711FXu = new C2312711FXu();
        this.LJI = c2312711FXu;
        Context context = root.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        boolean zIsRTL = UIUtils.isRTL(context);
        this.LJII = zIsRTL;
        if (function1 != null) {
            function1.invoke(c2312711FXu);
        }
        this.LJIILL = zIsRTL ? -20.0f : 20.0f;
        this.LJIILLIIL = zIsRTL ? -56.0f : 56.0f;
        this.LJIIZILJ = new AnimatorListenerAdapter() { // from class: X.1FXy
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LJI();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LJI();
            }
        };
        this.LJIJ = new AnimatorListenerAdapter() { // from class: X.1FXx
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LJFF();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LJFF();
            }
        };
        this.LJIJI = new AnimatorListenerAdapter() { // from class: X.1FXv
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                C2312701FXt c2312701FXt = this.a;
                c2312701FXt.LJIILIIL = false;
                ValueAnimator valueAnimator = c2312701FXt.LJIIIZ;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    valueAnimator.removeAllUpdateListeners();
                    c2312701FXt.LJIIIZ = null;
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                C2312701FXt c2312701FXt = this.a;
                c2312701FXt.LJIILIIL = false;
                ValueAnimator valueAnimator = c2312701FXt.LJIIIZ;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    valueAnimator.removeAllUpdateListeners();
                    c2312701FXt.LJIIIZ = null;
                }
            }
        };
        this.LJIJJ = new AnimatorListenerAdapter() { // from class: X.1FXz
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LJ();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LJ();
            }
        };
        this.LJIJJLI = new AnimatorListenerAdapter() { // from class: X.1FXw
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LJIIJJI = null;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LJIIJJI = null;
            }
        };
        this.LJIL = new AnimatorListenerAdapter() { // from class: X.1FXs
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                C2312701FXt c2312701FXt = this.a;
                C0U20.LIZJ(c2312701FXt.LIZ(), false);
                c2312701FXt.LJIIJJI = null;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                C2312701FXt c2312701FXt = this.a;
                C0U20.LIZJ(c2312701FXt.LIZ(), false);
                c2312701FXt.LJIIJJI = null;
            }
        };
        this.LJJ = new FloatEvaluator() { // from class: X.1DZ6
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.animation.TypeEvaluator
            public final Float evaluate(float f, Number startValue, Number endValue) {
                Intrinsics.checkNotNullParameter(startValue, "startValue");
                Intrinsics.checkNotNullParameter(endValue, "endValue");
                Float fEvaluate = super.evaluate(f, startValue, endValue);
                View viewLIZLLL = this.LIZ.LIZLLL();
                Intrinsics.checkNotNull(fEvaluate);
                C2312701FXt.LJIIIIZZ(fEvaluate.floatValue(), viewLIZLLL);
                return fEvaluate;
            }
        };
    }
}
