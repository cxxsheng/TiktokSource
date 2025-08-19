package X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.AnimMoveType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.15dI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20605315dI {
    public final Map<View, AnimatorSet> LIZ = new LinkedHashMap();

    public final void LIZ() {
        Iterator it = ((LinkedHashMap) this.LIZ).entrySet().iterator();
        while (it.hasNext()) {
            ((AnimatorSet) ((Map.Entry) it.next()).getValue()).cancel();
        }
        ((LinkedHashMap) this.LIZ).clear();
    }

    public final void LIZIZ(View view) {
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2 = (AnimatorSet) ((LinkedHashMap) this.LIZ).get(view);
        if (animatorSet2 != null && animatorSet2.isRunning() && (animatorSet = (AnimatorSet) ((LinkedHashMap) this.LIZ).get(view)) != null) {
            animatorSet.cancel();
        }
    }

    public final void LJ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        LIZIZ(view);
        view.setAlpha(1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        this.LIZ.put(view, animatorSet);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "scaleX", 1.0f, 1.1f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "scaleY", 1.0f, 1.1f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat2, "ofFloat(...)");
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.setDuration(100L);
        animatorSet.setInterpolator(new PathInterpolator(0.42f, 0.0f, 0.58f, 1.0f));
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new C040M() { // from class: X.0ZSj
            public DelegateAnimatorListener _d_p;

            @Override // X.C040M, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }
        });
        animatorSet.start();
    }

    public final void LIZJ(View view, AnimMoveType animMoveType) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(animMoveType, "animMoveType");
        LIZIZ(view);
        AnimatorSet animatorSet = new AnimatorSet();
        this.LIZ.put(view, animatorSet);
        int i = C20605415dJ.LIZ[animMoveType.ordinal()];
        if (i != 1) {
            if (i == 2) {
                view.setAlpha(1.0f);
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", C1641050shI.LIZ(5.0f), 0.0f);
                Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
                animatorSet.playSequentially(objectAnimatorOfFloat);
            }
        } else {
            view.setAlpha(1.0f);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "translationX", C1641050shI.LIZ(-5.0f), 0.0f);
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat2, "ofFloat(...)");
            animatorSet.playSequentially(objectAnimatorOfFloat2);
        }
        animatorSet.setDuration(150L);
        animatorSet.setInterpolator(new PathInterpolator(0.42f, 0.0f, 0.58f, 1.0f));
        animatorSet.start();
    }

    public final void LIZLLL(View view, AnimMoveType animMoveType) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(animMoveType, "animMoveType");
        LIZIZ(view);
        AnimatorSet animatorSet = new AnimatorSet();
        this.LIZ.put(view, animatorSet);
        int i = C20605415dJ.LIZ[animMoveType.ordinal()];
        if (i != 1) {
            if (i == 2) {
                view.setAlpha(0.4f);
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", 0.0f, C1641050shI.LIZ(10.0f));
                Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "translationX", C1641050shI.LIZ(10.0f), C1641050shI.LIZ(5.0f));
                Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat2, "ofFloat(...)");
                animatorSet.playSequentially(objectAnimatorOfFloat, objectAnimatorOfFloat2);
            }
        } else {
            view.setAlpha(0.4f);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, "translationX", 0.0f, C1641050shI.LIZ(-10.0f));
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat3, "ofFloat(...)");
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view, "translationX", C1641050shI.LIZ(-10.0f), C1641050shI.LIZ(-5.0f));
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat4, "ofFloat(...)");
            animatorSet.playSequentially(objectAnimatorOfFloat3, objectAnimatorOfFloat4);
        }
        animatorSet.setDuration(150L);
        animatorSet.setInterpolator(new PathInterpolator(0.42f, 0.0f, 0.58f, 1.0f));
        animatorSet.start();
    }
}
