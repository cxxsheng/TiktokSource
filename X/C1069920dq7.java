package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.hotspot.discuss.common.HotSpotDiscussScrollLinearLayoutManager;
import com.ss.android.ugc.aweme.hotspot.discuss.view.discuss.HotSpotDiscussOriginDiscussViewHolder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0dq7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1069920dq7 extends DefaultItemAnimator {
    public static final float LJIILIIL;
    public final List<RecyclerView.ViewHolder> LJIIL = new ArrayList();

    static {
        UnitUtils.dp2px(12.0d);
        LJIILIIL = UnitUtils.dp2px(37.0d);
        UnitUtils.dp2px(46.0d);
    }

    @Override // androidx.recyclerview.widget.DefaultItemAnimator, androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final boolean isRunning() {
        if (((ArrayList) this.LJIIL).isEmpty() && !super.isRunning()) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.DefaultItemAnimator, androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void endAnimations() {
        int size = this.LJIIL.size() - 1;
        if (size >= 0) {
            while (true) {
                int i = size - 1;
                RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) ((ArrayList) this.LJIIL).get(size);
                LJFF(viewHolder);
                dispatchAddFinished(viewHolder);
                ((ArrayList) this.LJIIL).remove(size);
                if (i < 0) {
                    break;
                } else {
                    size = i;
                }
            }
        }
        super.endAnimations();
    }

    @Override // androidx.recyclerview.widget.DefaultItemAnimator, androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void runPendingAnimations() {
        int size;
        super.runPendingAnimations();
        if (((ArrayList) this.LJIIL).isEmpty() || ((ArrayList) this.LJIIL).size() - 1 < 0) {
            return;
        }
        while (true) {
            int i = size - 1;
            final RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) ((ArrayList) this.LJIIL).get(size);
            if (viewHolder instanceof HotSpotDiscussOriginDiscussViewHolder) {
                HotSpotDiscussOriginDiscussViewHolder hotSpotDiscussOriginDiscussViewHolder = (HotSpotDiscussOriginDiscussViewHolder) viewHolder;
                final View view = hotSpotDiscussOriginDiscussViewHolder.g;
                Intrinsics.checkNotNullExpressionValue(view, "<get-mContainer>(...)");
                AnimatorSet animatorSet = new AnimatorSet();
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", UnitUtils.dp2px(37.0d), 0.0f);
                objectAnimatorOfFloat.setDuration(670L);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "scaleX", 0.0f, (hotSpotDiscussOriginDiscussViewHolder.d * 0.4f) / hotSpotDiscussOriginDiscussViewHolder.c);
                objectAnimatorOfFloat2.setDuration(670L);
                TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat2, new AnimatorListenerAdapter() { // from class: X.0dq4
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationEnd(animation);
                        if (((HotSpotDiscussOriginDiscussViewHolder) viewHolder).l2()) {
                            viewHolder.itemView.setBackground(view.getContext().getResources().getDrawable(R.drawable.__res_0x7f0824ff));
                        } else {
                            viewHolder.itemView.setBackground(view.getContext().getResources().getDrawable(R.drawable.__res_0x7f0824fd));
                        }
                    }
                });
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, "scaleY", 0.0f, 0.4f);
                objectAnimatorOfFloat3.setDuration(670L);
                ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view, "scaleX", (hotSpotDiscussOriginDiscussViewHolder.d * 0.4f) / hotSpotDiscussOriginDiscussViewHolder.c, 1.0f);
                objectAnimatorOfFloat4.setDuration(230L);
                objectAnimatorOfFloat4.setStartDelay(670L);
                ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view, "scaleY", 0.4f, 1.0f);
                objectAnimatorOfFloat5.setDuration(230L);
                objectAnimatorOfFloat5.setStartDelay(670L);
                ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(hotSpotDiscussOriginDiscussViewHolder.j.getValue(), "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat6.setDuration(110L);
                objectAnimatorOfFloat6.setStartDelay(790L);
                animatorSet.playTogether(objectAnimatorOfFloat3, objectAnimatorOfFloat5, objectAnimatorOfFloat2, objectAnimatorOfFloat4, objectAnimatorOfFloat6, objectAnimatorOfFloat);
                TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0dq9
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        this.a.LJFF(viewHolder);
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        this.a.dispatchAddStarting(viewHolder);
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        animation.getListeners().remove(this);
                        this.a.LJFF(viewHolder);
                        this.a.dispatchAddFinished(viewHolder);
                        C1069920dq7 c1069920dq7 = this.a;
                        if (!c1069920dq7.isRunning()) {
                            c1069920dq7.dispatchAnimationsFinished();
                        }
                    }
                });
                animatorSet.setStartDelay((long) ((hotSpotDiscussOriginDiscussViewHolder.d * HotSpotDiscussScrollLinearLayoutManager.a) - 900));
                animatorSet.start();
                ((ArrayList) this.LJIIL).remove(size);
            }
            if (i >= 0) {
                size = i;
            } else {
                return;
            }
        }
    }

    public final void LJFF(RecyclerView.ViewHolder viewHolder) {
        if (!(viewHolder instanceof HotSpotDiscussOriginDiscussViewHolder)) {
            return;
        }
        View view = ((HotSpotDiscussOriginDiscussViewHolder) viewHolder).g;
        view.getBackground();
        view.setAlpha(1.0f);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
    }

    @Override // androidx.recyclerview.widget.DefaultItemAnimator, androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void endAnimation(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.itemView.animate().cancel();
        if (((ArrayList) this.LJIIL).remove(holder)) {
            dispatchAddFinished(holder);
            LJFF(holder);
        }
        super.endAnimation(holder);
    }

    @Override // androidx.recyclerview.widget.DefaultItemAnimator, androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateAdd(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (!(holder instanceof HotSpotDiscussOriginDiscussViewHolder)) {
            return false;
        }
        ((HotSpotDiscussOriginDiscussViewHolder) holder).c = holder.itemView.getWidth();
        HotSpotDiscussOriginDiscussViewHolder hotSpotDiscussOriginDiscussViewHolder = (HotSpotDiscussOriginDiscussViewHolder) holder;
        hotSpotDiscussOriginDiscussViewHolder.d = holder.itemView.getHeight();
        holder.itemView.setAlpha(1.0f);
        ((View) hotSpotDiscussOriginDiscussViewHolder.j.getValue()).setAlpha(0.0f);
        holder.itemView.setTranslationX(LJIILIIL);
        holder.itemView.setScaleX(0.0f);
        holder.itemView.setScaleY(0.0f);
        holder.itemView.setPivotX(0.0f);
        holder.itemView.setPivotY(r1.getHeight());
        if (hotSpotDiscussOriginDiscussViewHolder.l2()) {
            View view = holder.itemView;
            view.setBackground(view.getContext().getResources().getDrawable(R.drawable.__res_0x7f082500));
        } else {
            View view2 = holder.itemView;
            view2.setBackground(view2.getContext().getResources().getDrawable(R.drawable.__res_0x7f0824fe));
        }
        ((ArrayList) this.LJIIL).add(holder);
        return true;
    }
}
