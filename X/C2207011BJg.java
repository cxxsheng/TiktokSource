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

/* renamed from: X.1BJg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2207011BJg {
    public final ViewGroup LIZ;
    public final ViewGroup LIZIZ;
    public final boolean LIZJ;
    public final float LIZLLL = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 54, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public final long LJ = 200;
    public AbstractC2206581BHp LJFF = C2206591BHq.LIZ;

    public final void LIZ() {
        AbstractC2206581BHp abstractC2206581BHp = this.LJFF;
        if (Intrinsics.areEqual(abstractC2206581BHp, C2206591BHq.LIZ)) {
            if (this.LIZJ) {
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
                    TimonTransmit.android_view_View_post(viewGroup3, new Runnable() { // from class: X.1BO7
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
                            C2207011BJg c2207011BJg = this.a;
                            SpringForce spring4 = springAnimation4.getSpring();
                            spring4.setStiffness(791.0f);
                            spring4.setDampingRatio(0.444f);
                            springAnimation4.setSpring(spring4);
                            springAnimation4.setStartValue(c2207011BJg.LIZLLL);
                            springAnimation4.start();
                        }
                    });
                }
            } else {
                ViewGroup viewGroup4 = this.LIZ;
                if (viewGroup4 != null) {
                    viewGroup4.setVisibility(0);
                }
                ViewGroup viewGroup5 = this.LIZIZ;
                if (viewGroup5 != null) {
                    viewGroup5.setVisibility(8);
                }
            }
        } else {
            if (Intrinsics.areEqual(abstractC2206581BHp, C2206601BHr.LIZ)) {
                return;
            }
            if (Intrinsics.areEqual(abstractC2206581BHp, C2206611BHs.LIZ)) {
                ViewGroup viewGroup6 = this.LIZ;
                TransitionSet transitionSet = new TransitionSet();
                Fade fade = new Fade(1);
                fade.setDuration(this.LJ);
                fade.setInterpolator(new PathInterpolator(0.46f, 0.0f, 0.16f, 1.0f));
                TransitionManager.beginDelayedTransition(viewGroup6, transitionSet.addTransition(fade));
                ViewGroup viewGroup7 = this.LIZ;
                if (viewGroup7 != null) {
                    viewGroup7.setVisibility(0);
                }
                ViewGroup viewGroup8 = this.LIZIZ;
                TransitionSet transitionSet2 = new TransitionSet();
                Fade fade2 = new Fade(2);
                fade2.setDuration(this.LJ);
                fade2.setInterpolator(new PathInterpolator(0.46f, 0.0f, 0.16f, 1.0f));
                TransitionManager.beginDelayedTransition(viewGroup8, transitionSet2.addTransition(fade2));
                ViewGroup viewGroup9 = this.LIZIZ;
                if (viewGroup9 != null) {
                    viewGroup9.setVisibility(8);
                }
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
        this.LJFF = C2206601BHr.LIZ;
    }

    public C2207011BJg(ViewGroup viewGroup, ViewGroup viewGroup2, boolean z) {
        this.LIZ = viewGroup;
        this.LIZIZ = viewGroup2;
        this.LIZJ = z;
    }
}
