package X;

import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewParent;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.shopping.deepfeed.ui.DeepFeedProductRecyclerview;
import com.bytedance.android.ui.ec.widget.loading.ECDuxLoadingAnimationView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0lUu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1364290lUu extends DefaultItemAnimator {
    public final View LJIIL;
    public final RecyclerView LJIILIIL;

    @Override // androidx.recyclerview.widget.DefaultItemAnimator, androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void runPendingAnimations() {
        super.runPendingAnimations();
        isRunning(new InterfaceC1362310lRi() { // from class: X.0lUw
            @Override // X.InterfaceC1362310lRi
            public final void LIZ() {
                RecyclerView recyclerView = this.LIZ.LJIILIIL;
                if (recyclerView != null) {
                    recyclerView.setItemAnimator(new DefaultItemAnimator());
                }
            }
        });
    }

    @Override // androidx.recyclerview.widget.DefaultItemAnimator, androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateRemove(final RecyclerView.ViewHolder viewHolder) {
        View view;
        ViewParent parent;
        if (viewHolder != null) {
            view = viewHolder.itemView;
        } else {
            view = null;
        }
        if (view != null) {
            View view2 = viewHolder.itemView;
            View view3 = this.LJIIL;
            if (view3 != null) {
                parent = view3.getParent();
            } else {
                parent = null;
            }
            if (Intrinsics.areEqual(view2, parent)) {
                viewHolder.itemView.setVisibility(0);
                viewHolder.itemView.setAlpha(1.0f);
                viewHolder.itemView.requestLayout();
                viewHolder.itemView.invalidate();
                dispatchRemoveStarting(viewHolder);
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                valueAnimatorOfFloat.setDuration(getRemoveDuration());
                viewHolder.itemView.setLayerType(2, null);
                valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(viewHolder, 59));
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0lUv
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        viewHolder.itemView.setLayerType(0, null);
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        viewHolder.itemView.setLayerType(0, null);
                        this.dispatchRemoveFinished(viewHolder);
                    }
                });
                valueAnimatorOfFloat.start();
                return true;
            }
        }
        super.animateRemove(viewHolder);
        return true;
    }

    public C1364290lUu(ECDuxLoadingAnimationView eCDuxLoadingAnimationView, DeepFeedProductRecyclerview deepFeedProductRecyclerview) {
        this.LJIIL = eCDuxLoadingAnimationView;
        this.LJIILIIL = deepFeedProductRecyclerview;
    }
}
