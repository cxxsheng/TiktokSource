package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lUL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1363940lUL extends DefaultItemAnimator {
    public final List<RecyclerView.ViewHolder> LJIIL = new ArrayList();
    public final List<RecyclerView.ViewHolder> LJIILIIL = new ArrayList();

    public C1363940lUL() {
        setAddDuration(200L);
        setRemoveDuration(200L);
        setMoveDuration(300L);
    }

    @Override // androidx.recyclerview.widget.DefaultItemAnimator, androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final boolean isRunning() {
        if ((!this.LJIIL.isEmpty()) || (!this.LJIILIIL.isEmpty()) || super.isRunning()) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.DefaultItemAnimator, androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void endAnimations() {
        for (int size = ((ArrayList) this.LJIIL).size() - 1; -1 < size; size--) {
            RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) ((ArrayList) this.LJIIL).get(size);
            View itemView = viewHolder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            LJFF(itemView);
            dispatchAddFinished(viewHolder);
            ((ArrayList) this.LJIIL).remove(size);
        }
        for (int size2 = ((ArrayList) this.LJIILIIL).size() - 1; -1 < size2; size2--) {
            RecyclerView.ViewHolder viewHolder2 = (RecyclerView.ViewHolder) ((ArrayList) this.LJIIL).get(size2);
            View itemView2 = viewHolder2.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
            LJFF(itemView2);
            dispatchAddFinished(viewHolder2);
            ((ArrayList) this.LJIIL).remove(size2);
        }
        super.endAnimations();
    }

    @Override // androidx.recyclerview.widget.DefaultItemAnimator, androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void runPendingAnimations() {
        super.runPendingAnimations();
        for (int size = ((ArrayList) this.LJIIL).size() - 1; -1 < size; size--) {
            final RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) ((ArrayList) this.LJIIL).get(size);
            viewHolder.itemView.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setStartDelay(150L).setDuration(getAddDuration()).setListener(new AnimatorListenerAdapter() { // from class: X.0lUM
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.dispatchAddStarting(viewHolder);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    C1363940lUL c1363940lUL = this.a;
                    View itemView = viewHolder.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                    c1363940lUL.LJFF(itemView);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    animation.getListeners().remove(this);
                    C1363940lUL c1363940lUL = this.a;
                    View itemView = viewHolder.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                    c1363940lUL.LJFF(itemView);
                    this.a.dispatchAddFinished(viewHolder);
                    C1363940lUL c1363940lUL2 = this.a;
                    if (!c1363940lUL2.isRunning()) {
                        c1363940lUL2.dispatchAnimationsFinished();
                    }
                }
            }).setInterpolator(new InterpolatorC836940Wld(0.32f, 0.94f, 0.6f, 1.0f));
            ((ArrayList) this.LJIIL).remove(size);
        }
        for (int size2 = ((ArrayList) this.LJIILIIL).size() - 1; -1 < size2; size2--) {
            final RecyclerView.ViewHolder viewHolder2 = (RecyclerView.ViewHolder) ((ArrayList) this.LJIILIIL).get(size2);
            viewHolder2.itemView.animate().alpha(0.0f).scaleX(0.85f).scaleY(0.85f).setDuration(getRemoveDuration()).setStartDelay(0L).setListener(new AnimatorListenerAdapter() { // from class: X.0lUN
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.dispatchRemoveStarting(viewHolder2);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    C1363940lUL c1363940lUL = this.a;
                    View itemView = viewHolder2.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                    c1363940lUL.LJFF(itemView);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    animation.getListeners().remove(this);
                    C1363940lUL c1363940lUL = this.a;
                    View itemView = viewHolder2.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                    c1363940lUL.LJFF(itemView);
                    this.a.dispatchRemoveFinished(viewHolder2);
                    C1363940lUL c1363940lUL2 = this.a;
                    if (!c1363940lUL2.isRunning()) {
                        c1363940lUL2.dispatchAnimationsFinished();
                    }
                }
            }).setInterpolator(new InterpolatorC836940Wld(0.4f, 0.0f, 0.68f, 0.06f));
            ((ArrayList) this.LJIILIIL).remove(size2);
        }
    }

    public final void LJFF(View view) {
        view.setAlpha(1.0f);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
    }

    @Override // androidx.recyclerview.widget.DefaultItemAnimator, androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateRemove(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.itemView.setAlpha(1.0f);
        ((ArrayList) this.LJIILIIL).add(holder);
        return true;
    }

    @Override // androidx.recyclerview.widget.DefaultItemAnimator, androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateAdd(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.itemView.setAlpha(0.0f);
        holder.itemView.setScaleX(0.85f);
        holder.itemView.setScaleY(0.85f);
        ((ArrayList) this.LJIIL).add(holder);
        return true;
    }

    @Override // androidx.recyclerview.widget.DefaultItemAnimator, androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void endAnimation(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.itemView.animate().cancel();
        if (((ArrayList) this.LJIIL).remove(holder)) {
            dispatchAddFinished(holder);
            View itemView = holder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            LJFF(itemView);
        }
        if (((ArrayList) this.LJIILIIL).remove(holder)) {
            dispatchRemoveFinished(holder);
            View itemView2 = holder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
            LJFF(itemView2);
        }
        super.endAnimation(holder);
    }
}
