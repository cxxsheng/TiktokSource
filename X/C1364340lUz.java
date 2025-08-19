package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.core.setting.SettingKey;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0lUz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1364340lUz extends AbstractC1364360lV1 {
    public static TimeInterpolator LJIIJ;
    public final ArrayList<C1364370lV2> LIZLLL = new ArrayList<>();
    public final ArrayList<C1364350lV0> LJ = new ArrayList<>();
    public final ArrayList<RecyclerView.ViewHolder> LJFF = new ArrayList<>();
    public final ArrayList<RecyclerView.ViewHolder> LJI = new ArrayList<>();
    public final boolean LJII = new SettingKey<Boolean>() { // from class: X.081f
        {
            Boolean bool = Boolean.TRUE;
        }
    }.getValue().booleanValue();
    public final int LJIIIIZZ = C1364390lV4.LIZ.getValue().LIZ;
    public final boolean LJIIIZ = new SettingKey<Boolean>() { // from class: X.0809
        {
            Boolean bool = Boolean.TRUE;
        }
    }.getValue().booleanValue();

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final boolean isRunning() {
        if (this.LIZLLL.isEmpty() && this.LJ.isEmpty() && this.LJI.isEmpty() && this.LJFF.isEmpty()) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void endAnimations() {
        int size = this.LJ.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            C1364350lV0 c1364350lV0 = this.LJ.get(size);
            View view = c1364350lV0.LIZ.itemView;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            dispatchMoveFinished(c1364350lV0.LIZ);
            this.LJ.remove(size);
        }
        int size2 = this.LIZLLL.size();
        while (true) {
            size2--;
            if (size2 < 0) {
                break;
            }
            RecyclerView.ViewHolder viewHolder = this.LIZLLL.get(size2).LIZ;
            viewHolder.itemView.setTranslationY(0.0f);
            dispatchAddFinished(viewHolder);
            this.LIZLLL.remove(size2);
        }
        if (!isRunning()) {
            return;
        }
        ArrayList<RecyclerView.ViewHolder> arrayList = this.LJI;
        int size3 = arrayList.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            } else {
                arrayList.get(size3).itemView.animate().cancel();
            }
        }
        ArrayList<RecyclerView.ViewHolder> arrayList2 = this.LJFF;
        int size4 = arrayList2.size();
        while (true) {
            size4--;
            if (size4 >= 0) {
                arrayList2.get(size4).itemView.animate().cancel();
            } else {
                dispatchAnimationsFinished();
                return;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void runPendingAnimations() {
        boolean z = !this.LJ.isEmpty();
        boolean z2 = !this.LIZLLL.isEmpty();
        if (!z && !z2) {
            return;
        }
        int i = 0;
        if (z) {
            Iterator<C1364350lV0> it = this.LJ.iterator();
            while (it.hasNext()) {
                C1364350lV0 next = it.next();
                final RecyclerView.ViewHolder viewHolder = next.LIZ;
                int i2 = next.LIZIZ;
                int i3 = next.LIZJ;
                final View view = viewHolder.itemView;
                final int i4 = i3 - i2;
                long jMin = Math.min((long) (Math.abs(i4) * this.LIZ), this.LIZJ);
                this.LJI.add(viewHolder);
                final ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                if (i4 != 0) {
                    viewPropertyAnimatorAnimate.translationY(0.0f);
                }
                if (this.LJIIIIZZ == 2) {
                    viewPropertyAnimatorAnimate.withLayer();
                }
                viewPropertyAnimatorAnimate.setDuration(Math.max(0L, jMin)).setListener(new AnimatorListenerAdapter() { // from class: X.0lUy
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                        if (this.e.LJIIIIZZ == 2) {
                            view.setLayerType(0, null);
                        }
                        if (i4 != 0) {
                            view.setTranslationY(0.0f);
                        }
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        if (this.e.LJIIIIZZ == 2) {
                            view.setLayerType(2, null);
                        }
                        this.e.dispatchMoveStarting(viewHolder);
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        if (this.e.LJIIIIZZ == 2) {
                            view.setLayerType(0, null);
                        }
                        viewPropertyAnimatorAnimate.setListener(null);
                        this.e.dispatchMoveFinished(viewHolder);
                        this.e.LJI.remove(viewHolder);
                        C1364340lUz c1364340lUz = this.e;
                        if (!c1364340lUz.isRunning()) {
                            c1364340lUz.dispatchAnimationsFinished();
                        }
                    }
                }).start();
            }
            ArrayList<C1364350lV0> arrayList = this.LJ;
            i = 0 + arrayList.get(arrayList.size() - 1).LIZLLL;
            this.LJ.clear();
        }
        if (z2) {
            Iterator<C1364370lV2> it2 = this.LIZLLL.iterator();
            while (it2.hasNext()) {
                i += it2.next().LIZIZ + this.LIZIZ;
            }
            Iterator<C1364370lV2> it3 = this.LIZLLL.iterator();
            while (it3.hasNext()) {
                final RecyclerView.ViewHolder viewHolder2 = it3.next().LIZ;
                final View view2 = viewHolder2.itemView;
                if (i != 0) {
                    view2.setTranslationY(i);
                    view2.animate().translationY(0.0f);
                    view2.animate().alpha(1.0f);
                }
                final ViewPropertyAnimator viewPropertyAnimatorAnimate2 = view2.animate();
                this.LJFF.add(viewHolder2);
                long jMin2 = Math.min((long) (Math.abs(i) * this.LIZ), this.LIZJ);
                if (this.LJIIIIZZ == 1) {
                    viewPropertyAnimatorAnimate2.withLayer();
                }
                final int i5 = i;
                viewPropertyAnimatorAnimate2.setDuration(Math.max(0L, jMin2)).setListener(new AnimatorListenerAdapter() { // from class: X.0lUx
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                        if (this.e.LJIIIIZZ == 2) {
                            view2.setLayerType(0, null);
                        }
                        if (i5 != 0) {
                            view2.setTranslationY(0.0f);
                        }
                        view2.setAlpha(1.0f);
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        if (this.e.LJIIIIZZ == 2) {
                            view2.setLayerType(2, null);
                        }
                        this.e.dispatchAddStarting(viewHolder2);
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        if (this.e.LJIIIIZZ == 2) {
                            view2.setLayerType(0, null);
                        }
                        viewPropertyAnimatorAnimate2.setListener(null);
                        this.e.dispatchAddFinished(viewHolder2);
                        this.e.LJFF.remove(viewHolder2);
                        C1364340lUz c1364340lUz = this.e;
                        if (!c1364340lUz.isRunning()) {
                            c1364340lUz.dispatchAnimationsFinished();
                        }
                    }
                }).start();
            }
            this.LIZLLL.clear();
        }
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateRemove(RecyclerView.ViewHolder viewHolder) {
        dispatchRemoveFinished(viewHolder);
        return true;
    }

    public final void LIZ(RecyclerView.ViewHolder viewHolder) {
        if (LJIIJ == null) {
            LJIIJ = new ValueAnimator().getInterpolator();
        }
        viewHolder.itemView.animate().setInterpolator(LJIIJ);
        endAnimation(viewHolder);
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateAdd(RecyclerView.ViewHolder viewHolder) {
        View view = viewHolder.itemView;
        int height = view.getHeight();
        view.setAlpha(0.0f);
        LIZ(viewHolder);
        this.LIZLLL.add(new C1364370lV2(viewHolder, height));
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void endAnimation(RecyclerView.ViewHolder viewHolder) {
        View view = viewHolder.itemView;
        view.animate().cancel();
        for (int size = this.LJ.size() - 1; size >= 0; size--) {
            if (this.LJ.get(size).LIZ == viewHolder) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                dispatchMoveFinished(viewHolder);
                this.LJ.remove(size);
            }
        }
        int size2 = this.LIZLLL.size();
        int i = 0;
        while (true) {
            if (i >= size2) {
                break;
            }
            if (viewHolder == this.LIZLLL.get(i).LIZ) {
                this.LIZLLL.remove(i);
                view.setAlpha(1.0f);
                dispatchAddFinished(viewHolder);
                break;
            }
            i++;
        }
        if (!isRunning()) {
            dispatchAnimationsFinished();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final boolean canReuseUpdatedViewHolder(RecyclerView.ViewHolder viewHolder, List<Object> list) {
        if (list.isEmpty() && !super.canReuseUpdatedViewHolder(viewHolder, list)) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateMove(RecyclerView.ViewHolder viewHolder, int i, int i2, int i3, int i4) {
        int translationY;
        View view = viewHolder.itemView;
        if (this.LJII && ((int) view.getTranslationY()) > 0) {
            translationY = (int) viewHolder.itemView.getTranslationY();
        } else {
            translationY = 0;
        }
        int translationY2 = i2 + ((int) viewHolder.itemView.getTranslationY());
        LIZ(viewHolder);
        if (i4 - translationY2 == 0) {
            dispatchMoveFinished(viewHolder);
            return false;
        }
        view.setTranslationY(-r0);
        this.LJ.add(new C1364350lV0(viewHolder, translationY2, i4, translationY));
        return true;
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateChange(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2, int i, int i2, int i3, int i4) {
        if (this.LJIIIZ) {
            if (viewHolder != viewHolder2) {
                dispatchChangeFinished(viewHolder, true);
            }
            return animateMove(viewHolder2, i, i2, i3, i4);
        }
        dispatchChangeFinished(viewHolder, true);
        if (viewHolder != viewHolder2) {
            dispatchChangeFinished(viewHolder2, false);
        }
        return true;
    }
}
