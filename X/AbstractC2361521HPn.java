package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import com.bytedance.android.livesdk.gamesticker.hok.HokGameRoleView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1HPn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public abstract class AbstractC2361521HPn extends AbstractC2361501HPl {
    public AnimatorSet LIZLLL;

    @Override // X.AbstractC2361501HPl
    public final void LIZ() {
        AnimatorSet animatorSet = this.LIZLLL;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.LIZLLL = null;
    }

    public static boolean LJII(InterfaceC2361541HPp viewGetter) {
        Intrinsics.checkNotNullParameter(viewGetter, "viewGetter");
        if (viewGetter.LIZJ().getVisibility() != 0 && viewGetter.LIZ().getVisibility() != 0) {
            return false;
        }
        return true;
    }

    public static HokGameRoleView LJFF(InterfaceC2361541HPp viewGetter) {
        Intrinsics.checkNotNullParameter(viewGetter, "viewGetter");
        if (viewGetter.LIZJ().getVisibility() == 8) {
            return viewGetter.LIZJ();
        }
        if (viewGetter.LIZ().getVisibility() == 8) {
            return viewGetter.LIZ();
        }
        return viewGetter.LIZJ();
    }

    public static HokGameRoleView LJI(InterfaceC2361541HPp viewGetter) {
        Intrinsics.checkNotNullParameter(viewGetter, "viewGetter");
        if (viewGetter.LIZJ().getVisibility() == 0) {
            return viewGetter.LIZJ();
        }
        if (viewGetter.LIZ().getVisibility() == 0) {
            return viewGetter.LIZ();
        }
        return viewGetter.LIZJ();
    }

    public static boolean LJIIIIZZ(InterfaceC2361541HPp viewGetter) {
        Intrinsics.checkNotNullParameter(viewGetter, "viewGetter");
        if (viewGetter.LIZLLL().getVisibility() != 0 && viewGetter.LIZIZ().getVisibility() != 0 && viewGetter.LJ().getVisibility() != 0) {
            return false;
        }
        return true;
    }

    public final ValueAnimator LJIIIZ(View view) {
        float fLIZJ;
        Intrinsics.checkNotNullParameter(view, "view");
        InterfaceC2361541HPp interfaceC2361541HPp = this.LIZJ;
        if (interfaceC2361541HPp != null) {
            fLIZJ = interfaceC2361541HPp.getHeight();
        } else {
            fLIZJ = C1621630sBy.LIZJ(28.0f);
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationY", fLIZJ, 0.0f);
        Intrinsics.checkNotNull(objectAnimatorOfFloat);
        return objectAnimatorOfFloat;
    }

    public final ValueAnimator LJIIJ(View view) {
        float fLIZJ;
        Intrinsics.checkNotNullParameter(view, "view");
        InterfaceC2361541HPp interfaceC2361541HPp = this.LIZJ;
        if (interfaceC2361541HPp != null) {
            fLIZJ = interfaceC2361541HPp.getHeight();
        } else {
            fLIZJ = C1621630sBy.LIZJ(28.0f);
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationY", 0.0f, -fLIZJ);
        Intrinsics.checkNotNull(objectAnimatorOfFloat);
        return objectAnimatorOfFloat;
    }

    public final void LJIIL(View inView, View outView, Function0<Unit> onStart, Function0<Unit> onEnd) {
        Intrinsics.checkNotNullParameter(inView, "inView");
        Intrinsics.checkNotNullParameter(outView, "outView");
        Intrinsics.checkNotNullParameter(onStart, "onStart");
        Intrinsics.checkNotNullParameter(onEnd, "onEnd");
        LJIIJJI(inView, outView, null, null, onStart, onEnd);
    }

    public final void LJIIJJI(View inView, View outView, View view, View view2, final Function0<Unit> onStart, final Function0<Unit> onEnd) {
        Intrinsics.checkNotNullParameter(inView, "inView");
        Intrinsics.checkNotNullParameter(outView, "outView");
        Intrinsics.checkNotNullParameter(onStart, "onStart");
        Intrinsics.checkNotNullParameter(onEnd, "onEnd");
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(LJIIIZ(inView), LJIIJ(outView));
        if (view != null && view2 != null) {
            listMutableListOf.add(LJIIIZ(view));
            listMutableListOf.add(LJIIJ(view2));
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
            TimonTransmit.android_animation_Animator_addListener(animatorSet3, new AnimatorListenerAdapter() { // from class: X.03ZX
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
