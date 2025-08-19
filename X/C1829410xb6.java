package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0xb6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1829410xb6 extends SimpleItemAnimator {
    public static TimeInterpolator LJIIJJI;
    public final ArrayList<RecyclerView.ViewHolder> LIZ = new ArrayList<>();
    public final ArrayList<RecyclerView.ViewHolder> LIZIZ = new ArrayList<>();
    public final ArrayList<C1829470xbC> LIZJ = new ArrayList<>();
    public final ArrayList<C1829460xbB> LIZLLL = new ArrayList<>();
    public final ArrayList<ArrayList<RecyclerView.ViewHolder>> LJ = new ArrayList<>();
    public final ArrayList<ArrayList<C1829470xbC>> LJFF = new ArrayList<>();
    public final ArrayList<ArrayList<C1829460xbB>> LJI = new ArrayList<>();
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
    public final boolean isRunning() {
        if (this.LIZIZ.isEmpty() && this.LIZLLL.isEmpty() && this.LIZJ.isEmpty() && this.LIZ.isEmpty() && this.LJIIIIZZ.isEmpty() && this.LJIIIZ.isEmpty() && this.LJII.isEmpty() && this.LJIIJ.isEmpty() && this.LJFF.isEmpty() && this.LJ.isEmpty() && this.LJI.isEmpty()) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void endAnimations() {
        int size = this.LIZJ.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            C1829470xbC c1829470xbC = this.LIZJ.get(size);
            View view = c1829470xbC.LIZ.itemView;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            dispatchMoveFinished(c1829470xbC.LIZ);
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
            dispatchAddFinished(this.LIZIZ.get(size3));
            this.LIZIZ.remove(size3);
        }
        int size4 = this.LIZLLL.size();
        while (true) {
            size4--;
            if (size4 < 0) {
                break;
            }
            C1829460xbB c1829460xbB = this.LIZLLL.get(size4);
            RecyclerView.ViewHolder viewHolder = c1829460xbB.LIZ;
            if (viewHolder != null) {
                LIZLLL(c1829460xbB, viewHolder);
            }
            RecyclerView.ViewHolder viewHolder2 = c1829460xbB.LIZIZ;
            if (viewHolder2 != null) {
                LIZLLL(c1829460xbB, viewHolder2);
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
            ArrayList<C1829470xbC> arrayList = this.LJFF.get(size5);
            int size6 = arrayList.size();
            while (true) {
                size6--;
                if (size6 >= 0) {
                    C1829470xbC c1829470xbC2 = arrayList.get(size6);
                    View view2 = c1829470xbC2.LIZ.itemView;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    dispatchMoveFinished(c1829470xbC2.LIZ);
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
                    dispatchAddFinished(arrayList2.get(size8));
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
                ArrayList<C1829460xbB> arrayList3 = this.LJI.get(size9);
                int size10 = arrayList3.size();
                while (true) {
                    size10--;
                    if (size10 >= 0) {
                        C1829460xbB c1829460xbB2 = arrayList3.get(size10);
                        RecyclerView.ViewHolder viewHolder3 = c1829460xbB2.LIZ;
                        if (viewHolder3 != null) {
                            LIZLLL(c1829460xbB2, viewHolder3);
                        }
                        RecyclerView.ViewHolder viewHolder4 = c1829460xbB2.LIZIZ;
                        if (viewHolder4 != null) {
                            LIZLLL(c1829460xbB2, viewHolder4);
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
    public final void runPendingAnimations() {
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
            final ViewPropertyAnimator viewPropertyAnimatorAnimate = next.itemView.animate();
            this.LJIIIZ.add(next);
            viewPropertyAnimatorAnimate.setDuration(getRemoveDuration()).setListener(new AnimatorListenerAdapter() { // from class: X.0xb3
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    this.c.dispatchRemoveStarting(next);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    viewPropertyAnimatorAnimate.setListener(null);
                    this.c.dispatchRemoveFinished(next);
                    this.c.LJIIIZ.remove(next);
                    this.c.LIZIZ();
                }
            }).start();
        }
        this.LIZ.clear();
        if (z2) {
            final ArrayList<C1829470xbC> arrayList = new ArrayList<>();
            arrayList.addAll(this.LIZJ);
            this.LJFF.add(arrayList);
            this.LIZJ.clear();
            Runnable runnable = new Runnable() { // from class: X.0xb7
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        C1829470xbC c1829470xbC = (C1829470xbC) it2.next();
                        final C1829410xb6 c1829410xb6 = this.b;
                        final RecyclerView.ViewHolder viewHolder = c1829470xbC.LIZ;
                        int i = c1829470xbC.LIZIZ;
                        int i2 = c1829470xbC.LIZJ;
                        int i3 = c1829470xbC.LIZLLL;
                        int i4 = c1829470xbC.LJ;
                        c1829410xb6.getClass();
                        final View view = viewHolder.itemView;
                        final int i5 = i3 - i;
                        final int i6 = i4 - i2;
                        if (i5 != 0) {
                            view.animate().translationX(0.0f);
                        }
                        if (i6 != 0) {
                            view.animate().translationY(0.0f);
                        }
                        final ViewPropertyAnimator viewPropertyAnimatorAnimate2 = view.animate();
                        c1829410xb6.LJIIIIZZ.add(viewHolder);
                        viewPropertyAnimatorAnimate2.setDuration(c1829410xb6.getMoveDuration()).setListener(new AnimatorListenerAdapter() { // from class: X.0xb2
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animator) {
                                c1829410xb6.dispatchMoveStarting(viewHolder);
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animator) {
                                if (i5 != 0) {
                                    view.setTranslationX(0.0f);
                                }
                                if (i6 != 0) {
                                    view.setTranslationY(0.0f);
                                }
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animator) {
                                viewPropertyAnimatorAnimate2.setListener(null);
                                c1829410xb6.dispatchMoveFinished(viewHolder);
                                c1829410xb6.LJIIIIZZ.remove(viewHolder);
                                c1829410xb6.LIZIZ();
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
            final ArrayList<C1829460xbB> arrayList2 = new ArrayList<>();
            arrayList2.addAll(this.LIZLLL);
            this.LJI.add(arrayList2);
            this.LIZLLL.clear();
            Runnable runnable2 = new Runnable() { // from class: X.0xb8
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    final View view;
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        final C1829460xbB c1829460xbB = (C1829460xbB) it2.next();
                        final C1829410xb6 c1829410xb6 = this.b;
                        c1829410xb6.getClass();
                        RecyclerView.ViewHolder viewHolder = c1829460xbB.LIZ;
                        final View view2 = null;
                        if (viewHolder == null) {
                            view = null;
                        } else {
                            view = viewHolder.itemView;
                        }
                        RecyclerView.ViewHolder viewHolder2 = c1829460xbB.LIZIZ;
                        if (viewHolder2 != null) {
                            view2 = viewHolder2.itemView;
                        }
                        if (view != null) {
                            final ViewPropertyAnimator duration = view.animate().setDuration(c1829410xb6.getChangeDuration());
                            c1829410xb6.LJIIJ.add(c1829460xbB.LIZ);
                            duration.translationX(c1829460xbB.LJ - c1829460xbB.LIZJ);
                            duration.translationY(c1829460xbB.LJFF - c1829460xbB.LIZLLL);
                            duration.setListener(new AnimatorListenerAdapter() { // from class: X.0xb9
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animator) {
                                    c1829410xb6.dispatchChangeStarting(c1829460xbB.LIZ, true);
                                }

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animator) {
                                    duration.setListener(null);
                                    view.setTranslationX(0.0f);
                                    view.setTranslationY(0.0f);
                                    c1829410xb6.dispatchChangeFinished(c1829460xbB.LIZ, true);
                                    c1829410xb6.LJIIJ.remove(c1829460xbB.LIZ);
                                    c1829410xb6.LIZIZ();
                                }
                            }).start();
                        }
                        if (view2 != null) {
                            final ViewPropertyAnimator viewPropertyAnimatorAnimate2 = view2.animate();
                            c1829410xb6.LJIIJ.add(c1829460xbB.LIZIZ);
                            viewPropertyAnimatorAnimate2.translationX(0.0f).translationY(0.0f).setDuration(c1829410xb6.getChangeDuration()).setListener(new AnimatorListenerAdapter() { // from class: X.0xbA
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animator) {
                                    c1829410xb6.dispatchChangeStarting(c1829460xbB.LIZIZ, false);
                                }

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animator) {
                                    viewPropertyAnimatorAnimate2.setListener(null);
                                    view2.setTranslationX(0.0f);
                                    view2.setTranslationY(0.0f);
                                    c1829410xb6.dispatchChangeFinished(c1829460xbB.LIZIZ, false);
                                    c1829410xb6.LJIIJ.remove(c1829460xbB.LIZIZ);
                                    c1829410xb6.LIZIZ();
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
            Runnable runnable3 = new Runnable() { // from class: X.0xb5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Iterator it2 = arrayList3.iterator();
                    while (it2.hasNext()) {
                        final RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) it2.next();
                        final C1829410xb6 c1829410xb6 = this.b;
                        c1829410xb6.getClass();
                        final ViewPropertyAnimator viewPropertyAnimatorAnimate2 = viewHolder.itemView.animate();
                        c1829410xb6.LJII.add(viewHolder);
                        viewPropertyAnimatorAnimate2.setDuration(c1829410xb6.getAddDuration()).setListener(new AnimatorListenerAdapter() { // from class: X.0xb4
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animator) {
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animator) {
                                c1829410xb6.dispatchAddStarting(viewHolder);
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animator) {
                                viewPropertyAnimatorAnimate2.setListener(null);
                                c1829410xb6.dispatchAddFinished(viewHolder);
                                c1829410xb6.LJII.remove(viewHolder);
                                c1829410xb6.LIZIZ();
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
    public final boolean animateAdd(RecyclerView.ViewHolder viewHolder) {
        LJ(viewHolder);
        this.LIZIZ.add(viewHolder);
        return true;
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateRemove(RecyclerView.ViewHolder viewHolder) {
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
    public final void endAnimation(RecyclerView.ViewHolder viewHolder) {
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
            dispatchRemoveFinished(viewHolder);
        }
        if (this.LIZIZ.remove(viewHolder)) {
            dispatchAddFinished(viewHolder);
        }
        for (int size2 = this.LJI.size() - 1; size2 >= 0; size2--) {
            ArrayList<C1829460xbB> arrayList = this.LJI.get(size2);
            LIZJ(viewHolder, arrayList);
            if (arrayList.isEmpty()) {
                this.LJI.remove(size2);
            }
        }
        for (int size3 = this.LJFF.size() - 1; size3 >= 0; size3--) {
            ArrayList<C1829470xbC> arrayList2 = this.LJFF.get(size3);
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
                C1829460xbB c1829460xbB = (C1829460xbB) list.get(size);
                if (LIZLLL(c1829460xbB, viewHolder) && c1829460xbB.LIZ == null && c1829460xbB.LIZIZ == null) {
                    list.remove(c1829460xbB);
                }
            } else {
                return;
            }
        }
    }

    public final boolean LIZLLL(C1829460xbB c1829460xbB, RecyclerView.ViewHolder viewHolder) {
        boolean z = false;
        if (c1829460xbB.LIZIZ == viewHolder) {
            c1829460xbB.LIZIZ = null;
        } else {
            if (c1829460xbB.LIZ != viewHolder) {
                return false;
            }
            c1829460xbB.LIZ = null;
            z = true;
        }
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
            this.LIZJ.add(new C1829470xbC(viewHolder, translationX, translationY, i3, i4));
            return true;
        }
        view.setTranslationY(-i5);
        this.LIZJ.add(new C1829470xbC(viewHolder, translationX, translationY, i3, i4));
        return true;
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateChange(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2, int i, int i2, int i3, int i4) {
        if (viewHolder == viewHolder2) {
            return animateMove(viewHolder, i, i2, i3, i4);
        }
        float translationX = viewHolder.itemView.getTranslationX();
        float translationY = viewHolder.itemView.getTranslationY();
        LJ(viewHolder);
        int i5 = (int) ((i3 - i) - translationX);
        int i6 = (int) ((i4 - i2) - translationY);
        viewHolder.itemView.setTranslationX(translationX);
        viewHolder.itemView.setTranslationY(translationY);
        if (viewHolder2 != null) {
            LJ(viewHolder2);
            viewHolder2.itemView.setTranslationX(-i5);
            viewHolder2.itemView.setTranslationY(-i6);
        }
        this.LIZLLL.add(new C1829460xbB(viewHolder, viewHolder2, i, i2, i3, i4));
        return true;
    }
}
