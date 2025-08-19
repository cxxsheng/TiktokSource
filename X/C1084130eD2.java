package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eD2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1084130eD2 extends DefaultItemAnimator {
    public long LJIILJJIL;
    public final List<C1084160eD5> LJIIL = new ArrayList();
    public final List<RecyclerView.ViewHolder> LJIILIIL = new ArrayList();
    public int LJIILL = 24;

    @Override // androidx.recyclerview.widget.DefaultItemAnimator, androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final boolean isRunning() {
        if ((!this.LJIILIIL.isEmpty()) || (!this.LJIIL.isEmpty())) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.DefaultItemAnimator, androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void runPendingAnimations() {
        super.runPendingAnimations();
        if (!this.LJIILIIL.isEmpty()) {
            final ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.LJIILIIL);
            ((ArrayList) this.LJIILIIL).clear();
            new Runnable() { // from class: X.0eD1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    for (final RecyclerView.ViewHolder viewHolder : arrayList) {
                        final C1084130eD2 c1084130eD2 = this;
                        c1084130eD2.getClass();
                        final View itemView = viewHolder.itemView;
                        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                        final ViewPropertyAnimator viewPropertyAnimatorAnimate = itemView.animate();
                        Intrinsics.checkNotNullExpressionValue(viewPropertyAnimatorAnimate, "animate(...)");
                        viewPropertyAnimatorAnimate.alpha(1.0f).setDuration(c1084130eD2.LJIILJJIL).setInterpolator(new InterpolatorC699100RNp(0.15d, 0.12d, 0.0d, 1.0d)).setListener(new AnimatorListenerAdapter() { // from class: X.0eD3
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animator) {
                                Intrinsics.checkNotNullParameter(animator, "animator");
                                c1084130eD2.dispatchRemoveStarting(viewHolder);
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animator) {
                                Intrinsics.checkNotNullParameter(animator, "animator");
                                viewPropertyAnimatorAnimate.setListener(null);
                                itemView.setAlpha(1.0f);
                                c1084130eD2.dispatchRemoveFinished(viewHolder);
                                C1084130eD2 c1084130eD22 = c1084130eD2;
                                if (!c1084130eD22.isRunning()) {
                                    c1084130eD22.dispatchAnimationsFinished();
                                }
                            }
                        });
                    }
                }
            }.run();
        }
        if (!this.LJIIL.isEmpty()) {
            new ArrayList().addAll(this.LJIIL);
            ((ArrayList) this.LJIIL).clear();
            new Runnable() { // from class: X.0eD4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Iterator it = ((ArrayList) this.a.LJIIL).iterator();
                    if (!it.hasNext()) {
                        return;
                    }
                    Object next = it.next();
                    this.a.getClass();
                    next.getClass();
                    throw null;
                }
            }.run();
        }
    }

    @Override // androidx.recyclerview.widget.DefaultItemAnimator, androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateAdd(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.itemView.setAlpha(0.0f);
        ((ArrayList) this.LJIILIIL).add(holder);
        return true;
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator, androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final boolean animateAppearance(RecyclerView.ViewHolder viewHolder, RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo, RecyclerView.ItemAnimator.ItemHolderInfo postLayoutInfo) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(postLayoutInfo, "postLayoutInfo");
        if (!(viewHolder instanceof C560240LrP) && !(viewHolder instanceof C1428505bk)) {
            return false;
        }
        int i = this.LJIILL;
        int i2 = postLayoutInfo.LIZIZ;
        animateMove(viewHolder, i, i2, postLayoutInfo.LIZ, i2);
        animateAdd(viewHolder);
        return true;
    }
}
