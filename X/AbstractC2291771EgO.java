package X;

import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.1EgO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public abstract class AbstractC2291771EgO extends SimpleItemAnimator {
    public final ArrayList<RecyclerView.ViewHolder> LIZ = new ArrayList<>();
    public final ArrayList<RecyclerView.ViewHolder> LIZIZ = new ArrayList<>();
    public final ArrayList<C2291861EgX> LIZJ = new ArrayList<>();
    public final ArrayList<C1829480xbD> LIZLLL = new ArrayList<>();
    public final ArrayList<ArrayList<RecyclerView.ViewHolder>> LJ = new ArrayList<>();
    public final ArrayList<ArrayList<C2291861EgX>> LJFF = new ArrayList<>();
    public final ArrayList<ArrayList<C1829480xbD>> LJI = new ArrayList<>();
    public final ArrayList<RecyclerView.ViewHolder> LJII = new ArrayList<>();
    public final ArrayList<RecyclerView.ViewHolder> LJIIIIZZ = new ArrayList<>();
    public final ArrayList<RecyclerView.ViewHolder> LJIIIZ = new ArrayList<>();
    public final ArrayList<RecyclerView.ViewHolder> LJIIJ = new ArrayList<>();
    public final Interpolator LJIIJJI = new DecelerateInterpolator();

    public final void LIZIZ() {
        if (!isRunning()) {
            dispatchAnimationsFinished();
        }
    }

    public AbstractC2291771EgO() {
        setSupportsChangeAnimations(false);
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
            C2291861EgX c2291861EgX = this.LIZJ.get(size);
            View view = c2291861EgX.LIZ.itemView;
            ViewCompat.setTranslationY(view, 0.0f);
            ViewCompat.setTranslationX(view, 0.0f);
            dispatchMoveFinished(c2291861EgX.LIZ);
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
            C2291591Eg6.LIZ(viewHolder.itemView);
            dispatchAddFinished(viewHolder);
            this.LIZIZ.remove(size3);
        }
        int size4 = this.LIZLLL.size();
        while (true) {
            size4--;
            if (size4 < 0) {
                break;
            }
            C1829480xbD c1829480xbD = this.LIZLLL.get(size4);
            RecyclerView.ViewHolder viewHolder2 = c1829480xbD.LIZ;
            if (viewHolder2 != null) {
                LIZLLL(c1829480xbD, viewHolder2);
            }
            RecyclerView.ViewHolder viewHolder3 = c1829480xbD.LIZIZ;
            if (viewHolder3 != null) {
                LIZLLL(c1829480xbD, viewHolder3);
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
            ArrayList<C2291861EgX> arrayList = this.LJFF.get(size5);
            int size6 = arrayList.size();
            while (true) {
                size6--;
                if (size6 >= 0) {
                    C2291861EgX c2291861EgX2 = arrayList.get(size6);
                    View view2 = c2291861EgX2.LIZ.itemView;
                    ViewCompat.setTranslationY(view2, 0.0f);
                    ViewCompat.setTranslationX(view2, 0.0f);
                    dispatchMoveFinished(c2291861EgX2.LIZ);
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
                    ViewCompat.setAlpha(viewHolder4.itemView, 1.0f);
                    dispatchAddFinished(viewHolder4);
                    if (size8 < arrayList2.size()) {
                        arrayList2.remove(size8);
                    }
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
                ArrayList<C1829480xbD> arrayList3 = this.LJI.get(size9);
                int size10 = arrayList3.size();
                while (true) {
                    size10--;
                    if (size10 >= 0) {
                        C1829480xbD c1829480xbD2 = arrayList3.get(size10);
                        RecyclerView.ViewHolder viewHolder5 = c1829480xbD2.LIZ;
                        if (viewHolder5 != null) {
                            LIZLLL(c1829480xbD2, viewHolder5);
                        }
                        RecyclerView.ViewHolder viewHolder6 = c1829480xbD2.LIZIZ;
                        if (viewHolder6 != null) {
                            LIZLLL(c1829480xbD2, viewHolder6);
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

    /* JADX WARN: Multi-variable type inference failed */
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
            if (next instanceof InterfaceC2291871EgY) {
                ((InterfaceC2291871EgY) next).LIZ();
            } else {
                ViewPropertyAnimatorCompat viewPropertyAnimatorCompatAnimate = ViewCompat.animate(next.itemView);
                viewPropertyAnimatorCompatAnimate.alpha(0.0f);
                viewPropertyAnimatorCompatAnimate.setDuration(getRemoveDuration());
                viewPropertyAnimatorCompatAnimate.setInterpolator(this.LJIIJJI);
                viewPropertyAnimatorCompatAnimate.setListener(new C2291881EgZ(next) { // from class: X.1EgW
                    public final RecyclerView.ViewHolder LIZ;

                    @Override // X.InterfaceC2232881CKt
                    public final void onAnimationStart() {
                        this.LIZIZ.dispatchRemoveStarting(this.LIZ);
                    }

                    @Override // X.C2291881EgZ, X.InterfaceC2232881CKt
                    public final void LIZIZ(View view) {
                        C2291591Eg6.LIZ(view);
                    }

                    @Override // X.InterfaceC2232881CKt
                    public final void LIZ(View view) {
                        C2291591Eg6.LIZ(view);
                        this.LIZIZ.dispatchRemoveFinished(this.LIZ);
                        this.LIZIZ.LJIIIZ.remove(this.LIZ);
                        this.LIZIZ.LIZIZ();
                    }

                    {
                        this.LIZ = next;
                    }
                });
                viewPropertyAnimatorCompatAnimate.setStartDelay(Math.abs((next.getOldPosition() * getRemoveDuration()) / 4));
                viewPropertyAnimatorCompatAnimate.start();
            }
            this.LJIIIZ.add(next);
        }
        this.LIZ.clear();
        if (z2) {
            final ArrayList<C2291861EgX> arrayList = new ArrayList<>();
            arrayList.addAll(this.LIZJ);
            this.LJFF.add(arrayList);
            this.LIZJ.clear();
            Runnable runnable = new Runnable() { // from class: X.1EgR
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (!this.b.LJFF.remove(arrayList)) {
                        return;
                    }
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        C2291861EgX c2291861EgX = (C2291861EgX) it2.next();
                        final AbstractC2291771EgO abstractC2291771EgO = this.b;
                        final RecyclerView.ViewHolder viewHolder = c2291861EgX.LIZ;
                        int i = c2291861EgX.LIZIZ;
                        int i2 = c2291861EgX.LIZJ;
                        int i3 = c2291861EgX.LIZLLL;
                        int i4 = c2291861EgX.LJ;
                        abstractC2291771EgO.getClass();
                        View view = viewHolder.itemView;
                        final int i5 = i3 - i;
                        final int i6 = i4 - i2;
                        if (i5 != 0) {
                            ViewCompat.animate(view).translationX(0.0f);
                        }
                        if (i6 != 0) {
                            ViewCompat.animate(view).translationY(0.0f);
                        }
                        abstractC2291771EgO.LJIIIIZZ.add(viewHolder);
                        final ViewPropertyAnimatorCompat viewPropertyAnimatorCompatAnimate2 = ViewCompat.animate(view);
                        viewPropertyAnimatorCompatAnimate2.setDuration(abstractC2291771EgO.getMoveDuration());
                        viewPropertyAnimatorCompatAnimate2.setListener(new C2291881EgZ() { // from class: X.1EgU
                            @Override // X.InterfaceC2232881CKt
                            public final void onAnimationStart() {
                                abstractC2291771EgO.dispatchMoveStarting(viewHolder);
                            }

                            @Override // X.C2291881EgZ, X.InterfaceC2232881CKt
                            public final void LIZIZ(View view2) {
                                if (i5 != 0) {
                                    ViewCompat.setTranslationX(view2, 0.0f);
                                }
                                if (i6 != 0) {
                                    ViewCompat.setTranslationY(view2, 0.0f);
                                }
                            }

                            @Override // X.InterfaceC2232881CKt
                            public final void LIZ(View view2) {
                                viewPropertyAnimatorCompatAnimate2.setListener(null);
                                abstractC2291771EgO.dispatchMoveFinished(viewHolder);
                                abstractC2291771EgO.LJIIIIZZ.remove(viewHolder);
                                abstractC2291771EgO.LIZIZ();
                            }
                        });
                        viewPropertyAnimatorCompatAnimate2.start();
                    }
                    arrayList.clear();
                }
            };
            if (z) {
                ViewCompat.postOnAnimationDelayed(arrayList.get(0).LIZ.itemView, runnable, getRemoveDuration());
            } else {
                runnable.run();
            }
        }
        if (z3) {
            final ArrayList<C1829480xbD> arrayList2 = new ArrayList<>();
            arrayList2.addAll(this.LIZLLL);
            this.LJI.add(arrayList2);
            this.LIZLLL.clear();
            Runnable runnable2 = new Runnable() { // from class: X.1EgQ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View view;
                    if (!this.b.LJI.remove(arrayList2)) {
                        return;
                    }
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        final C1829480xbD c1829480xbD = (C1829480xbD) it2.next();
                        final AbstractC2291771EgO abstractC2291771EgO = this.b;
                        abstractC2291771EgO.getClass();
                        RecyclerView.ViewHolder viewHolder = c1829480xbD.LIZ;
                        final View view2 = null;
                        if (viewHolder == null) {
                            view = null;
                        } else {
                            view = viewHolder.itemView;
                        }
                        RecyclerView.ViewHolder viewHolder2 = c1829480xbD.LIZIZ;
                        if (viewHolder2 != null) {
                            view2 = viewHolder2.itemView;
                        }
                        if (view != null) {
                            abstractC2291771EgO.LJIIJ.add(viewHolder);
                            final ViewPropertyAnimatorCompat viewPropertyAnimatorCompatAnimate2 = ViewCompat.animate(view);
                            viewPropertyAnimatorCompatAnimate2.setDuration(abstractC2291771EgO.getChangeDuration());
                            viewPropertyAnimatorCompatAnimate2.translationX(c1829480xbD.LJ - c1829480xbD.LIZJ);
                            viewPropertyAnimatorCompatAnimate2.translationY(c1829480xbD.LJFF - c1829480xbD.LIZLLL);
                            viewPropertyAnimatorCompatAnimate2.alpha(0.0f);
                            viewPropertyAnimatorCompatAnimate2.setListener(new C2291881EgZ() { // from class: X.1EgS
                                @Override // X.InterfaceC2232881CKt
                                public final void onAnimationStart() {
                                    abstractC2291771EgO.dispatchChangeStarting(c1829480xbD.LIZ, true);
                                }

                                @Override // X.InterfaceC2232881CKt
                                public final void LIZ(View view3) {
                                    viewPropertyAnimatorCompatAnimate2.setListener(null);
                                    ViewCompat.setAlpha(view3, 1.0f);
                                    ViewCompat.setTranslationX(view3, 0.0f);
                                    ViewCompat.setTranslationY(view3, 0.0f);
                                    abstractC2291771EgO.dispatchChangeFinished(c1829480xbD.LIZ, true);
                                    abstractC2291771EgO.LJIIJ.remove(c1829480xbD.LIZ);
                                    abstractC2291771EgO.LIZIZ();
                                }
                            });
                            viewPropertyAnimatorCompatAnimate2.start();
                        }
                        if (view2 != null) {
                            abstractC2291771EgO.LJIIJ.add(c1829480xbD.LIZIZ);
                            final ViewPropertyAnimatorCompat viewPropertyAnimatorCompatAnimate3 = ViewCompat.animate(view2);
                            viewPropertyAnimatorCompatAnimate3.translationX(0.0f);
                            viewPropertyAnimatorCompatAnimate3.translationY(0.0f);
                            viewPropertyAnimatorCompatAnimate3.setDuration(abstractC2291771EgO.getChangeDuration());
                            viewPropertyAnimatorCompatAnimate3.alpha(1.0f);
                            viewPropertyAnimatorCompatAnimate3.setListener(new C2291881EgZ() { // from class: X.1EgT
                                @Override // X.InterfaceC2232881CKt
                                public final void onAnimationStart() {
                                    abstractC2291771EgO.dispatchChangeStarting(c1829480xbD.LIZIZ, false);
                                }

                                @Override // X.InterfaceC2232881CKt
                                public final void LIZ(View view3) {
                                    viewPropertyAnimatorCompatAnimate3.setListener(null);
                                    ViewCompat.setAlpha(view2, 1.0f);
                                    ViewCompat.setTranslationX(view2, 0.0f);
                                    ViewCompat.setTranslationY(view2, 0.0f);
                                    abstractC2291771EgO.dispatchChangeFinished(c1829480xbD.LIZIZ, false);
                                    abstractC2291771EgO.LJIIJ.remove(c1829480xbD.LIZIZ);
                                    abstractC2291771EgO.LIZIZ();
                                }
                            });
                            viewPropertyAnimatorCompatAnimate3.start();
                        }
                    }
                    arrayList2.clear();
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
            Runnable runnable3 = new Runnable() { // from class: X.1EgP
                public CallbackRunnable _d_p;

                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public final void run() {
                    if (!this.b.LJ.remove(arrayList3)) {
                        return;
                    }
                    Iterator it2 = arrayList3.iterator();
                    while (it2.hasNext()) {
                        final RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) it2.next();
                        final AbstractC2291771EgO abstractC2291771EgO = this.b;
                        abstractC2291771EgO.getClass();
                        if (viewHolder instanceof InterfaceC2291871EgY) {
                            ((InterfaceC2291871EgY) viewHolder).LIZJ();
                        } else {
                            ViewPropertyAnimatorCompat viewPropertyAnimatorCompatAnimate2 = ViewCompat.animate(viewHolder.itemView);
                            viewPropertyAnimatorCompatAnimate2.alpha(1.0f);
                            viewPropertyAnimatorCompatAnimate2.setDuration(abstractC2291771EgO.getAddDuration());
                            viewPropertyAnimatorCompatAnimate2.setInterpolator(abstractC2291771EgO.LJIIJJI);
                            viewPropertyAnimatorCompatAnimate2.setListener(new C2291881EgZ(viewHolder) { // from class: X.1EgV
                                public final RecyclerView.ViewHolder LIZ;

                                @Override // X.InterfaceC2232881CKt
                                public final void onAnimationStart() {
                                    this.LIZIZ.dispatchAddStarting(this.LIZ);
                                }

                                @Override // X.C2291881EgZ, X.InterfaceC2232881CKt
                                public final void LIZIZ(View view) {
                                    C2291591Eg6.LIZ(view);
                                }

                                @Override // X.InterfaceC2232881CKt
                                public final void LIZ(View view) {
                                    C2291591Eg6.LIZ(view);
                                    this.LIZIZ.dispatchAddFinished(this.LIZ);
                                    this.LIZIZ.LJII.remove(this.LIZ);
                                    this.LIZIZ.LIZIZ();
                                }

                                {
                                    this.LIZ = viewHolder;
                                }
                            });
                            viewPropertyAnimatorCompatAnimate2.setStartDelay(Math.abs((viewHolder.getAdapterPosition() * abstractC2291771EgO.getAddDuration()) / 4));
                            viewPropertyAnimatorCompatAnimate2.start();
                        }
                        abstractC2291771EgO.LJII.add(viewHolder);
                    }
                    arrayList3.clear();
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

    public final void LIZ(List<RecyclerView.ViewHolder> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            ViewCompat.animate(list.get(size).itemView).cancel();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateAdd(RecyclerView.ViewHolder viewHolder) {
        endAnimation(viewHolder);
        C2291591Eg6.LIZ(viewHolder.itemView);
        if (viewHolder instanceof InterfaceC2291871EgY) {
            ((InterfaceC2291871EgY) viewHolder).LIZLLL();
        } else {
            ViewCompat.setAlpha(viewHolder.itemView, 0.0f);
        }
        this.LIZIZ.add(viewHolder);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateRemove(RecyclerView.ViewHolder viewHolder) {
        endAnimation(viewHolder);
        C2291591Eg6.LIZ(viewHolder.itemView);
        if (viewHolder instanceof InterfaceC2291871EgY) {
            ((InterfaceC2291871EgY) viewHolder).LIZIZ();
        }
        this.LIZ.add(viewHolder);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void endAnimation(RecyclerView.ViewHolder viewHolder) {
        View view = viewHolder.itemView;
        ViewCompat.animate(view).cancel();
        for (int size = this.LIZJ.size() - 1; size >= 0; size--) {
            if (this.LIZJ.get(size).LIZ == viewHolder) {
                ViewCompat.setTranslationY(view, 0.0f);
                ViewCompat.setTranslationX(view, 0.0f);
                dispatchMoveFinished(viewHolder);
                this.LIZJ.remove(size);
            }
        }
        LIZJ(viewHolder, this.LIZLLL);
        if (this.LIZ.remove(viewHolder)) {
            C2291591Eg6.LIZ(viewHolder.itemView);
            dispatchRemoveFinished(viewHolder);
        }
        if (this.LIZIZ.remove(viewHolder)) {
            C2291591Eg6.LIZ(viewHolder.itemView);
            dispatchAddFinished(viewHolder);
        }
        for (int size2 = this.LJI.size() - 1; size2 >= 0; size2--) {
            ArrayList<C1829480xbD> arrayList = this.LJI.get(size2);
            LIZJ(viewHolder, arrayList);
            if (arrayList.isEmpty()) {
                this.LJI.remove(size2);
            }
        }
        for (int size3 = this.LJFF.size() - 1; size3 >= 0; size3--) {
            ArrayList<C2291861EgX> arrayList2 = this.LJFF.get(size3);
            int size4 = arrayList2.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                }
                if (arrayList2.get(size4).LIZ == viewHolder) {
                    ViewCompat.setTranslationY(view, 0.0f);
                    ViewCompat.setTranslationX(view, 0.0f);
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
                C2291591Eg6.LIZ(viewHolder.itemView);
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

    public final void LIZJ(RecyclerView.ViewHolder viewHolder, List list) {
        int size = list.size();
        while (true) {
            size--;
            if (size >= 0) {
                C1829480xbD c1829480xbD = (C1829480xbD) list.get(size);
                if (LIZLLL(c1829480xbD, viewHolder) && c1829480xbD.LIZ == null && c1829480xbD.LIZIZ == null) {
                    list.remove(c1829480xbD);
                }
            } else {
                return;
            }
        }
    }

    public final boolean LIZLLL(C1829480xbD c1829480xbD, RecyclerView.ViewHolder viewHolder) {
        boolean z = false;
        if (c1829480xbD.LIZIZ == viewHolder) {
            c1829480xbD.LIZIZ = null;
        } else {
            if (c1829480xbD.LIZ != viewHolder) {
                return false;
            }
            c1829480xbD.LIZ = null;
            z = true;
        }
        ViewCompat.setAlpha(viewHolder.itemView, 1.0f);
        ViewCompat.setTranslationX(viewHolder.itemView, 0.0f);
        ViewCompat.setTranslationY(viewHolder.itemView, 0.0f);
        dispatchChangeFinished(viewHolder, z);
        return true;
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateMove(RecyclerView.ViewHolder viewHolder, int i, int i2, int i3, int i4) {
        View view = viewHolder.itemView;
        int translationX = (int) (i + ViewCompat.getTranslationX(view));
        int translationY = (int) (i2 + ViewCompat.getTranslationY(viewHolder.itemView));
        endAnimation(viewHolder);
        int i5 = i4 - translationY;
        if (i3 - translationX == 0) {
            if (i5 == 0) {
                dispatchMoveFinished(viewHolder);
                return false;
            }
        } else {
            ViewCompat.setTranslationX(view, -r0);
            if (i5 != 0) {
            }
            this.LIZJ.add(new C2291861EgX(viewHolder, translationX, translationY, i3, i4));
            return true;
        }
        ViewCompat.setTranslationY(view, -i5);
        this.LIZJ.add(new C2291861EgX(viewHolder, translationX, translationY, i3, i4));
        return true;
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateChange(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2, int i, int i2, int i3, int i4) {
        if (viewHolder == viewHolder2) {
            return animateMove(viewHolder, i, i2, i3, i4);
        }
        float translationX = ViewCompat.getTranslationX(viewHolder.itemView);
        float translationY = ViewCompat.getTranslationY(viewHolder.itemView);
        float alpha = ViewCompat.getAlpha(viewHolder.itemView);
        endAnimation(viewHolder);
        int i5 = (int) ((i3 - i) - translationX);
        int i6 = (int) ((i4 - i2) - translationY);
        ViewCompat.setTranslationX(viewHolder.itemView, translationX);
        ViewCompat.setTranslationY(viewHolder.itemView, translationY);
        ViewCompat.setAlpha(viewHolder.itemView, alpha);
        if (viewHolder2 != null && viewHolder2.itemView != null) {
            endAnimation(viewHolder2);
            ViewCompat.setTranslationX(viewHolder2.itemView, -i5);
            ViewCompat.setTranslationY(viewHolder2.itemView, -i6);
            ViewCompat.setAlpha(viewHolder2.itemView, 0.0f);
        }
        this.LIZLLL.add(new C1829480xbD(viewHolder, viewHolder2, i, i2, i3, i4));
        return true;
    }
}
