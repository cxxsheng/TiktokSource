package X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.collection.collectfolder.ui.QuickCollectPopupWindowHorizontal;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0lWD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1365100lWD extends AbstractC1365120lWF {
    public final /* synthetic */ QuickCollectPopupWindowHorizontal LIZ;

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        LIZ();
    }

    @Override // X.AbstractC1365120lWF
    public final void LIZ() {
        RelativeLayout.LayoutParams layoutParams;
        View viewLJIIL = this.LIZ.LJIIL();
        ViewGroup.LayoutParams layoutParams2 = null;
        if (viewLJIIL != null) {
            layoutParams2 = viewLJIIL.getLayoutParams();
        }
        if ((layoutParams2 instanceof RelativeLayout.LayoutParams) && (layoutParams = (RelativeLayout.LayoutParams) layoutParams2) != null) {
            layoutParams.removeRule(18);
        }
        InterpolatorC699100RNp interpolatorC699100RNp = new InterpolatorC699100RNp(1.0f, 0.0f, 1.0f, 1.0f);
        Object value = this.LIZ.l.getValue();
        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type android.view.View");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(value, "alpha", 0.0f);
        objectAnimatorOfFloat.setDuration(200L);
        objectAnimatorOfFloat.setInterpolator(interpolatorC699100RNp);
        AnimatorSet animatorSet = new AnimatorSet();
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0lWE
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
                C1365100lWD.LIZIZ(this.a);
            }
        });
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0lHu
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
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
        });
        animatorSet.playTogether(objectAnimatorOfFloat);
        animatorSet.start();
    }

    public static void LIZIZ(C1365100lWD c1365100lWD) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            super.dismiss();
            return;
        }
        if (C1261570ipE.LIZIZ()) {
            C851540XLx.LIZ(c1365100lWD);
        }
        super.dismiss();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1365100lWD(QuickCollectPopupWindowHorizontal quickCollectPopupWindowHorizontal, View view) {
        super(view);
        this.LIZ = quickCollectPopupWindowHorizontal;
        Intrinsics.checkNotNull(view);
    }
}
