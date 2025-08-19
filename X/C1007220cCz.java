package X;

import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.container.common.fragment.NearbyContainerFragment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS297S0300000_23;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0cCz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1007220cCz {
    public static final /* synthetic */ int LIZ = 0;

    public static Animator LIZJ(boolean z) {
        float f;
        float f2 = 1.0f;
        if (z) {
            f = 1.0f;
            f2 = 0.0f;
        } else {
            f = 0.0f;
        }
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility == null) {
            return null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(bottomTabAbility, 111));
        long duration = 0;
        valueAnimatorOfFloat.setDuration(0L);
        if (z) {
            duration = 200 - valueAnimatorOfFloat.getDuration();
        }
        valueAnimatorOfFloat.setStartDelay(duration);
        return valueAnimatorOfFloat;
    }

    public static Animator LJ(boolean z) {
        float f;
        float f2 = 1.0f;
        if (z) {
            f = 1.0f;
            f2 = 0.0f;
        } else {
            f = 0.0f;
        }
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility == null) {
            return null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(topTabAbility, 112));
        long duration = 0;
        valueAnimatorOfFloat.setDuration(0L);
        if (z) {
            duration = 200 - valueAnimatorOfFloat.getDuration();
        }
        valueAnimatorOfFloat.setStartDelay(duration);
        return valueAnimatorOfFloat;
    }

    public static void LIZ(List list, Animator animator) {
        if (animator != null) {
            ((ArrayList) list).add(animator);
        }
    }

    public static void LIZIZ(Animator animator, boolean z) {
        PathInterpolator pathInterpolator;
        Intrinsics.checkNotNullParameter(animator, "animator");
        animator.setDuration(200L);
        if (z) {
            pathInterpolator = new PathInterpolator(0.0f, 0.0f, 0.35f, 1.0f);
        } else {
            pathInterpolator = new PathInterpolator(0.0f, 0.0f, 1.0f, 0.4f);
        }
        animator.setInterpolator(pathInterpolator);
    }

    public static Animator LIZLLL(FrameLayout frameLayout, boolean z) {
        float f;
        float f2 = 1.0f;
        if (z) {
            f = 1.0f;
            f2 = 0.0f;
        } else {
            f = 0.0f;
        }
        if (frameLayout == null) {
            return null;
        }
        frameLayout.setAlpha(f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(frameLayout, "alpha", f, f2);
        objectAnimatorOfFloat.setDuration(200L);
        return objectAnimatorOfFloat;
    }

    @JvmStatic
    public static final void LJFF(Function0 function0, NearbyContainerFragment containerFragment, View fragmentRootView) {
        Intrinsics.checkNotNullParameter(containerFragment, "containerFragment");
        Intrinsics.checkNotNullParameter(fragmentRootView, "fragmentRootView");
        final ALambdaS297S0300000_23 aLambdaS297S0300000_23 = new ALambdaS297S0300000_23(function0, (Function0<Unit>) containerFragment, (NearbyContainerFragment) fragmentRootView, (View) 11);
        containerFragment.getClass();
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(fragmentRootView, R.id.i2__res_0x7f0a3e1a);
        ArrayList arrayList = new ArrayList();
        LIZ(arrayList, LIZJ(true));
        LIZ(arrayList, LJ(true));
        Animator animatorLIZLLL = LIZLLL(frameLayout, true);
        if (animatorLIZLLL != null) {
            TimonTransmit.android_animation_Animator_addListener(animatorLIZLLL, new Animator.AnimatorListener() { // from class: X.07uu
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                    Function0 function02 = aLambdaS297S0300000_23;
                    if (function02 != null) {
                        function02.invoke();
                    }
                }
            });
        } else {
            animatorLIZLLL = null;
        }
        LIZ(arrayList, animatorLIZLLL);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        animatorSet.start();
    }
}
