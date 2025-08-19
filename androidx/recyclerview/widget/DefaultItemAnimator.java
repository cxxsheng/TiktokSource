package androidx.recyclerview.widget;

import X.C1364090lUa;
import X.C1364100lUb;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes24.dex */
public class DefaultItemAnimator extends SimpleItemAnimator {
    public static TimeInterpolator LJIIJJI;
    public final ArrayList<RecyclerView.ViewHolder> LIZ = new ArrayList<>();
    public final ArrayList<RecyclerView.ViewHolder> LIZIZ = new ArrayList<>();
    public final ArrayList<C1364100lUb> LIZJ = new ArrayList<>();
    public final ArrayList<C1364090lUa> LIZLLL = new ArrayList<>();
    public final ArrayList<ArrayList<RecyclerView.ViewHolder>> LJ = new ArrayList<>();
    public final ArrayList<ArrayList<C1364100lUb>> LJFF = new ArrayList<>();
    public final ArrayList<ArrayList<C1364090lUa>> LJI = new ArrayList<>();
    public final ArrayList<RecyclerView.ViewHolder> LJII = new ArrayList<>();
    public final ArrayList<RecyclerView.ViewHolder> LJIIIIZZ = new ArrayList<>();
    public final ArrayList<RecyclerView.ViewHolder> LJIIIZ = new ArrayList<>();
    public final ArrayList<RecyclerView.ViewHolder> LJIIJ = new ArrayList<>();

    public final void LIZIZ() {
        if (!isRunning()) {
            dispatchAnimationsFinished();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public boolean isRunning() {
        if (this.LIZIZ.isEmpty() && this.LIZLLL.isEmpty() && this.LIZJ.isEmpty() && this.LIZ.isEmpty() && this.LJIIIIZZ.isEmpty() && this.LJIIIZ.isEmpty() && this.LJII.isEmpty() && this.LJIIJ.isEmpty() && this.LJFF.isEmpty() && this.LJ.isEmpty() && this.LJI.isEmpty()) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public void endAnimations() {
        int size = this.LIZJ.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            C1364100lUb c1364100lUb = this.LIZJ.get(size);
            View view = c1364100lUb.LIZ.itemView;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            dispatchMoveFinished(c1364100lUb.LIZ);
            this.LIZJ.remove(size);
        }
        int size2 = this.LIZ.size();
        while (true) {
            size2--;
            if (size2 < 0) {
                break;
            }
            dispatchRemoveFinished(this.LIZ.get(size2));
            this.LIZ.remove(size2);
        }
        int size3 = this.LIZIZ.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            RecyclerView.ViewHolder viewHolder = this.LIZIZ.get(size3);
            viewHolder.itemView.setAlpha(1.0f);
            dispatchAddFinished(viewHolder);
            this.LIZIZ.remove(size3);
        }
        int size4 = this.LIZLLL.size();
        while (true) {
            size4--;
            if (size4 < 0) {
                break;
            }
            C1364090lUa c1364090lUa = this.LIZLLL.get(size4);
            RecyclerView.ViewHolder viewHolder2 = c1364090lUa.LIZ;
            if (viewHolder2 != null) {
                LIZLLL(c1364090lUa, viewHolder2);
            }
            RecyclerView.ViewHolder viewHolder3 = c1364090lUa.LIZIZ;
            if (viewHolder3 != null) {
                LIZLLL(c1364090lUa, viewHolder3);
            }
        }
        this.LIZLLL.clear();
        if (!isRunning()) {
            return;
        }
        int size5 = this.LJFF.size();
        while (true) {
            size5--;
            if (size5 < 0) {
                break;
            }
            ArrayList<C1364100lUb> arrayList = this.LJFF.get(size5);
            int size6 = arrayList.size();
            while (true) {
                size6--;
                if (size6 >= 0) {
                    C1364100lUb c1364100lUb2 = arrayList.get(size6);
                    View view2 = c1364100lUb2.LIZ.itemView;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    dispatchMoveFinished(c1364100lUb2.LIZ);
                    arrayList.remove(size6);
                    if (arrayList.isEmpty()) {
                        this.LJFF.remove(arrayList);
                    }
                }
            }
        }
        int size7 = this.LJ.size();
        while (true) {
            size7--;
            if (size7 < 0) {
                break;
            }
            ArrayList<RecyclerView.ViewHolder> arrayList2 = this.LJ.get(size7);
            int size8 = arrayList2.size();
            while (true) {
                size8--;
                if (size8 >= 0) {
                    RecyclerView.ViewHolder viewHolder4 = arrayList2.get(size8);
                    viewHolder4.itemView.setAlpha(1.0f);
                    dispatchAddFinished(viewHolder4);
                    arrayList2.remove(size8);
                    if (arrayList2.isEmpty()) {
                        this.LJ.remove(arrayList2);
                    }
                }
            }
        }
        int size9 = this.LJI.size();
        while (true) {
            size9--;
            if (size9 >= 0) {
                ArrayList<C1364090lUa> arrayList3 = this.LJI.get(size9);
                int size10 = arrayList3.size();
                while (true) {
                    size10--;
                    if (size10 >= 0) {
                        C1364090lUa c1364090lUa2 = arrayList3.get(size10);
                        RecyclerView.ViewHolder viewHolder5 = c1364090lUa2.LIZ;
                        if (viewHolder5 != null) {
                            LIZLLL(c1364090lUa2, viewHolder5);
                        }
                        RecyclerView.ViewHolder viewHolder6 = c1364090lUa2.LIZIZ;
                        if (viewHolder6 != null) {
                            LIZLLL(c1364090lUa2, viewHolder6);
                        }
                        if (arrayList3.isEmpty()) {
                            this.LJI.remove(arrayList3);
                        }
                    }
                }
            } else {
                LIZ(this.LJIIIZ);
                LIZ(this.LJIIIIZZ);
                LIZ(this.LJII);
                LIZ(this.LJIIJ);
                dispatchAnimationsFinished();
                return;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public void runPendingAnimations() {
        long removeDuration;
        long moveDuration;
        boolean z = !this.LIZ.isEmpty();
        boolean z2 = !this.LIZJ.isEmpty();
        boolean z3 = !this.LIZLLL.isEmpty();
        boolean z4 = !this.LIZIZ.isEmpty();
        if (!z && !z2 && !z4 && !z3) {
            return;
        }
        Iterator<RecyclerView.ViewHolder> it = this.LIZ.iterator();
        while (it.hasNext()) {
            final RecyclerView.ViewHolder next = it.next();
            final View view = next.itemView;
            final ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
            this.LJIIIZ.add(next);
            viewPropertyAnimatorAnimate.setDuration(getRemoveDuration()).alpha(0.0f).setListener(new AnimatorListenerAdapter() { // from class: X.0lUS
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    this.dispatchRemoveStarting(next);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    viewPropertyAnimatorAnimate.setListener(null);
                    view.setAlpha(1.0f);
                    this.dispatchRemoveFinished(next);
                    this.LJIIIZ.remove(next);
                    this.LIZIZ();
                }
            }).start();
        }
        this.LIZ.clear();
        if (z2) {
            final ArrayList<C1364100lUb> arrayList = new ArrayList<>();
            arrayList.addAll(this.LIZJ);
            this.LJFF.add(arrayList);
            this.LIZJ.clear();
            Runnable runnable = new Runnable() { // from class: X.0lUW
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        C1364100lUb c1364100lUb = (C1364100lUb) it2.next();
                        final DefaultItemAnimator defaultItemAnimator = this.b;
                        final RecyclerView.ViewHolder viewHolder = c1364100lUb.LIZ;
                        int i = c1364100lUb.LIZIZ;
                        int i2 = c1364100lUb.LIZJ;
                        int i3 = c1364100lUb.LIZLLL;
                        int i4 = c1364100lUb.LJ;
                        defaultItemAnimator.getClass();
                        final View view2 = viewHolder.itemView;
                        final int i5 = i3 - i;
                        final int i6 = i4 - i2;
                        if (i5 != 0) {
                            view2.animate().translationX(0.0f);
                        }
                        if (i6 != 0) {
                            view2.animate().translationY(0.0f);
                        }
                        final ViewPropertyAnimator viewPropertyAnimatorAnimate2 = view2.animate();
                        defaultItemAnimator.LJIIIIZZ.add(viewHolder);
                        viewPropertyAnimatorAnimate2.setDuration(defaultItemAnimator.getMoveDuration()).setListener(new AnimatorListenerAdapter() { // from class: X.0lUZ
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animator) {
                                defaultItemAnimator.dispatchMoveStarting(viewHolder);
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animator) {
                                if (i5 != 0) {
                                    view2.setTranslationX(0.0f);
                                }
                                if (i6 != 0) {
                                    view2.setTranslationY(0.0f);
                                }
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animator) {
                                viewPropertyAnimatorAnimate2.setListener(null);
                                defaultItemAnimator.dispatchMoveFinished(viewHolder);
                                defaultItemAnimator.LJIIIIZZ.remove(viewHolder);
                                defaultItemAnimator.LIZIZ();
                            }
                        }).start();
                    }
                    arrayList.clear();
                    this.b.LJFF.remove(arrayList);
                }
            };
            if (z) {
                ViewCompat.postOnAnimationDelayed(arrayList.get(0).LIZ.itemView, runnable, getRemoveDuration());
            } else {
                runnable.run();
            }
        }
        if (z3) {
            final ArrayList<C1364090lUa> arrayList2 = new ArrayList<>();
            arrayList2.addAll(this.LIZLLL);
            this.LJI.add(arrayList2);
            this.LIZLLL.clear();
            Runnable runnable2 = new Runnable() { // from class: X.0lUV
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    final View view2;
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        final C1364090lUa c1364090lUa = (C1364090lUa) it2.next();
                        final DefaultItemAnimator defaultItemAnimator = this.b;
                        defaultItemAnimator.getClass();
                        RecyclerView.ViewHolder viewHolder = c1364090lUa.LIZ;
                        final View view3 = null;
                        if (viewHolder == null) {
                            view2 = null;
                        } else {
                            view2 = viewHolder.itemView;
                        }
                        RecyclerView.ViewHolder viewHolder2 = c1364090lUa.LIZIZ;
                        if (viewHolder2 != null) {
                            view3 = viewHolder2.itemView;
                        }
                        if (view2 != null) {
                            final ViewPropertyAnimator duration = view2.animate().setDuration(defaultItemAnimator.getChangeDuration());
                            defaultItemAnimator.LJIIJ.add(c1364090lUa.LIZ);
                            duration.translationX(c1364090lUa.LJ - c1364090lUa.LIZJ);
                            duration.translationY(c1364090lUa.LJFF - c1364090lUa.LIZLLL);
                            duration.alpha(0.0f).setListener(new AnimatorListenerAdapter() { // from class: X.0lUX
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animator) {
                                    defaultItemAnimator.dispatchChangeStarting(c1364090lUa.LIZ, true);
                                }

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animator) {
                                    duration.setListener(null);
                                    view2.setAlpha(1.0f);
                                    view2.setTranslationX(0.0f);
                                    view2.setTranslationY(0.0f);
                                    defaultItemAnimator.dispatchChangeFinished(c1364090lUa.LIZ, true);
                                    defaultItemAnimator.LJIIJ.remove(c1364090lUa.LIZ);
                                    defaultItemAnimator.LIZIZ();
                                }
                            }).start();
                        }
                        if (view3 != null) {
                            final ViewPropertyAnimator viewPropertyAnimatorAnimate2 = view3.animate();
                            defaultItemAnimator.LJIIJ.add(c1364090lUa.LIZIZ);
                            viewPropertyAnimatorAnimate2.translationX(0.0f).translationY(0.0f).setDuration(defaultItemAnimator.getChangeDuration()).alpha(1.0f).setListener(new AnimatorListenerAdapter() { // from class: X.0lUY
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animator) {
                                    defaultItemAnimator.dispatchChangeStarting(c1364090lUa.LIZIZ, false);
                                }

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animator) {
                                    viewPropertyAnimatorAnimate2.setListener(null);
                                    view3.setAlpha(1.0f);
                                    view3.setTranslationX(0.0f);
                                    view3.setTranslationY(0.0f);
                                    defaultItemAnimator.dispatchChangeFinished(c1364090lUa.LIZIZ, false);
                                    defaultItemAnimator.LJIIJ.remove(c1364090lUa.LIZIZ);
                                    defaultItemAnimator.LIZIZ();
                                }
                            }).start();
                        }
                    }
                    arrayList2.clear();
                    this.b.LJI.remove(arrayList2);
                }
            };
            if (z) {
                ViewCompat.postOnAnimationDelayed(arrayList2.get(0).LIZ.itemView, runnable2, getRemoveDuration());
            } else {
                runnable2.run();
            }
        }
        if (z4) {
            final ArrayList<RecyclerView.ViewHolder> arrayList3 = new ArrayList<>();
            arrayList3.addAll(this.LIZIZ);
            this.LJ.add(arrayList3);
            this.LIZIZ.clear();
            Runnable runnable3 = new Runnable() { // from class: X.0lRX
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Iterator it2 = arrayList3.iterator();
                    while (it2.hasNext()) {
                        final RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) it2.next();
                        final DefaultItemAnimator defaultItemAnimator = this.b;
                        defaultItemAnimator.getClass();
                        final View view2 = viewHolder.itemView;
                        final ViewPropertyAnimator viewPropertyAnimatorAnimate2 = view2.animate();
                        defaultItemAnimator.LJII.add(viewHolder);
                        viewPropertyAnimatorAnimate2.alpha(1.0f).setDuration(defaultItemAnimator.getAddDuration()).setListener(new AnimatorListenerAdapter() { // from class: X.0lRY
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animator) {
                                view2.setAlpha(1.0f);
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animator) {
                                defaultItemAnimator.dispatchAddStarting(viewHolder);
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animator) {
                                viewPropertyAnimatorAnimate2.setListener(null);
                                defaultItemAnimator.dispatchAddFinished(viewHolder);
                                defaultItemAnimator.LJII.remove(viewHolder);
                                defaultItemAnimator.LIZIZ();
                            }
                        }).start();
                    }
                    arrayList3.clear();
                    this.b.LJ.remove(arrayList3);
                }
            };
            if (!z && !z2 && !z3) {
                runnable3.run();
                return;
            }
            long changeDuration = 0;
            if (z) {
                removeDuration = getRemoveDuration();
            } else {
                removeDuration = 0;
            }
            if (z2) {
                moveDuration = getMoveDuration();
            } else {
                moveDuration = 0;
            }
            if (z3) {
                changeDuration = getChangeDuration();
            }
            ViewCompat.postOnAnimationDelayed(arrayList3.get(0).itemView, runnable3, removeDuration + Math.max(moveDuration, changeDuration));
        }
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public boolean animateAdd(RecyclerView.ViewHolder viewHolder) {
        LJ(viewHolder);
        viewHolder.itemView.setAlpha(0.0f);
        this.LIZIZ.add(viewHolder);
        return true;
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public boolean animateRemove(RecyclerView.ViewHolder viewHolder) {
        LJ(viewHolder);
        this.LIZ.add(viewHolder);
        return true;
    }

    public final void LIZ(List<RecyclerView.ViewHolder> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            list.get(size).itemView.animate().cancel();
        }
    }

    public final void LJ(RecyclerView.ViewHolder viewHolder) {
        if (LJIIJJI == null) {
            LJIIJJI = new ValueAnimator().getInterpolator();
        }
        viewHolder.itemView.animate().setInterpolator(LJIIJJI);
        endAnimation(viewHolder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public void endAnimation(RecyclerView.ViewHolder viewHolder) {
        View view = viewHolder.itemView;
        view.animate().cancel();
        for (int size = this.LIZJ.size() - 1; size >= 0; size--) {
            if (this.LIZJ.get(size).LIZ == viewHolder) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                dispatchMoveFinished(viewHolder);
                this.LIZJ.remove(size);
            }
        }
        LIZJ(viewHolder, this.LIZLLL);
        if (this.LIZ.remove(viewHolder)) {
            view.setAlpha(1.0f);
            dispatchRemoveFinished(viewHolder);
        }
        if (this.LIZIZ.remove(viewHolder)) {
            view.setAlpha(1.0f);
            dispatchAddFinished(viewHolder);
        }
        for (int size2 = this.LJI.size() - 1; size2 >= 0; size2--) {
            ArrayList<C1364090lUa> arrayList = this.LJI.get(size2);
            LIZJ(viewHolder, arrayList);
            if (arrayList.isEmpty()) {
                this.LJI.remove(size2);
            }
        }
        for (int size3 = this.LJFF.size() - 1; size3 >= 0; size3--) {
            ArrayList<C1364100lUb> arrayList2 = this.LJFF.get(size3);
            int size4 = arrayList2.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                }
                if (arrayList2.get(size4).LIZ == viewHolder) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    dispatchMoveFinished(viewHolder);
                    arrayList2.remove(size4);
                    if (arrayList2.isEmpty()) {
                        this.LJFF.remove(size3);
                    }
                } else {
                    size4--;
                }
            }
        }
        for (int size5 = this.LJ.size() - 1; size5 >= 0; size5--) {
            ArrayList<RecyclerView.ViewHolder> arrayList3 = this.LJ.get(size5);
            if (arrayList3.remove(viewHolder)) {
                view.setAlpha(1.0f);
                dispatchAddFinished(viewHolder);
                if (arrayList3.isEmpty()) {
                    this.LJ.remove(size5);
                }
            }
        }
        this.LJIIIZ.remove(viewHolder);
        this.LJII.remove(viewHolder);
        this.LJIIJ.remove(viewHolder);
        this.LJIIIIZZ.remove(viewHolder);
        LIZIZ();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final boolean canReuseUpdatedViewHolder(RecyclerView.ViewHolder viewHolder, List<Object> list) {
        if (list.isEmpty() && !super.canReuseUpdatedViewHolder(viewHolder, list)) {
            return false;
        }
        return true;
    }

    public final void LIZJ(RecyclerView.ViewHolder viewHolder, List list) {
        int size = list.size();
        while (true) {
            size--;
            if (size >= 0) {
                C1364090lUa c1364090lUa = (C1364090lUa) list.get(size);
                if (LIZLLL(c1364090lUa, viewHolder) && c1364090lUa.LIZ == null && c1364090lUa.LIZIZ == null) {
                    list.remove(c1364090lUa);
                }
            } else {
                return;
            }
        }
    }

    public final boolean LIZLLL(C1364090lUa c1364090lUa, RecyclerView.ViewHolder viewHolder) {
        boolean z = false;
        if (c1364090lUa.LIZIZ == viewHolder) {
            c1364090lUa.LIZIZ = null;
        } else {
            if (c1364090lUa.LIZ != viewHolder) {
                return false;
            }
            c1364090lUa.LIZ = null;
            z = true;
        }
        viewHolder.itemView.setAlpha(1.0f);
        viewHolder.itemView.setTranslationX(0.0f);
        viewHolder.itemView.setTranslationY(0.0f);
        dispatchChangeFinished(viewHolder, z);
        return true;
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateMove(RecyclerView.ViewHolder viewHolder, int i, int i2, int i3, int i4) {
        View view = viewHolder.itemView;
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) viewHolder.itemView.getTranslationY());
        LJ(viewHolder);
        int i5 = i4 - translationY;
        if (i3 - translationX == 0) {
            if (i5 == 0) {
                dispatchMoveFinished(viewHolder);
                return false;
            }
        } else {
            view.setTranslationX(-r0);
            if (i5 != 0) {
            }
            this.LIZJ.add(new C1364100lUb(viewHolder, translationX, translationY, i3, i4));
            return true;
        }
        view.setTranslationY(-i5);
        this.LIZJ.add(new C1364100lUb(viewHolder, translationX, translationY, i3, i4));
        return true;
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public boolean animateChange(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2, int i, int i2, int i3, int i4) {
        if (viewHolder == viewHolder2) {
            return animateMove(viewHolder, i, i2, i3, i4);
        }
        float translationX = viewHolder.itemView.getTranslationX();
        float translationY = viewHolder.itemView.getTranslationY();
        float alpha = viewHolder.itemView.getAlpha();
        LJ(viewHolder);
        int i5 = (int) ((i3 - i) - translationX);
        int i6 = (int) ((i4 - i2) - translationY);
        viewHolder.itemView.setTranslationX(translationX);
        viewHolder.itemView.setTranslationY(translationY);
        viewHolder.itemView.setAlpha(alpha);
        if (viewHolder2 != null) {
            LJ(viewHolder2);
            viewHolder2.itemView.setTranslationX(-i5);
            viewHolder2.itemView.setTranslationY(-i6);
            viewHolder2.itemView.setAlpha(0.0f);
        }
        this.LIZLLL.add(new C1364090lUa(viewHolder, viewHolder2, i, i2, i3, i4));
        return true;
    }
}
