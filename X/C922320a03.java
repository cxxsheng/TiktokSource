package X;

import android.animation.Animator;
import android.view.View;
import com.ss.android.ugc.aweme.feed.experiments.LiveFeedHWLayerOpt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a03, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C922320a03 implements Animator.AnimatorListener {
    public DelegateAnimatorListener _d_p;
    public final /* synthetic */ View a;

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    public C922320a03(View view) {
        this.a = view;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        if (LiveFeedHWLayerOpt.LIZIZ()) {
            this.a.setLayerType(0, null);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        if (LiveFeedHWLayerOpt.LIZIZ()) {
            this.a.setLayerType(0, null);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        if (LiveFeedHWLayerOpt.LIZIZ()) {
            this.a.setLayerType(2, null);
        }
    }
}
