package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.LinearInterpolator;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0xYM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1827710xYM extends SimpleItemAnimator {
    public static TimeInterpolator LJIIL = new LinearInterpolator();
    public final float LIZ;
    public final ArrayList<RecyclerView.ViewHolder> LIZIZ = new ArrayList<>();
    public final ArrayList<RecyclerView.ViewHolder> LIZJ = new ArrayList<>();
    public final ArrayList<C1827780xYT> LIZLLL = new ArrayList<>();
    public final ArrayList<C1827760xYR> LJ = new ArrayList<>();
    public final ArrayList<ArrayList<RecyclerView.ViewHolder>> LJFF = new ArrayList<>();
    public final ArrayList<ArrayList<C1827780xYT>> LJI = new ArrayList<>();
    public final ArrayList<ArrayList<C1827760xYR>> LJII = new ArrayList<>();
    public final ArrayList<RecyclerView.ViewHolder> LJIIIIZZ = new ArrayList<>();
    public final ArrayList<RecyclerView.ViewHolder> LJIIIZ = new ArrayList<>();
    public final ArrayList<RecyclerView.ViewHolder> LJIIJ = new ArrayList<>();
    public final ArrayList<RecyclerView.ViewHolder> LJIIJJI = new ArrayList<>();

    public final void LIZIZ() {
        if (!isRunning()) {
            dispatchAnimationsFinished();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final boolean isRunning() {
        if (this.LIZJ.isEmpty() && this.LJ.isEmpty() && this.LIZLLL.isEmpty() && this.LIZIZ.isEmpty() && this.LJIIIZ.isEmpty() && this.LJIIJ.isEmpty() && this.LJIIIIZZ.isEmpty() && this.LJIIJJI.isEmpty() && this.LJI.isEmpty() && this.LJFF.isEmpty() && this.LJII.isEmpty()) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void endAnimations() {
        int size = this.LIZLLL.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            C1827780xYT c1827780xYT = this.LIZLLL.get(size);
            View view = c1827780xYT.LIZ.itemView;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            dispatchMoveFinished(c1827780xYT.LIZ);
            this.LIZLLL.remove(size);
        }
        int size2 = this.LIZIZ.size();
        while (true) {
            size2--;
            if (size2 < 0) {
                break;
            }
            dispatchRemoveFinished(this.LIZIZ.get(size2));
            this.LIZIZ.remove(size2);
        }
        int size3 = this.LIZJ.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            RecyclerView.ViewHolder viewHolder = this.LIZJ.get(size3);
            viewHolder.itemView.setAlpha(1.0f);
            dispatchAddFinished(viewHolder);
            this.LIZJ.remove(size3);
        }
        int size4 = this.LJ.size();
        while (true) {
            size4--;
            if (size4 < 0) {
                break;
            }
            C1827760xYR c1827760xYR = this.LJ.get(size4);
            RecyclerView.ViewHolder viewHolder2 = c1827760xYR.LIZ;
            if (viewHolder2 != null) {
                LIZLLL(c1827760xYR, viewHolder2);
            }
            RecyclerView.ViewHolder viewHolder3 = c1827760xYR.LIZIZ;
            if (viewHolder3 != null) {
                LIZLLL(c1827760xYR, viewHolder3);
            }
        }
        this.LJ.clear();
        if (!isRunning()) {
            return;
        }
        int size5 = this.LJI.size();
        while (true) {
            size5--;
            if (size5 < 0) {
                break;
            }
            ArrayList<C1827780xYT> arrayList = this.LJI.get(size5);
            int size6 = arrayList.size();
            while (true) {
                size6--;
                if (size6 >= 0) {
                    C1827780xYT c1827780xYT2 = arrayList.get(size6);
                    View view2 = c1827780xYT2.LIZ.itemView;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    dispatchMoveFinished(c1827780xYT2.LIZ);
                    arrayList.remove(size6);
                    if (arrayList.isEmpty()) {
                        this.LJI.remove(arrayList);
                    }
                }
            }
        }
        int size7 = this.LJFF.size();
        while (true) {
            size7--;
            if (size7 < 0) {
                break;
            }
            ArrayList<RecyclerView.ViewHolder> arrayList2 = this.LJFF.get(size7);
            int size8 = arrayList2.size();
            while (true) {
                size8--;
                if (size8 >= 0) {
                    RecyclerView.ViewHolder viewHolder4 = arrayList2.get(size8);
                    viewHolder4.itemView.setAlpha(1.0f);
                    dispatchAddFinished(viewHolder4);
                    arrayList2.remove(size8);
                    if (arrayList2.isEmpty()) {
                        this.LJFF.remove(arrayList2);
                    }
                }
            }
        }
        int size9 = this.LJII.size();
        while (true) {
            size9--;
            if (size9 >= 0) {
                ArrayList<C1827760xYR> arrayList3 = this.LJII.get(size9);
                int size10 = arrayList3.size();
                while (true) {
                    size10--;
                    if (size10 >= 0) {
                        C1827760xYR c1827760xYR2 = arrayList3.get(size10);
                        RecyclerView.ViewHolder viewHolder5 = c1827760xYR2.LIZ;
                        if (viewHolder5 != null) {
                            LIZLLL(c1827760xYR2, viewHolder5);
                        }
                        RecyclerView.ViewHolder viewHolder6 = c1827760xYR2.LIZIZ;
                        if (viewHolder6 != null) {
                            LIZLLL(c1827760xYR2, viewHolder6);
                        }
                        if (arrayList3.isEmpty()) {
                            this.LJII.remove(arrayList3);
                        }
                    }
                }
            } else {
                LIZ(this.LJIIJ);
                LIZ(this.LJIIIZ);
                LIZ(this.LJIIIIZZ);
                LIZ(this.LJIIJJI);
                dispatchAnimationsFinished();
                return;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void runPendingAnimations() {
        long removeDuration;
        long moveDuration;
        boolean z = !this.LIZIZ.isEmpty();
        boolean z2 = !this.LIZLLL.isEmpty();
        boolean z3 = !this.LJ.isEmpty();
        boolean z4 = !this.LIZJ.isEmpty();
        if (!z && !z2 && !z4 && !z3) {
            return;
        }
        Iterator<RecyclerView.ViewHolder> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            final RecyclerView.ViewHolder next = it.next();
            final View view = next.itemView;
            final ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
            this.LJIIJ.add(next);
            viewPropertyAnimatorAnimate.setDuration(getRemoveDuration()).alpha(0.0f).setListener(new AnimatorListenerAdapter() { // from class: X.0xYL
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
                    this.LJIIJ.remove(next);
                    this.LIZIZ();
                }
            }).start();
        }
        this.LIZIZ.clear();
        if (z2) {
            final ArrayList<C1827780xYT> arrayList = new ArrayList<>();
            arrayList.addAll(this.LIZLLL);
            this.LJI.add(arrayList);
            this.LIZLLL.clear();
            Runnable runnable = new Runnable() { // from class: X.0xYO
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        C1827780xYT c1827780xYT = (C1827780xYT) it2.next();
                        final C1827710xYM c1827710xYM = this.b;
                        final RecyclerView.ViewHolder viewHolder = c1827780xYT.LIZ;
                        int i = c1827780xYT.LIZIZ;
                        int i2 = c1827780xYT.LIZJ;
                        int i3 = c1827780xYT.LIZLLL;
                        int i4 = c1827780xYT.LJ;
                        c1827710xYM.getClass();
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
                        c1827710xYM.LJIIIZ.add(viewHolder);
                        viewPropertyAnimatorAnimate2.setDuration(c1827710xYM.getMoveDuration()).setListener(new AnimatorListenerAdapter() { // from class: X.0xYS
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animator) {
                                c1827710xYM.dispatchMoveStarting(viewHolder);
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
                                c1827710xYM.dispatchMoveFinished(viewHolder);
                                c1827710xYM.LJIIIZ.remove(viewHolder);
                                c1827710xYM.LIZIZ();
                            }
                        }).start();
                    }
                    arrayList.clear();
                    this.b.LJI.remove(arrayList);
                }
            };
            if (z) {
                ViewCompat.postOnAnimationDelayed(arrayList.get(0).LIZ.itemView, runnable, getRemoveDuration());
            } else {
                runnable.run();
            }
        }
        if (z3) {
            final ArrayList<C1827760xYR> arrayList2 = new ArrayList<>();
            arrayList2.addAll(this.LJ);
            this.LJII.add(arrayList2);
            this.LJ.clear();
            Runnable runnable2 = new Runnable() { // from class: X.0xYN
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    final View view2;
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        final C1827760xYR c1827760xYR = (C1827760xYR) it2.next();
                        final C1827710xYM c1827710xYM = this.b;
                        c1827710xYM.getClass();
                        RecyclerView.ViewHolder viewHolder = c1827760xYR.LIZ;
                        final View view3 = null;
                        if (viewHolder == null) {
                            view2 = null;
                        } else {
                            view2 = viewHolder.itemView;
                        }
                        RecyclerView.ViewHolder viewHolder2 = c1827760xYR.LIZIZ;
                        if (viewHolder2 != null) {
                            view3 = viewHolder2.itemView;
                        }
                        if (view2 != null) {
                            final ViewPropertyAnimator duration = view2.animate().setDuration(c1827710xYM.getChangeDuration());
                            c1827710xYM.LJIIJJI.add(c1827760xYR.LIZ);
                            duration.translationX(c1827760xYR.LJ - c1827760xYR.LIZJ);
                            duration.translationY(c1827760xYR.LJFF - c1827760xYR.LIZLLL);
                            duration.alpha(0.0f).setListener(new AnimatorListenerAdapter() { // from class: X.0xYP
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animator) {
                                    c1827710xYM.dispatchChangeStarting(c1827760xYR.LIZ, true);
                                }

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animator) {
                                    duration.setListener(null);
                                    view2.setAlpha(1.0f);
                                    view2.setTranslationX(0.0f);
                                    view2.setTranslationY(0.0f);
                                    c1827710xYM.dispatchChangeFinished(c1827760xYR.LIZ, true);
                                    c1827710xYM.LJIIJJI.remove(c1827760xYR.LIZ);
                                    c1827710xYM.LIZIZ();
                                }
                            }).start();
                        }
                        if (view3 != null) {
                            final ViewPropertyAnimator viewPropertyAnimatorAnimate2 = view3.animate();
                            c1827710xYM.LJIIJJI.add(c1827760xYR.LIZIZ);
                            viewPropertyAnimatorAnimate2.translationX(0.0f).translationY(0.0f).setDuration(c1827710xYM.getChangeDuration()).alpha(1.0f).setListener(new AnimatorListenerAdapter() { // from class: X.0xYQ
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animator) {
                                    c1827710xYM.dispatchChangeStarting(c1827760xYR.LIZIZ, false);
                                }

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animator) {
                                    viewPropertyAnimatorAnimate2.setListener(null);
                                    view3.setAlpha(1.0f);
                                    view3.setTranslationX(0.0f);
                                    view3.setTranslationY(0.0f);
                                    c1827710xYM.dispatchChangeFinished(c1827760xYR.LIZIZ, false);
                                    c1827710xYM.LJIIJJI.remove(c1827760xYR.LIZIZ);
                                    c1827710xYM.LIZIZ();
                                }
                            }).start();
                        }
                    }
                    arrayList2.clear();
                    this.b.LJII.remove(arrayList2);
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
            arrayList3.addAll(this.LIZJ);
            this.LJFF.add(arrayList3);
            this.LIZJ.clear();
            Runnable runnable3 = new Runnable() { // from class: X.0xYK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    float size = arrayList3.size() * this.b.LIZ;
                    Iterator it2 = arrayList3.iterator();
                    while (it2.hasNext()) {
                        final RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) it2.next();
                        final C1827710xYM c1827710xYM = this.b;
                        c1827710xYM.getClass();
                        final View view2 = viewHolder.itemView;
                        final ViewPropertyAnimator viewPropertyAnimatorAnimate2 = view2.animate();
                        view2.setTranslationX(-size);
                        ViewCompat.setZ(view2, -100.0f);
                        c1827710xYM.LJIIIIZZ.add(viewHolder);
                        viewPropertyAnimatorAnimate2.alpha(1.0f).translationX(0.0f).setDuration(c1827710xYM.getAddDuration()).setListener(new AnimatorListenerAdapter() { // from class: X.0xYJ
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animator) {
                                c1827710xYM.dispatchAddStarting(viewHolder);
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animator) {
                                view2.setAlpha(1.0f);
                                view2.setTranslationX(0.0f);
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animator) {
                                ViewCompat.setZ(view2, 0.0f);
                                viewPropertyAnimatorAnimate2.setListener(null);
                                c1827710xYM.dispatchAddFinished(viewHolder);
                                c1827710xYM.LJIIIIZZ.remove(viewHolder);
                                c1827710xYM.LIZIZ();
                            }
                        }).start();
                    }
                    arrayList3.clear();
                    this.b.LJFF.remove(arrayList3);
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
        viewHolder.itemView.setAlpha(0.0f);
        this.LIZJ.add(viewHolder);
        return true;
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateRemove(RecyclerView.ViewHolder viewHolder) {
        LJ(viewHolder);
        this.LIZIZ.add(viewHolder);
        return true;
    }

    public final void LIZ(List<RecyclerView.ViewHolder> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            list.get(size).itemView.animate().cancel();
        }
    }

    public final void LJ(RecyclerView.ViewHolder viewHolder) {
        if (LJIIL == null) {
            LJIIL = new ValueAnimator().getInterpolator();
        }
        viewHolder.itemView.animate().setInterpolator(LJIIL);
        endAnimation(viewHolder);
    }

    public C1827710xYM(float f) {
        this.LIZ = f;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void endAnimation(RecyclerView.ViewHolder viewHolder) {
        View view = viewHolder.itemView;
        view.animate().cancel();
        for (int size = this.LIZLLL.size() - 1; size >= 0; size--) {
            if (this.LIZLLL.get(size).LIZ == viewHolder) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                dispatchMoveFinished(viewHolder);
                this.LIZLLL.remove(size);
            }
        }
        LIZJ(viewHolder, this.LJ);
        if (this.LIZIZ.remove(viewHolder)) {
            view.setAlpha(1.0f);
            dispatchRemoveFinished(viewHolder);
        }
        if (this.LIZJ.remove(viewHolder)) {
            view.setAlpha(1.0f);
            dispatchAddFinished(viewHolder);
        }
        for (int size2 = this.LJII.size() - 1; size2 >= 0; size2--) {
            ArrayList<C1827760xYR> arrayList = this.LJII.get(size2);
            LIZJ(viewHolder, arrayList);
            if (arrayList.isEmpty()) {
                this.LJII.remove(size2);
            }
        }
        for (int size3 = this.LJI.size() - 1; size3 >= 0; size3--) {
            ArrayList<C1827780xYT> arrayList2 = this.LJI.get(size3);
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
                        this.LJI.remove(size3);
                    }
                } else {
                    size4--;
                }
            }
        }
        for (int size5 = this.LJFF.size() - 1; size5 >= 0; size5--) {
            ArrayList<RecyclerView.ViewHolder> arrayList3 = this.LJFF.get(size5);
            if (arrayList3.remove(viewHolder)) {
                view.setAlpha(1.0f);
                dispatchAddFinished(viewHolder);
                if (arrayList3.isEmpty()) {
                    this.LJFF.remove(size5);
                }
            }
        }
        this.LJIIJ.remove(viewHolder);
        this.LJIIIIZZ.remove(viewHolder);
        this.LJIIJJI.remove(viewHolder);
        this.LJIIIZ.remove(viewHolder);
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
                C1827760xYR c1827760xYR = (C1827760xYR) list.get(size);
                if (LIZLLL(c1827760xYR, viewHolder) && c1827760xYR.LIZ == null && c1827760xYR.LIZIZ == null) {
                    list.remove(c1827760xYR);
                }
            } else {
                return;
            }
        }
    }

    public final boolean LIZLLL(C1827760xYR c1827760xYR, RecyclerView.ViewHolder viewHolder) {
        boolean z = false;
        if (c1827760xYR.LIZIZ == viewHolder) {
            c1827760xYR.LIZIZ = null;
        } else {
            if (c1827760xYR.LIZ != viewHolder) {
                return false;
            }
            c1827760xYR.LIZ = null;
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
            this.LIZLLL.add(new C1827780xYT(viewHolder, translationX, translationY, i3, i4));
            return true;
        }
        view.setTranslationY(-i5);
        this.LIZLLL.add(new C1827780xYT(viewHolder, translationX, translationY, i3, i4));
        return true;
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateChange(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2, int i, int i2, int i3, int i4) {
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
        this.LJ.add(new C1827760xYR(viewHolder, viewHolder2, i, i2, i3, i4));
        return true;
    }
}
