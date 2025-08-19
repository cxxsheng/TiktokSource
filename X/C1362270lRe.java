package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lRe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1362270lRe extends DefaultItemAnimator {
    public final RecyclerView LJIIL;
    public final ArrayList<RecyclerView.ViewHolder> LJIILIIL;

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final long getAddDuration() {
        return 300L;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final long getMoveDuration() {
        return 300L;
    }

    @Override // androidx.recyclerview.widget.DefaultItemAnimator, androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final boolean isRunning() {
        if ((!this.LJIILIIL.isEmpty()) || super.isRunning()) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.DefaultItemAnimator, androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void runPendingAnimations() {
        int size;
        super.runPendingAnimations();
        if ((!this.LJIILIIL.isEmpty()) && this.LJIILIIL.size() - 1 >= 0) {
            while (true) {
                int i = size - 1;
                RecyclerView.ViewHolder viewHolder = this.LJIILIIL.get(size);
                Intrinsics.checkNotNullExpressionValue(viewHolder, "get(...)");
                final RecyclerView.ViewHolder viewHolder2 = viewHolder;
                viewHolder2.itemView.animate().translationY(0.0f).alpha(1.0f).setDuration(300L).setListener(new AnimatorListenerAdapter() { // from class: X.0lRd
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                        this.a.dispatchAddStarting(viewHolder2);
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                        viewHolder2.itemView.setTranslationY(0.0f);
                        viewHolder2.itemView.setAlpha(1.0f);
                        viewHolder2.itemView.setTranslationZ(1.0f);
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                        viewHolder2.itemView.setTranslationZ(1.0f);
                        this.a.dispatchAddFinished(viewHolder2);
                    }
                }).start();
                this.LJIILIIL.remove(size);
                if (i < 0) {
                    break;
                } else {
                    size = i;
                }
            }
        }
        isRunning(new InterfaceC1362310lRi() { // from class: X.0lRf
            @Override // X.InterfaceC1362310lRi
            public final void LIZ() {
                this.LIZ.LJIIL.setItemAnimator(null);
            }
        });
    }

    public C1362270lRe(ECHybridRecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.LJIIL = recyclerView;
        this.LJIILIIL = new ArrayList<>();
        recyclerView.setItemAnimator(this);
    }

    @Override // androidx.recyclerview.widget.DefaultItemAnimator, androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateAdd(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.itemView.setAlpha(0.0f);
        holder.itemView.setTranslationY(-r1.getHeight());
        holder.itemView.setTranslationZ(0.0f);
        this.LJIILIIL.add(holder);
        return true;
    }

    @Override // androidx.recyclerview.widget.DefaultItemAnimator, androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void endAnimation(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (this.LJIILIIL.remove(holder)) {
            dispatchAddFinished(holder);
            holder.itemView.setTranslationY(0.0f);
            holder.itemView.setAlpha(1.0f);
            holder.itemView.setTranslationZ(1.0f);
        }
        super.endAnimation(holder);
    }
}
