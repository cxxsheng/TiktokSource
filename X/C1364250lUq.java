package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.ss.android.ugc.aweme.im.abtest.IMShareGetConvSyncExp;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lUq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1364250lUq extends SimpleItemAnimator {
    public static TimeInterpolator LJIIL;
    public final boolean LIZ;
    public final ArrayList<RecyclerView.ViewHolder> LIZIZ = new ArrayList<>();
    public final ArrayList<RecyclerView.ViewHolder> LIZJ = new ArrayList<>();
    public final ArrayList<C1364270lUs> LIZLLL = new ArrayList<>();
    public final ArrayList<C1364240lUp> LJ = new ArrayList<>();
    public final ArrayList<ArrayList<RecyclerView.ViewHolder>> LJFF = new ArrayList<>();
    public final ArrayList<ArrayList<C1364270lUs>> LJI = new ArrayList<>();
    public final ArrayList<ArrayList<C1364240lUp>> LJII = new ArrayList<>();
    public final ArrayList<RecyclerView.ViewHolder> LJIIIIZZ = new ArrayList<>();
    public final ArrayList<RecyclerView.ViewHolder> LJIIIZ = new ArrayList<>();
    public final ArrayList<RecyclerView.ViewHolder> LJIIJ = new ArrayList<>();
    public final ArrayList<RecyclerView.ViewHolder> LJIIJJI = new ArrayList<>();

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final boolean isRunning() {
        if ((!this.LIZJ.isEmpty()) || (!this.LJ.isEmpty()) || (!this.LIZLLL.isEmpty()) || (!this.LIZIZ.isEmpty()) || (!this.LJIIIZ.isEmpty()) || (!this.LJIIJ.isEmpty()) || (!this.LJIIIIZZ.isEmpty()) || (!this.LJIIJJI.isEmpty()) || (!this.LJI.isEmpty()) || (!this.LJFF.isEmpty()) || (!this.LJII.isEmpty())) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void runPendingAnimations() {
        boolean z = !this.LIZIZ.isEmpty();
        boolean z2 = !this.LIZLLL.isEmpty();
        boolean z3 = !this.LJ.isEmpty();
        boolean z4 = !this.LIZJ.isEmpty();
        if (!z && !z2 && !z4 && !z3) {
            return;
        }
        Iterator<RecyclerView.ViewHolder> it = this.LIZIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            RecyclerView.ViewHolder next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            final RecyclerView.ViewHolder viewHolder = next;
            final View itemView = viewHolder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            final ViewPropertyAnimator viewPropertyAnimatorAnimate = itemView.animate();
            this.LJIIJ.add(viewHolder);
            viewPropertyAnimatorAnimate.setDuration(getRemoveDuration()).scaleY(0.0f).scaleX(0.0f).alpha(0.0f).setListener(new AnimatorListenerAdapter() { // from class: X.0eDY
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                    this.a.dispatchRemoveStarting(viewHolder);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                    viewPropertyAnimatorAnimate.setListener(null);
                    if (this.a.LIZ) {
                        itemView.setAlpha(1.0f);
                        itemView.setScaleX(1.0f);
                        itemView.setScaleY(1.0f);
                    } else {
                        itemView.setVisibility(8);
                    }
                    this.a.dispatchRemoveFinished(viewHolder);
                    this.a.LJIIJ.remove(viewHolder);
                    C1364250lUq c1364250lUq = this.a;
                    if (!c1364250lUq.isRunning()) {
                        c1364250lUq.dispatchAnimationsFinished();
                    }
                }
            }).start();
        }
        this.LIZIZ.clear();
        if (z2) {
            final ArrayList<C1364270lUs> arrayList = new ArrayList<>();
            arrayList.addAll(this.LIZLLL);
            this.LJI.add(arrayList);
            this.LIZLLL.clear();
            new Runnable() { // from class: X.0lUr
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Iterator<C1364270lUs> it2 = arrayList.iterator();
                    Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                    while (it2.hasNext()) {
                        C1364270lUs next2 = it2.next();
                        Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                        C1364270lUs c1364270lUs = next2;
                        final C1364250lUq c1364250lUq = this;
                        final RecyclerView.ViewHolder holder = c1364270lUs.LIZ;
                        int i = c1364270lUs.LIZIZ;
                        int i2 = c1364270lUs.LIZJ;
                        int i3 = c1364270lUs.LIZLLL;
                        int i4 = c1364270lUs.LJ;
                        c1364250lUq.getClass();
                        Intrinsics.checkNotNullParameter(holder, "holder");
                        final View itemView2 = holder.itemView;
                        Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                        final int i5 = i3 - i;
                        final int i6 = i4 - i2;
                        if (i5 != 0) {
                            itemView2.animate().translationX(0.0f);
                        }
                        if (i6 != 0) {
                            itemView2.animate().translationY(0.0f);
                        }
                        final ViewPropertyAnimator viewPropertyAnimatorAnimate2 = itemView2.animate();
                        c1364250lUq.LJIIIZ.add(holder);
                        viewPropertyAnimatorAnimate2.setDuration(c1364250lUq.getMoveDuration()).setListener(new AnimatorListenerAdapter() { // from class: X.0lUl
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animator) {
                                Intrinsics.checkNotNullParameter(animator, "animator");
                                c1364250lUq.dispatchMoveStarting(holder);
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animator) {
                                Intrinsics.checkNotNullParameter(animator, "animator");
                                if (i5 != 0) {
                                    itemView2.setTranslationX(0.0f);
                                }
                                if (i6 != 0) {
                                    itemView2.setTranslationY(0.0f);
                                }
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animator) {
                                Intrinsics.checkNotNullParameter(animator, "animator");
                                viewPropertyAnimatorAnimate2.setListener(null);
                                c1364250lUq.dispatchMoveFinished(holder);
                                c1364250lUq.LJIIIZ.remove(holder);
                                C1364250lUq c1364250lUq2 = c1364250lUq;
                                if (!c1364250lUq2.isRunning()) {
                                    c1364250lUq2.dispatchAnimationsFinished();
                                }
                            }
                        }).start();
                    }
                    arrayList.clear();
                    this.LJI.remove(arrayList);
                }
            }.run();
        }
        if (z3) {
            final ArrayList<C1364240lUp> arrayList2 = new ArrayList<>();
            arrayList2.addAll(this.LJ);
            this.LJII.add(arrayList2);
            this.LJ.clear();
            new Runnable() { // from class: X.0lUo
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    final View view;
                    Iterator<C1364240lUp> it2 = arrayList2.iterator();
                    Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                    while (it2.hasNext()) {
                        C1364240lUp next2 = it2.next();
                        Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                        final C1364240lUp changeInfo = next2;
                        final C1364250lUq c1364250lUq = this;
                        c1364250lUq.getClass();
                        Intrinsics.checkNotNullParameter(changeInfo, "changeInfo");
                        RecyclerView.ViewHolder viewHolder2 = changeInfo.LIZ;
                        final View view2 = null;
                        if (viewHolder2 != null) {
                            view = viewHolder2.itemView;
                        } else {
                            view = null;
                        }
                        RecyclerView.ViewHolder viewHolder3 = changeInfo.LIZIZ;
                        if (viewHolder3 != null) {
                            view2 = viewHolder3.itemView;
                        }
                        if (view != null) {
                            final ViewPropertyAnimator duration = view.animate().setDuration(c1364250lUq.getChangeDuration());
                            Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
                            c1364250lUq.LJIIJJI.add(changeInfo.LIZ);
                            duration.translationX(changeInfo.LJ - changeInfo.LIZJ);
                            duration.translationY(changeInfo.LJFF - changeInfo.LIZLLL);
                            duration.alpha(0.0f).setListener(new AnimatorListenerAdapter() { // from class: X.0lUn
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animator) {
                                    Intrinsics.checkNotNullParameter(animator, "animator");
                                    c1364250lUq.dispatchChangeStarting(changeInfo.LIZ, true);
                                }

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animator) {
                                    Intrinsics.checkNotNullParameter(animator, "animator");
                                    duration.setListener(null);
                                    if (c1364250lUq.LIZ) {
                                        view.setAlpha(1.0f);
                                        view.setTranslationX(0.0f);
                                        view.setTranslationY(0.0f);
                                    }
                                    c1364250lUq.dispatchChangeFinished(changeInfo.LIZ, true);
                                    c1364250lUq.LJIIJJI.remove(changeInfo.LIZ);
                                    C1364250lUq c1364250lUq2 = c1364250lUq;
                                    if (!c1364250lUq2.isRunning()) {
                                        c1364250lUq2.dispatchAnimationsFinished();
                                    }
                                }
                            }).start();
                        }
                        if (view2 != null) {
                            final ViewPropertyAnimator viewPropertyAnimatorAnimate2 = view2.animate();
                            c1364250lUq.LJIIJJI.add(changeInfo.LIZIZ);
                            viewPropertyAnimatorAnimate2.translationX(0.0f).translationY(0.0f).setDuration(c1364250lUq.getChangeDuration()).alpha(1.0f).setListener(new AnimatorListenerAdapter() { // from class: X.0lUm
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animator) {
                                    Intrinsics.checkNotNullParameter(animator, "animator");
                                    c1364250lUq.dispatchChangeStarting(changeInfo.LIZIZ, false);
                                }

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animator) {
                                    Intrinsics.checkNotNullParameter(animator, "animator");
                                    viewPropertyAnimatorAnimate2.setListener(null);
                                    view2.setAlpha(1.0f);
                                    view2.setTranslationX(0.0f);
                                    view2.setTranslationY(0.0f);
                                    c1364250lUq.dispatchChangeFinished(changeInfo.LIZIZ, false);
                                    c1364250lUq.LJIIJJI.remove(changeInfo.LIZIZ);
                                    C1364250lUq c1364250lUq2 = c1364250lUq;
                                    if (!c1364250lUq2.isRunning()) {
                                        c1364250lUq2.dispatchAnimationsFinished();
                                    }
                                }
                            }).start();
                        }
                    }
                    arrayList2.clear();
                    this.LJII.remove(arrayList2);
                }
            }.run();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void endAnimations() {
        for (int size = this.LIZLLL.size() - 1; -1 < size; size--) {
            C1364270lUs c1364270lUs = this.LIZLLL.get(size);
            Intrinsics.checkNotNullExpressionValue(c1364270lUs, "get(...)");
            C1364270lUs c1364270lUs2 = c1364270lUs;
            View itemView = c1364270lUs2.LIZ.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            itemView.setTranslationY(0.0f);
            itemView.setTranslationX(0.0f);
            dispatchMoveFinished(c1364270lUs2.LIZ);
            this.LIZLLL.remove(size);
        }
        for (int size2 = this.LIZIZ.size() - 1; -1 < size2; size2--) {
            RecyclerView.ViewHolder viewHolder = this.LIZIZ.get(size2);
            Intrinsics.checkNotNullExpressionValue(viewHolder, "get(...)");
            dispatchRemoveFinished(viewHolder);
            this.LIZIZ.remove(size2);
        }
        for (int size3 = this.LIZJ.size() - 1; -1 < size3; size3--) {
            RecyclerView.ViewHolder viewHolder2 = this.LIZJ.get(size3);
            Intrinsics.checkNotNullExpressionValue(viewHolder2, "get(...)");
            RecyclerView.ViewHolder viewHolder3 = viewHolder2;
            viewHolder3.itemView.setAlpha(1.0f);
            dispatchAddFinished(viewHolder3);
            this.LIZJ.remove(size3);
        }
        for (int size4 = this.LJ.size() - 1; -1 < size4; size4--) {
            C1364240lUp c1364240lUp = this.LJ.get(size4);
            Intrinsics.checkNotNullExpressionValue(c1364240lUp, "get(...)");
            C1364240lUp c1364240lUp2 = c1364240lUp;
            RecyclerView.ViewHolder viewHolder4 = c1364240lUp2.LIZ;
            if (viewHolder4 != null) {
                LIZJ(c1364240lUp2, viewHolder4);
            }
            RecyclerView.ViewHolder viewHolder5 = c1364240lUp2.LIZIZ;
            if (viewHolder5 != null) {
                LIZJ(c1364240lUp2, viewHolder5);
            }
        }
        this.LJ.clear();
        if (!isRunning()) {
            return;
        }
        for (int size5 = this.LJI.size() - 1; -1 < size5; size5--) {
            ArrayList<C1364270lUs> arrayList = this.LJI.get(size5);
            Intrinsics.checkNotNullExpressionValue(arrayList, "get(...)");
            ArrayList<C1364270lUs> arrayList2 = arrayList;
            for (int size6 = arrayList2.size() - 1; -1 < size6; size6--) {
                C1364270lUs c1364270lUs3 = arrayList2.get(size6);
                Intrinsics.checkNotNullExpressionValue(c1364270lUs3, "get(...)");
                C1364270lUs c1364270lUs4 = c1364270lUs3;
                View itemView2 = c1364270lUs4.LIZ.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                itemView2.setTranslationY(0.0f);
                itemView2.setTranslationX(0.0f);
                dispatchMoveFinished(c1364270lUs4.LIZ);
                arrayList2.remove(size6);
                if (arrayList2.isEmpty()) {
                    this.LJI.remove(arrayList2);
                }
            }
        }
        for (int size7 = this.LJFF.size() - 1; -1 < size7; size7--) {
            ArrayList<RecyclerView.ViewHolder> arrayList3 = this.LJFF.get(size7);
            Intrinsics.checkNotNullExpressionValue(arrayList3, "get(...)");
            ArrayList<RecyclerView.ViewHolder> arrayList4 = arrayList3;
            for (int size8 = arrayList4.size() - 1; -1 < size8; size8--) {
                RecyclerView.ViewHolder viewHolder6 = arrayList4.get(size8);
                Intrinsics.checkNotNullExpressionValue(viewHolder6, "get(...)");
                RecyclerView.ViewHolder viewHolder7 = viewHolder6;
                View itemView3 = viewHolder7.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView3, "itemView");
                itemView3.setAlpha(1.0f);
                dispatchAddFinished(viewHolder7);
                arrayList4.remove(size8);
                if (arrayList4.isEmpty()) {
                    this.LJFF.remove(arrayList4);
                }
            }
        }
        for (int size9 = this.LJII.size() - 1; -1 < size9; size9--) {
            ArrayList<C1364240lUp> arrayList5 = this.LJII.get(size9);
            Intrinsics.checkNotNullExpressionValue(arrayList5, "get(...)");
            ArrayList<C1364240lUp> arrayList6 = arrayList5;
            for (int size10 = arrayList6.size() - 1; -1 < size10; size10--) {
                C1364240lUp c1364240lUp3 = arrayList6.get(size10);
                Intrinsics.checkNotNullExpressionValue(c1364240lUp3, "get(...)");
                C1364240lUp c1364240lUp4 = c1364240lUp3;
                RecyclerView.ViewHolder viewHolder8 = c1364240lUp4.LIZ;
                if (viewHolder8 != null) {
                    LIZJ(c1364240lUp4, viewHolder8);
                }
                RecyclerView.ViewHolder viewHolder9 = c1364240lUp4.LIZIZ;
                if (viewHolder9 != null) {
                    LIZJ(c1364240lUp4, viewHolder9);
                }
                if (arrayList6.isEmpty()) {
                    this.LJII.remove(arrayList6);
                }
            }
        }
        LIZ(this.LJIIJ);
        LIZ(this.LJIIIZ);
        LIZ(this.LJIIIIZZ);
        LIZ(this.LJIIJJI);
        dispatchAnimationsFinished();
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateRemove(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        LIZLLL(holder);
        this.LIZIZ.add(holder);
        return true;
    }

    public final void LIZLLL(RecyclerView.ViewHolder viewHolder) {
        if (LJIIL == null) {
            LJIIL = new ValueAnimator().getInterpolator();
        }
        viewHolder.itemView.animate().setInterpolator(LJIIL);
        endAnimation(viewHolder);
    }

    public final void LIZ(List<? extends RecyclerView.ViewHolder> viewHolders) {
        Intrinsics.checkNotNullParameter(viewHolders, "viewHolders");
        int size = viewHolders.size() - 1;
        if (size < 0) {
            return;
        }
        while (true) {
            int i = size - 1;
            Object obj = ((ArrayList) viewHolders).get(size);
            Intrinsics.checkNotNull(obj);
            ((RecyclerView.ViewHolder) obj).itemView.animate().cancel();
            if (i >= 0) {
                size = i;
            } else {
                return;
            }
        }
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateAdd(RecyclerView.ViewHolder holder) {
        float f;
        Intrinsics.checkNotNullParameter(holder, "holder");
        LIZLLL(holder);
        View view = holder.itemView;
        if (((C1364400lV5) IMShareGetConvSyncExp.LIZIZ.getValue()).LIZIZ()) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        view.setAlpha(f);
        this.LIZJ.add(holder);
        return true;
    }

    public C1364250lUq(boolean z) {
        this.LIZ = z;
        setRemoveDuration(300L);
        setMoveDuration(300L);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void endAnimation(RecyclerView.ViewHolder item) {
        Intrinsics.checkNotNullParameter(item, "item");
        View itemView = item.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        itemView.animate().cancel();
        int size = this.LIZLLL.size() - 1;
        if (size >= 0) {
            while (true) {
                int i = size - 1;
                C1364270lUs c1364270lUs = this.LIZLLL.get(size);
                Intrinsics.checkNotNullExpressionValue(c1364270lUs, "get(...)");
                if (c1364270lUs.LIZ == item) {
                    itemView.setTranslationY(0.0f);
                    itemView.setTranslationX(0.0f);
                    dispatchMoveFinished(item);
                    this.LIZLLL.remove(size);
                }
                if (i < 0) {
                    break;
                } else {
                    size = i;
                }
            }
        }
        LIZIZ(item, this.LJ);
        if (this.LIZIZ.remove(item)) {
            itemView.setAlpha(1.0f);
            dispatchRemoveFinished(item);
        }
        if (this.LIZJ.remove(item)) {
            itemView.setAlpha(1.0f);
            dispatchAddFinished(item);
        }
        int size2 = this.LJII.size() - 1;
        if (size2 >= 0) {
            while (true) {
                int i2 = size2 - 1;
                ArrayList<C1364240lUp> arrayList = this.LJII.get(size2);
                Intrinsics.checkNotNullExpressionValue(arrayList, "get(...)");
                ArrayList<C1364240lUp> arrayList2 = arrayList;
                LIZIZ(item, arrayList2);
                if (arrayList2.isEmpty()) {
                    this.LJII.remove(size2);
                }
                if (i2 < 0) {
                    break;
                } else {
                    size2 = i2;
                }
            }
        }
        int size3 = this.LJI.size() - 1;
        if (size3 >= 0) {
            while (true) {
                int i3 = size3 - 1;
                ArrayList<C1364270lUs> arrayList3 = this.LJI.get(size3);
                Intrinsics.checkNotNullExpressionValue(arrayList3, "get(...)");
                ArrayList<C1364270lUs> arrayList4 = arrayList3;
                int size4 = arrayList4.size() - 1;
                if (size4 >= 0) {
                    while (true) {
                        int i4 = size4 - 1;
                        C1364270lUs c1364270lUs2 = arrayList4.get(size4);
                        Intrinsics.checkNotNullExpressionValue(c1364270lUs2, "get(...)");
                        if (c1364270lUs2.LIZ == item) {
                            itemView.setTranslationY(0.0f);
                            itemView.setTranslationX(0.0f);
                            dispatchMoveFinished(item);
                            arrayList4.remove(size4);
                            if (arrayList4.isEmpty()) {
                                this.LJI.remove(size3);
                            }
                        } else if (i4 < 0) {
                            break;
                        } else {
                            size4 = i4;
                        }
                    }
                }
                if (i3 < 0) {
                    break;
                } else {
                    size3 = i3;
                }
            }
        }
        int size5 = this.LJFF.size() - 1;
        if (size5 >= 0) {
            while (true) {
                int i5 = size5 - 1;
                ArrayList<RecyclerView.ViewHolder> arrayList5 = this.LJFF.get(size5);
                Intrinsics.checkNotNullExpressionValue(arrayList5, "get(...)");
                ArrayList<RecyclerView.ViewHolder> arrayList6 = arrayList5;
                if (arrayList6.remove(item)) {
                    itemView.setAlpha(1.0f);
                    dispatchAddFinished(item);
                    if (arrayList6.isEmpty()) {
                        this.LJFF.remove(size5);
                    }
                }
                if (i5 < 0) {
                    break;
                } else {
                    size5 = i5;
                }
            }
        }
        this.LJIIJ.remove(item);
        this.LJIIIIZZ.remove(item);
        this.LJIIJJI.remove(item);
        this.LJIIIZ.remove(item);
        if (!isRunning()) {
            dispatchAnimationsFinished();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final boolean canReuseUpdatedViewHolder(RecyclerView.ViewHolder viewHolder, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if ((!payloads.isEmpty()) || super.canReuseUpdatedViewHolder(viewHolder, payloads)) {
            return true;
        }
        return false;
    }

    public final void LIZIZ(RecyclerView.ViewHolder viewHolder, List list) {
        int size = list.size() - 1;
        if (size < 0) {
            return;
        }
        while (true) {
            int i = size - 1;
            C1364240lUp c1364240lUp = (C1364240lUp) list.get(size);
            if (LIZJ(c1364240lUp, viewHolder) && c1364240lUp.LIZ == null && c1364240lUp.LIZIZ == null) {
                list.remove(c1364240lUp);
            }
            if (i >= 0) {
                size = i;
            } else {
                return;
            }
        }
    }

    public final boolean LIZJ(C1364240lUp c1364240lUp, RecyclerView.ViewHolder viewHolder) {
        boolean z = false;
        if (c1364240lUp.LIZIZ == viewHolder) {
            c1364240lUp.LIZIZ = null;
        } else {
            if (c1364240lUp.LIZ != viewHolder) {
                return false;
            }
            c1364240lUp.LIZ = null;
            z = true;
        }
        Intrinsics.checkNotNull(viewHolder);
        viewHolder.itemView.setAlpha(1.0f);
        viewHolder.itemView.setTranslationX(0.0f);
        viewHolder.itemView.setTranslationY(0.0f);
        dispatchChangeFinished(viewHolder, z);
        return true;
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateMove(RecyclerView.ViewHolder holder, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        View itemView = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        int translationX = i + ((int) holder.itemView.getTranslationX());
        int translationY = i2 + ((int) holder.itemView.getTranslationY());
        LIZLLL(holder);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0) {
            if (i6 == 0) {
                dispatchMoveFinished(holder);
                return false;
            }
        } else {
            itemView.setTranslationX(-i5);
            if (i6 != 0) {
            }
            this.LIZLLL.add(new C1364270lUs(holder, translationX, translationY, i3, i4));
            return true;
        }
        itemView.setTranslationY(-i6);
        this.LIZLLL.add(new C1364270lUs(holder, translationX, translationY, i3, i4));
        return true;
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateChange(RecyclerView.ViewHolder oldHolder, RecyclerView.ViewHolder newHolder, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(oldHolder, "oldHolder");
        Intrinsics.checkNotNullParameter(newHolder, "newHolder");
        if (oldHolder == newHolder) {
            return animateMove(oldHolder, i, i2, i3, i4);
        }
        float translationX = oldHolder.itemView.getTranslationX();
        float translationY = oldHolder.itemView.getTranslationY();
        float alpha = oldHolder.itemView.getAlpha();
        LIZLLL(oldHolder);
        oldHolder.itemView.setTranslationX(translationX);
        oldHolder.itemView.setTranslationY(translationY);
        oldHolder.itemView.setAlpha(alpha);
        LIZLLL(newHolder);
        newHolder.itemView.setTranslationX(-((int) ((i3 - i) - translationX)));
        newHolder.itemView.setTranslationY(-((int) ((i4 - i2) - translationY)));
        newHolder.itemView.setAlpha(0.0f);
        this.LJ.add(new C1364240lUp(oldHolder, newHolder, i, i2, i3, i4));
        return true;
    }
}
