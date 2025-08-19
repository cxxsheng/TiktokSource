package X;

import android.animation.Animator;
import android.widget.RelativeLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AnimationImageView;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;

/* renamed from: X.19aA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21605119aA implements Animator.AnimatorListener {
    public DelegateAnimatorListener _d_p;
    public final /* synthetic */ boolean a;
    public final /* synthetic */ C21604219a1 b;

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        AnimationImageView animationImageView = this.b.D;
        if (animationImageView != null) {
            animationImageView.removeAnimatorListener(this);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        C21604219a1 c21604219a1 = this.b;
        boolean z = this.a;
        FeedItemFragmentVM feedItemFragmentVM = c21604219a1.U;
        if (feedItemFragmentVM != null) {
            feedItemFragmentVM.I4.postValue(Boolean.valueOf(z));
        }
        c21604219a1.L = false;
        RelativeLayout relativeLayout = c21604219a1.C;
        if (relativeLayout != null) {
            if (c21604219a1.g1) {
                relativeLayout.setVisibility(4);
            }
            c21604219a1.C.setImportantForAccessibility(2);
        }
        AnimationImageView animationImageView = c21604219a1.D;
        if (animationImageView != null) {
            animationImageView.removeAnimatorListener(this);
        }
        c21604219a1.b.LJIIJ(R.id.jbj).LJJIJLIJ(4);
    }

    public C21605119aA(C21604219a1 c21604219a1, boolean z) {
        this.b = c21604219a1;
        this.a = z;
    }
}
