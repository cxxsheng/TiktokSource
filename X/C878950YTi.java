package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0YTi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C878950YTi extends AbstractC867200XtL {
    @Override // X.AbstractC867200XtL
    public int LJFF() {
        return R.layout.__res_0x7f0d30bf;
    }

    @Override // X.AbstractC867200XtL
    public final void LJIIIIZZ() {
        final DmtTextView dmtTextView = this.LJFF;
        if (dmtTextView != null) {
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ObjectAnimator.ofFloat(dmtTextView, "alpha", 0.0f, 1.0f), ObjectAnimator.ofFloat(dmtTextView, "translationY", 20.0f, 0.0f));
            animatorSet.setDuration(240L);
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0YTh
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    ViewGroup viewGroup = this.a.LIZ;
                    if (viewGroup != null) {
                        viewGroup.setVisibility(0);
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    DmtTextView dmtTextView2 = dmtTextView;
                    C867210XtM.LIZ(dmtTextView2, (int) UIUtils.dip2Px(dmtTextView2.getContext(), 6.0f));
                }
            });
            animatorSet.start();
        }
        View view = this.LJI;
        if (view != null) {
            ObjectAnimator duration = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f).setDuration(120L);
            Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
            TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.0YTk
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    View view2 = this.a.LJI;
                    if (view2 != null) {
                        view2.setVisibility(8);
                    }
                }
            });
            duration.start();
        }
    }
}
