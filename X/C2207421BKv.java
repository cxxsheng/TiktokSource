package X;

import android.transition.Fade;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.1BKv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2207421BKv {
    public final ViewGroup LIZ;
    public final ViewGroup LIZIZ;
    public final float LIZJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 54, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public final long LIZLLL = 200;
    public boolean LJ = true;
    public AbstractC2207431BKw LJFF = C2207441BKx.LIZ;

    public final void LIZLLL() {
        AbstractC2207431BKw abstractC2207431BKw = this.LJFF;
        if (Intrinsics.areEqual(abstractC2207431BKw, C2207441BKx.LIZ)) {
            LJ();
            LIZIZ();
            C1304380jwH.LIZ();
        } else if (Intrinsics.areEqual(abstractC2207431BKw, C2207451BKy.LIZ)) {
            LIZIZ();
            C1304380jwH.LIZ();
        } else if (Intrinsics.areEqual(abstractC2207431BKw, C2207461BKz.LIZ)) {
            return;
        } else {
            throw new NoWhenBranchMatchedException();
        }
        this.LJFF = C2207461BKz.LIZ;
    }

    public final void LJ() {
        this.LJ = false;
        ViewGroup viewGroup = this.LIZ;
        if (viewGroup != null) {
            viewGroup.setScaleX(1.0f);
            viewGroup.setScaleY(1.0f);
            viewGroup.setAlpha(1.0f);
            viewGroup.setTranslationY(-MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
    }

    public final void LIZ() {
        ViewGroup viewGroup = this.LIZ;
        TransitionSet transitionSet = new TransitionSet();
        Fade fade = new Fade(1);
        fade.setDuration(this.LIZLLL);
        fade.setInterpolator(new PathInterpolator(0.46f, 0.0f, 0.16f, 1.0f));
        TransitionManager.beginDelayedTransition(viewGroup, transitionSet.addTransition(fade));
        ViewGroup viewGroup2 = this.LIZ;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(0);
        }
        ViewGroup viewGroup3 = this.LIZIZ;
        TransitionSet transitionSet2 = new TransitionSet();
        Fade fade2 = new Fade(2);
        fade2.setDuration(this.LIZLLL);
        fade2.setInterpolator(new PathInterpolator(0.46f, 0.0f, 0.16f, 1.0f));
        TransitionManager.beginDelayedTransition(viewGroup3, transitionSet2.addTransition(fade2));
        ViewGroup viewGroup4 = this.LIZIZ;
        if (viewGroup4 != null) {
            viewGroup4.setVisibility(8);
        }
    }

    public final void LIZIZ() {
        ViewGroup viewGroup = this.LIZ;
        TransitionSet transitionSet = new TransitionSet();
        Fade fade = new Fade(2);
        fade.setDuration(this.LIZLLL);
        fade.setInterpolator(new PathInterpolator(0.46f, 0.0f, 0.16f, 1.0f));
        TransitionManager.beginDelayedTransition(viewGroup, transitionSet.addTransition(fade));
        ViewGroup viewGroup2 = this.LIZ;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(8);
        }
        ViewGroup viewGroup3 = this.LIZIZ;
        TransitionSet transitionSet2 = new TransitionSet();
        Fade fade2 = new Fade(1);
        fade2.setDuration(this.LIZLLL);
        fade2.setInterpolator(new PathInterpolator(0.46f, 0.0f, 0.16f, 1.0f));
        TransitionManager.beginDelayedTransition(viewGroup3, transitionSet2.addTransition(fade2));
        ViewGroup viewGroup4 = this.LIZIZ;
        if (viewGroup4 != null) {
            viewGroup4.setVisibility(0);
        }
    }

    public final void LIZJ() {
        AbstractC2207431BKw abstractC2207431BKw = this.LJFF;
        if (Intrinsics.areEqual(abstractC2207431BKw, C2207441BKx.LIZ)) {
            if (this.LJ) {
                this.LJ = false;
                ViewGroup viewGroup = this.LIZ;
                if (viewGroup != null) {
                    viewGroup.setVisibility(0);
                }
                ViewGroup viewGroup2 = this.LIZIZ;
                if (viewGroup2 != null) {
                    viewGroup2.setVisibility(8);
                }
                ViewGroup viewGroup3 = this.LIZ;
                if (viewGroup3 != null) {
                    TimonTransmit.android_view_View_post(viewGroup3, new Runnable() { // from class: X.1BO8
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            SpringAnimation springAnimation = new SpringAnimation(this.a.LIZ, DynamicAnimation.SCALE_X, 1.0f);
                            SpringForce spring = springAnimation.getSpring();
                            spring.setStiffness(300.0f);
                            spring.setDampingRatio(0.721f);
                            springAnimation.setSpring(spring);
                            springAnimation.setStartValue(0.5f);
                            springAnimation.start();
                            SpringAnimation springAnimation2 = new SpringAnimation(this.a.LIZ, DynamicAnimation.SCALE_Y, 1.0f);
                            SpringForce spring2 = springAnimation2.getSpring();
                            spring2.setStiffness(300.0f);
                            spring2.setDampingRatio(0.721f);
                            springAnimation2.setSpring(spring2);
                            springAnimation2.setStartValue(0.5f);
                            springAnimation2.start();
                            SpringAnimation springAnimation3 = new SpringAnimation(this.a.LIZ, DynamicAnimation.ALPHA, 1.0f);
                            SpringForce spring3 = springAnimation3.getSpring();
                            spring3.setStiffness(300.0f);
                            spring3.setDampingRatio(0.721f);
                            springAnimation3.setSpring(spring3);
                            springAnimation3.setStartValue(0.0f);
                            springAnimation3.start();
                            SpringAnimation springAnimation4 = new SpringAnimation(this.a.LIZ, DynamicAnimation.TRANSLATION_Y, -MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                            C2207421BKv c2207421BKv = this.a;
                            SpringForce spring4 = springAnimation4.getSpring();
                            spring4.setStiffness(791.0f);
                            spring4.setDampingRatio(0.444f);
                            springAnimation4.setSpring(spring4);
                            springAnimation4.setStartValue(c2207421BKv.LIZJ);
                            springAnimation4.start();
                        }
                    });
                }
            } else {
                LJ();
                LIZ();
            }
            C1304380jwH.LIZIZ();
        } else {
            if (Intrinsics.areEqual(abstractC2207431BKw, C2207451BKy.LIZ)) {
                return;
            }
            if (Intrinsics.areEqual(abstractC2207431BKw, C2207461BKz.LIZ)) {
                LIZ();
                C1304380jwH.LIZIZ();
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
        this.LJFF = C2207451BKy.LIZ;
    }

    public C2207421BKv(ViewGroup viewGroup, ViewGroup viewGroup2) {
        this.LIZ = viewGroup;
        this.LIZIZ = viewGroup2;
    }
}
