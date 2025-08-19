package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import com.bytedance.android.livesdk.gamesticker.t01.T01GameLiveView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1GyQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public abstract class AbstractC2353911GyQ extends C1HP8 {
    public AnimatorSet LIZLLL;

    @Override // X.C1HP8
    public final void LIZ() {
        AnimatorSet animatorSet = this.LIZLLL;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.LIZLLL = null;
    }

    public static boolean LJFF(View... views) {
        Intrinsics.checkNotNullParameter(views, "views");
        if (views.length == 0) {
            return false;
        }
        for (View view : views) {
            if (view.getVisibility() == 0) {
                return true;
            }
        }
        return false;
    }

    public final ValueAnimator LJI(View view) {
        float fLIZJ;
        Intrinsics.checkNotNullParameter(view, "view");
        C1HPF c1hpf = this.LIZJ;
        if (c1hpf != null) {
            fLIZJ = c1hpf.getHeight();
        } else {
            fLIZJ = C1621630sBy.LIZJ(28.0f);
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationY", fLIZJ, 0.0f);
        Intrinsics.checkNotNull(objectAnimatorOfFloat);
        return objectAnimatorOfFloat;
    }

    public final ValueAnimator LJII(View view) {
        float fLIZJ;
        Intrinsics.checkNotNullParameter(view, "view");
        C1HPF c1hpf = this.LIZJ;
        if (c1hpf != null) {
            fLIZJ = c1hpf.getHeight();
        } else {
            fLIZJ = C1621630sBy.LIZJ(28.0f);
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationY", 0.0f, -fLIZJ);
        Intrinsics.checkNotNull(objectAnimatorOfFloat);
        return objectAnimatorOfFloat;
    }

    public static Object LJ(int i, Object obj, Object[] views) {
        Intrinsics.checkNotNullParameter(views, "views");
        if (views.length == 0) {
            return obj;
        }
        for (Object obj2 : views) {
            if ((obj2 instanceof View) && ((View) obj2).getVisibility() == i) {
                return obj2;
            }
        }
        return obj;
    }

    public final void LJIIIZ(View inView, View outView, Function0<Unit> onStart, Function0<Unit> onEnd) {
        Intrinsics.checkNotNullParameter(inView, "inView");
        Intrinsics.checkNotNullParameter(outView, "outView");
        Intrinsics.checkNotNullParameter(onStart, "onStart");
        Intrinsics.checkNotNullParameter(onEnd, "onEnd");
        LJIIIIZZ(inView, outView, null, null, onStart, onEnd);
    }

    public final void LJIIIIZZ(View inView, View outView, T01GameLiveView t01GameLiveView, T01GameLiveView t01GameLiveView2, final Function0 onStart, final Function0 onEnd) {
        Intrinsics.checkNotNullParameter(inView, "inView");
        Intrinsics.checkNotNullParameter(outView, "outView");
        Intrinsics.checkNotNullParameter(onStart, "onStart");
        Intrinsics.checkNotNullParameter(onEnd, "onEnd");
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(LJI(inView), LJII(outView));
        if (t01GameLiveView != null && t01GameLiveView2 != null) {
            listMutableListOf.add(LJI(t01GameLiveView));
            listMutableListOf.add(LJII(t01GameLiveView2));
        }
        AnimatorSet animatorSet = new AnimatorSet();
        this.LIZLLL = animatorSet;
        animatorSet.playTogether(CollectionsKt___CollectionsKt.toList(listMutableListOf));
        AnimatorSet animatorSet2 = this.LIZLLL;
        if (animatorSet2 != null) {
            animatorSet2.setDuration(500L);
        }
        AnimatorSet animatorSet3 = this.LIZLLL;
        if (animatorSet3 != null) {
            TimonTransmit.android_animation_Animator_addListener(animatorSet3, new AnimatorListenerAdapter() { // from class: X.03ZY
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    onEnd.invoke();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    onStart.invoke();
                }
            });
        }
        AnimatorSet animatorSet4 = this.LIZLLL;
        if (animatorSet4 != null) {
            animatorSet4.start();
        }
    }
}
