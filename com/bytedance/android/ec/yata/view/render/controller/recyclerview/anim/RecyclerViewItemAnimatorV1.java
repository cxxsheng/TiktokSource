package com.bytedance.android.ec.yata.view.render.controller.recyclerview.anim;

import X.C0E5Z;
import X.C0E77;
import X.C1829490xbE;
import X.C1829600xbP;
import X.C1829610xbQ;
import X.C1829620xbR;
import X.InterfaceC1829780xbh;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.common.error.YataErrorManager;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import com.bytedance.android.ec.yata.view.render.controller.recyclerview.anim.RecyclerViewItemAnimatorV1;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS147S0110000_36;
import kotlin.jvm.internal.ALambdaS55S0010000_4;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.ALambdaS93S0210000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class RecyclerViewItemAnimatorV1 extends SimpleItemAnimator {
    public TimeInterpolator LIZ;
    public final ArrayList<RecyclerView.ViewHolder> LIZIZ = new ArrayList<>();
    public final ArrayList<RecyclerView.ViewHolder> LIZJ = new ArrayList<>();
    public final ArrayList<C1829610xbQ> LIZLLL = new ArrayList<>();
    public final ArrayList<C1829490xbE> LJ = new ArrayList<>();
    public final ArrayList<ArrayList<RecyclerView.ViewHolder>> LJFF = new ArrayList<>();
    public final ArrayList<ArrayList<C1829610xbQ>> LJI = new ArrayList<>();
    public final ArrayList<ArrayList<C1829490xbE>> LJII = new ArrayList<>();
    public final ArrayList<RecyclerView.ViewHolder> LJIIIIZZ = new ArrayList<>();
    public final ArrayList<RecyclerView.ViewHolder> LJIIIZ = new ArrayList<>();
    public final ArrayList<RecyclerView.ViewHolder> LJIIJ = new ArrayList<>();
    public final ArrayList<RecyclerView.ViewHolder> LJIIJJI = new ArrayList<>();
    public final YaTaInstance LJIIL;

    public final void LIZIZ() {
        if (!isRunning()) {
            YaTaLog.INSTANCE.d("RecyclerViewItemAnimatorV1", AFLambdaS334S0000000_36.get$arr$(15));
            dispatchAnimationsFinished();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final boolean isRunning() {
        if ((!this.LIZJ.isEmpty()) || (!this.LJ.isEmpty()) || (!this.LIZLLL.isEmpty()) || (!this.LIZIZ.isEmpty()) || (!this.LJIIIZ.isEmpty()) || (!this.LJIIJ.isEmpty()) || (!this.LJIIIIZZ.isEmpty()) || (!this.LJIIJJI.isEmpty()) || (!this.LJI.isEmpty()) || (!this.LJFF.isEmpty()) || (!this.LJII.isEmpty())) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void endAnimations() {
        int size = this.LIZLLL.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            C1829610xbQ c1829610xbQ = this.LIZLLL.get(size);
            Intrinsics.checkExpressionValueIsNotNull(c1829610xbQ, "mPendingMoves[i]");
            C1829610xbQ c1829610xbQ2 = c1829610xbQ;
            View view = c1829610xbQ2.LIZ.itemView;
            Intrinsics.checkExpressionValueIsNotNull(view, "item.holder.itemView");
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            dispatchMoveFinished(c1829610xbQ2.LIZ);
            this.LIZLLL.remove(size);
        }
        int size2 = this.LIZIZ.size();
        while (true) {
            size2--;
            if (size2 < 0) {
                break;
            }
            RecyclerView.ViewHolder viewHolder = this.LIZIZ.get(size2);
            Intrinsics.checkExpressionValueIsNotNull(viewHolder, "mPendingRemovals[i]");
            dispatchRemoveFinished(viewHolder);
            this.LIZIZ.remove(size2);
        }
        int size3 = this.LIZJ.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            RecyclerView.ViewHolder viewHolder2 = this.LIZJ.get(size3);
            Intrinsics.checkExpressionValueIsNotNull(viewHolder2, "mPendingAdditions[i]");
            RecyclerView.ViewHolder viewHolder3 = viewHolder2;
            View view2 = viewHolder3.itemView;
            Intrinsics.checkExpressionValueIsNotNull(view2, "item.itemView");
            view2.setAlpha(1.0f);
            dispatchAddFinished(viewHolder3);
            this.LIZJ.remove(size3);
        }
        int size4 = this.LJ.size();
        while (true) {
            size4--;
            if (size4 < 0) {
                break;
            }
            C1829490xbE c1829490xbE = this.LJ.get(size4);
            Intrinsics.checkExpressionValueIsNotNull(c1829490xbE, "mPendingChanges[i]");
            C1829490xbE c1829490xbE2 = c1829490xbE;
            RecyclerView.ViewHolder viewHolder4 = c1829490xbE2.LJ;
            if (viewHolder4 != null) {
                LIZLLL(c1829490xbE2, viewHolder4);
            }
            RecyclerView.ViewHolder viewHolder5 = c1829490xbE2.LJFF;
            if (viewHolder5 != null) {
                LIZLLL(c1829490xbE2, viewHolder5);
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
            ArrayList<C1829610xbQ> arrayList = this.LJI.get(size5);
            Intrinsics.checkExpressionValueIsNotNull(arrayList, "mMovesList[i]");
            ArrayList<C1829610xbQ> arrayList2 = arrayList;
            int size6 = arrayList2.size();
            while (true) {
                size6--;
                if (size6 >= 0) {
                    C1829610xbQ c1829610xbQ3 = arrayList2.get(size6);
                    Intrinsics.checkExpressionValueIsNotNull(c1829610xbQ3, "moves[j]");
                    C1829610xbQ c1829610xbQ4 = c1829610xbQ3;
                    View view3 = c1829610xbQ4.LIZ.itemView;
                    Intrinsics.checkExpressionValueIsNotNull(view3, "item.itemView");
                    view3.setTranslationY(0.0f);
                    view3.setTranslationX(0.0f);
                    dispatchMoveFinished(c1829610xbQ4.LIZ);
                    arrayList2.remove(size6);
                    if (arrayList2.isEmpty()) {
                        this.LJI.remove(arrayList2);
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
            ArrayList<RecyclerView.ViewHolder> arrayList3 = this.LJFF.get(size7);
            Intrinsics.checkExpressionValueIsNotNull(arrayList3, "mAdditionsList[i]");
            ArrayList<RecyclerView.ViewHolder> arrayList4 = arrayList3;
            int size8 = arrayList4.size();
            while (true) {
                size8--;
                if (size8 >= 0) {
                    RecyclerView.ViewHolder viewHolder6 = arrayList4.get(size8);
                    Intrinsics.checkExpressionValueIsNotNull(viewHolder6, "additions[j]");
                    RecyclerView.ViewHolder viewHolder7 = viewHolder6;
                    View view4 = viewHolder7.itemView;
                    Intrinsics.checkExpressionValueIsNotNull(view4, "item.itemView");
                    view4.setAlpha(1.0f);
                    dispatchAddFinished(viewHolder7);
                    arrayList4.remove(size8);
                    if (arrayList4.isEmpty()) {
                        this.LJFF.remove(arrayList4);
                    }
                }
            }
        }
        int size9 = this.LJII.size();
        while (true) {
            size9--;
            if (size9 >= 0) {
                ArrayList<C1829490xbE> arrayList5 = this.LJII.get(size9);
                Intrinsics.checkExpressionValueIsNotNull(arrayList5, "mChangesList[i]");
                ArrayList<C1829490xbE> arrayList6 = arrayList5;
                int size10 = arrayList6.size();
                while (true) {
                    size10--;
                    if (size10 >= 0) {
                        C1829490xbE c1829490xbE3 = arrayList6.get(size10);
                        Intrinsics.checkExpressionValueIsNotNull(c1829490xbE3, "changes[j]");
                        C1829490xbE c1829490xbE4 = c1829490xbE3;
                        RecyclerView.ViewHolder viewHolder8 = c1829490xbE4.LJ;
                        if (viewHolder8 != null) {
                            LIZLLL(c1829490xbE4, viewHolder8);
                        }
                        RecyclerView.ViewHolder viewHolder9 = c1829490xbE4.LJFF;
                        if (viewHolder9 != null) {
                            LIZLLL(c1829490xbE4, viewHolder9);
                        }
                        if (arrayList6.isEmpty()) {
                            this.LJII.remove(arrayList6);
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
        YaTaLog.INSTANCE.d("RecyclerViewItemAnimatorV1", AFLambdaS334S0000000_36.get$arr$(16));
        final boolean z = true;
        boolean z2 = !this.LIZIZ.isEmpty();
        boolean z3 = !this.LIZLLL.isEmpty();
        boolean z4 = !this.LJ.isEmpty();
        boolean z5 = !this.LIZJ.isEmpty();
        if (!z2 && !z3 && !z5 && !z4) {
            return;
        }
        Iterator<RecyclerView.ViewHolder> it = this.LIZIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                RecyclerView.ViewHolder next = it.next();
                if (LJFF(next)) {
                    View view = next.itemView;
                    Intrinsics.checkExpressionValueIsNotNull(view, "holder.itemView");
                    if (view.getHeight() > 0) {
                        break;
                    }
                }
            } else {
                Iterator<RecyclerView.ViewHolder> it2 = this.LIZJ.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        RecyclerView.ViewHolder next2 = it2.next();
                        if (LJ(next2)) {
                            View view2 = next2.itemView;
                            Intrinsics.checkExpressionValueIsNotNull(view2, "holder.itemView");
                            if (view2.getHeight() > 0) {
                                break;
                            }
                        }
                    } else {
                        z = false;
                        break;
                    }
                }
            }
        }
        YaTaLog.INSTANCE.d("RecyclerViewItemAnimatorV1", new ALambdaS55S0010000_4(z, 2));
        Iterator<RecyclerView.ViewHolder> it3 = this.LIZIZ.iterator();
        while (it3.hasNext()) {
            final RecyclerView.ViewHolder next3 = it3.next();
            final View view3 = next3.itemView;
            Intrinsics.checkExpressionValueIsNotNull(view3, "holder.itemView");
            final ViewPropertyAnimator viewPropertyAnimatorAnimate = view3.animate();
            this.LJIIJ.add(next3);
            boolean zLJFF = LJFF(next3);
            if (!zLJFF) {
                view3.setAlpha(0.0f);
            }
            YaTaLog.INSTANCE.d("RecyclerViewItemAnimatorV1", new ALambdaS93S0210000_36(this, zLJFF, next3, 2));
            viewPropertyAnimatorAnimate.setDuration(getRemoveDuration()).alpha(0.0f).setListener(new AnimatorListenerAdapter() { // from class: X.0xbU
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    this.dispatchRemoveStarting(next3);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    viewPropertyAnimatorAnimate.setListener(null);
                    view3.setAlpha(1.0f);
                    try {
                        this.dispatchRemoveFinished(next3);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.e.y.v.ren.con2.rec8.ani2.RecyclerViewItemAnimatorV1$animateRemoveImpl$2", "onAnimationEnd", "java/lang/Exception", ProfileManager.VERSION);
                        YataErrorManager yataErrorManagerLIZLLL = this.LJIIL.LIZLLL();
                        C363660E7l c363660E7lLJIIIZ = C363640E7j.LJIIIZ();
                        c363660E7lLJIIIZ.LIZ("animateRemoveImpl_crash");
                        c363660E7lLJIIIZ.LJ(e);
                        c363660E7lLJIIIZ.LJIIIZ = true;
                        c363660E7lLJIIIZ.LJIIJ = "animateRemoveImpl Crash";
                        yataErrorManagerLIZLLL.LIZIZ(c363660E7lLJIIIZ);
                    }
                    this.LJIIJ.remove(next3);
                    this.LIZIZ();
                }
            });
        }
        this.LIZIZ.clear();
        if (z3) {
            final ArrayList<C1829610xbQ> arrayList = new ArrayList<>();
            arrayList.addAll(this.LIZLLL);
            this.LJI.add(arrayList);
            this.LIZLLL.clear();
            new Runnable() { // from class: X.0xbO
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Iterator it4 = arrayList.iterator();
                    while (it4.hasNext()) {
                        C1829610xbQ c1829610xbQ = (C1829610xbQ) it4.next();
                        final RecyclerViewItemAnimatorV1 recyclerViewItemAnimatorV1 = this.a;
                        boolean z6 = z;
                        final RecyclerView.ViewHolder viewHolder = c1829610xbQ.LIZ;
                        int i = c1829610xbQ.LIZIZ;
                        int i2 = c1829610xbQ.LIZJ;
                        int i3 = c1829610xbQ.LIZLLL;
                        int i4 = c1829610xbQ.LJ;
                        recyclerViewItemAnimatorV1.getClass();
                        YaTaLog.INSTANCE.d("RecyclerViewItemAnimatorV1", new ALambdaS93S0210000_36(recyclerViewItemAnimatorV1, z6, viewHolder, 1));
                        final View view4 = viewHolder.itemView;
                        Intrinsics.checkExpressionValueIsNotNull(view4, "holder.itemView");
                        final int i5 = i3 - i;
                        final int i6 = i4 - i2;
                        if (i5 != 0) {
                            if (!z6) {
                                view4.setTranslationX(0.0f);
                            }
                            view4.animate().translationX(0.0f);
                        }
                        if (i6 != 0) {
                            if (!z6) {
                                view4.setTranslationY(0.0f);
                            }
                            view4.animate().translationY(0.0f);
                        }
                        final ViewPropertyAnimator viewPropertyAnimatorAnimate2 = view4.animate();
                        recyclerViewItemAnimatorV1.LJIIIZ.add(viewHolder);
                        viewPropertyAnimatorAnimate2.setDuration(recyclerViewItemAnimatorV1.getMoveDuration()).setListener(new AnimatorListenerAdapter() { // from class: X.0xbT
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animator) {
                                recyclerViewItemAnimatorV1.dispatchMoveStarting(viewHolder);
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animator) {
                                if (i5 != 0) {
                                    view4.setTranslationX(0.0f);
                                }
                                if (i6 != 0) {
                                    view4.setTranslationY(0.0f);
                                }
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animator) {
                                viewPropertyAnimatorAnimate2.setListener(null);
                                try {
                                    recyclerViewItemAnimatorV1.dispatchMoveFinished(viewHolder);
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.e.y.v.ren.con2.rec8.ani2.RecyclerViewItemAnimatorV1$animateMoveImpl$2", "onAnimationEnd", "java/lang/Exception", ProfileManager.VERSION);
                                    YataErrorManager yataErrorManagerLIZLLL = recyclerViewItemAnimatorV1.LJIIL.LIZLLL();
                                    C363660E7l c363660E7lLJIIIZ = C363640E7j.LJIIIZ();
                                    c363660E7lLJIIIZ.LIZ("animateMoveImpl_crash");
                                    c363660E7lLJIIIZ.LJ(e);
                                    c363660E7lLJIIIZ.LJIIIZ = true;
                                    c363660E7lLJIIIZ.LJIIJ = "animateMoveImpl Crash";
                                    yataErrorManagerLIZLLL.LIZIZ(c363660E7lLJIIIZ);
                                }
                                recyclerViewItemAnimatorV1.LJIIIZ.remove(viewHolder);
                                recyclerViewItemAnimatorV1.LIZIZ();
                            }
                        }).start();
                    }
                    arrayList.clear();
                    this.a.LJI.remove(arrayList);
                }
            }.run();
        }
        if (z4) {
            final ArrayList<C1829490xbE> arrayList2 = new ArrayList<>();
            arrayList2.addAll(this.LJ);
            this.LJII.add(arrayList2);
            this.LJ.clear();
            new Runnable() { // from class: X.0xbH
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    final View view4;
                    Iterator it4 = arrayList2.iterator();
                    while (it4.hasNext()) {
                        final C1829490xbE c1829490xbE = (C1829490xbE) it4.next();
                        final RecyclerViewItemAnimatorV1 recyclerViewItemAnimatorV1 = this.a;
                        boolean z6 = z;
                        recyclerViewItemAnimatorV1.getClass();
                        YaTaLog.INSTANCE.d("RecyclerViewItemAnimatorV1", new ALambdaS147S0110000_36(z6, c1829490xbE, 0));
                        RecyclerView.ViewHolder viewHolder = c1829490xbE.LJ;
                        final View view5 = null;
                        if (viewHolder != null) {
                            view5 = viewHolder.itemView;
                        }
                        if (view5 != null) {
                            recyclerViewItemAnimatorV1.LJIIJJI.add(viewHolder);
                            final ViewPropertyAnimator viewPropertyAnimatorAnimate2 = view5.animate();
                            viewPropertyAnimatorAnimate2.alpha(0.0f).setDuration(recyclerViewItemAnimatorV1.getChangeDuration()).setListener(new AnimatorListenerAdapter() { // from class: X.0xbS
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animator) {
                                    recyclerViewItemAnimatorV1.dispatchChangeStarting(c1829490xbE.LJ, true);
                                }

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animator) {
                                    viewPropertyAnimatorAnimate2.setListener(null);
                                    view5.setAlpha(1.0f);
                                    view5.setTranslationX(0.0f);
                                    view5.setTranslationY(0.0f);
                                    try {
                                        recyclerViewItemAnimatorV1.dispatchChangeFinished(c1829490xbE.LJ, true);
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.b.a.e.y.v.ren.con2.rec8.ani2.RecyclerViewItemAnimatorV1$animateChangeImpl$2", "onAnimationEnd", "java/lang/Exception", ProfileManager.VERSION);
                                        YataErrorManager yataErrorManagerLIZLLL = recyclerViewItemAnimatorV1.LJIIL.LIZLLL();
                                        C363660E7l c363660E7lLJIIIZ = C363640E7j.LJIIIZ();
                                        c363660E7lLJIIIZ.LIZ("animateChangeImpl");
                                        c363660E7lLJIIIZ.LJ(e);
                                        c363660E7lLJIIIZ.LJIIIZ = true;
                                        c363660E7lLJIIIZ.LJIIJ = "animateChangeImpl Crash";
                                        yataErrorManagerLIZLLL.LIZIZ(c363660E7lLJIIIZ);
                                    }
                                    recyclerViewItemAnimatorV1.LJIIJJI.remove(c1829490xbE.LJ);
                                    recyclerViewItemAnimatorV1.LIZIZ();
                                }
                            }).start();
                        }
                        RecyclerView.ViewHolder viewHolder2 = c1829490xbE.LJFF;
                        if (viewHolder2 != null && (view4 = viewHolder2.itemView) != null) {
                            if (!z6) {
                                view4.setTranslationX(0.0f);
                                view4.setTranslationY(0.0f);
                            }
                            recyclerViewItemAnimatorV1.LJIIJJI.add(c1829490xbE.LJFF);
                            final ViewPropertyAnimator viewPropertyAnimatorAnimate3 = view4.animate();
                            viewPropertyAnimatorAnimate3.translationX(0.0f).translationY(0.0f).setDuration(recyclerViewItemAnimatorV1.getChangeDuration()).setListener(new AnimatorListenerAdapter() { // from class: X.0xbF
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animator) {
                                    recyclerViewItemAnimatorV1.dispatchChangeStarting(c1829490xbE.LJFF, false);
                                }

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animator) {
                                    viewPropertyAnimatorAnimate3.setListener(null);
                                    view4.setTranslationX(0.0f);
                                    view4.setTranslationY(0.0f);
                                    recyclerViewItemAnimatorV1.dispatchChangeFinished(c1829490xbE.LJFF, false);
                                    recyclerViewItemAnimatorV1.LJIIJJI.remove(c1829490xbE.LJFF);
                                    recyclerViewItemAnimatorV1.LIZIZ();
                                }
                            }).start();
                        }
                    }
                    arrayList2.clear();
                    this.a.LJII.remove(arrayList2);
                }
            }.run();
        }
        if (z5) {
            ArrayList<RecyclerView.ViewHolder> arrayList3 = new ArrayList<>();
            arrayList3.addAll(this.LIZJ);
            this.LJFF.add(arrayList3);
            this.LIZJ.clear();
            Iterator<RecyclerView.ViewHolder> it4 = arrayList3.iterator();
            while (it4.hasNext()) {
                final RecyclerView.ViewHolder next4 = it4.next();
                final View view4 = next4.itemView;
                Intrinsics.checkExpressionValueIsNotNull(view4, "holder.itemView");
                final ViewPropertyAnimator viewPropertyAnimatorAnimate2 = view4.animate();
                this.LJIIIIZZ.add(next4);
                boolean zLJ = LJ(next4);
                if (!zLJ) {
                    view4.setAlpha(1.0f);
                }
                YaTaLog.INSTANCE.d("RecyclerViewItemAnimatorV1", new ALambdaS93S0210000_36(this, zLJ, next4, 0));
                viewPropertyAnimatorAnimate2.alpha(1.0f).setDuration(getAddDuration()).setListener(new AnimatorListenerAdapter() { // from class: X.0xbG
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                        view4.setAlpha(1.0f);
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        this.dispatchAddStarting(next4);
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        viewPropertyAnimatorAnimate2.setListener(null);
                        this.dispatchAddFinished(next4);
                        this.LJIIIIZZ.remove(next4);
                        this.LIZIZ();
                    }
                }).start();
            }
            arrayList3.clear();
            this.LJFF.remove(arrayList3);
        }
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateRemove(RecyclerView.ViewHolder viewHolder) {
        YaTaLog.INSTANCE.d("RecyclerViewItemAnimatorV1", new ALambdaS561S0200000_36(this, viewHolder, 8));
        LJII(viewHolder);
        this.LIZIZ.add(viewHolder);
        return true;
    }

    public final void LIZ(List<? extends RecyclerView.ViewHolder> list) {
        int size = list.size();
        while (true) {
            size--;
            if (size >= 0) {
                Object obj = ((ArrayList) list).get(size);
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                ((RecyclerView.ViewHolder) obj).itemView.animate().cancel();
            } else {
                return;
            }
        }
    }

    public final boolean LJ(RecyclerView.ViewHolder viewHolder) {
        C0E5Z c0e5zLJIILJJIL;
        if (!(viewHolder instanceof C1829620xbR)) {
            viewHolder = null;
        }
        C1829620xbR c1829620xbR = (C1829620xbR) viewHolder;
        if (c1829620xbR != null) {
            InterfaceC1829780xbh interfaceC1829780xbh = c1829620xbR.a;
            if (interfaceC1829780xbh == null) {
                Intrinsics.throwUninitializedPropertyAccessException("innerHolder");
                return false;
            }
            C0E77 c0e77LIZJ = interfaceC1829780xbh.LIZJ();
            if (c0e77LIZJ == null || (c0e5zLJIILJJIL = c0e77LIZJ.LJIILJJIL()) == null || !c0e5zLJIILJJIL.LJIIJJI(this.LJIIL)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final boolean LJFF(RecyclerView.ViewHolder viewHolder) {
        C0E5Z c0e5zLJIILJJIL;
        if (!(viewHolder instanceof C1829620xbR)) {
            viewHolder = null;
        }
        C1829620xbR c1829620xbR = (C1829620xbR) viewHolder;
        if (c1829620xbR != null) {
            InterfaceC1829780xbh interfaceC1829780xbh = c1829620xbR.a;
            if (interfaceC1829780xbh == null) {
                Intrinsics.throwUninitializedPropertyAccessException("innerHolder");
                return false;
            }
            C0E77 c0e77LIZJ = interfaceC1829780xbh.LIZJ();
            if (c0e77LIZJ == null || (c0e5zLJIILJJIL = c0e77LIZJ.LJIILJJIL()) == null || !c0e5zLJIILJJIL.LJIILJJIL(this.LJIIL)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final void LJII(RecyclerView.ViewHolder viewHolder) {
        if (this.LIZ == null) {
            this.LIZ = new ValueAnimator().getInterpolator();
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate = viewHolder.itemView.animate();
        Intrinsics.checkExpressionValueIsNotNull(viewPropertyAnimatorAnimate, "holder.itemView.animate()");
        viewPropertyAnimatorAnimate.setInterpolator(this.LIZ);
        endAnimation(viewHolder);
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateAdd(RecyclerView.ViewHolder viewHolder) {
        YaTaLog.INSTANCE.d("RecyclerViewItemAnimatorV1", new ALambdaS561S0200000_36(this, viewHolder, 6));
        LJII(viewHolder);
        View view = viewHolder.itemView;
        Intrinsics.checkExpressionValueIsNotNull(view, "holder.itemView");
        view.setAlpha(0.0f);
        this.LIZJ.add(viewHolder);
        return true;
    }

    public RecyclerViewItemAnimatorV1(YaTaInstance yaTaInstance) {
        this.LJIIL = yaTaInstance;
        setAddDuration(200L);
        setRemoveDuration(200L);
        setChangeDuration(200L);
        setMoveDuration(200L);
    }

    public static String LJI(View view) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ViewInfo(h=");
        sb.append(view.getHeight());
        sb.append(") (x=");
        sb.append(view.getX());
        sb.append(", y=");
        sb.append(view.getY());
        sb.append(")  (tx=");
        sb.append(view.getTranslationX());
        sb.append(", ty=");
        sb.append(view.getTranslationY());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void endAnimation(RecyclerView.ViewHolder viewHolder) {
        View view = viewHolder.itemView;
        Intrinsics.checkExpressionValueIsNotNull(view, "item.itemView");
        view.animate().cancel();
        int size = this.LIZLLL.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            C1829610xbQ c1829610xbQ = this.LIZLLL.get(size);
            Intrinsics.checkExpressionValueIsNotNull(c1829610xbQ, "mPendingMoves[i]");
            if (c1829610xbQ.LIZ == viewHolder) {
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
        int size2 = this.LJII.size();
        while (true) {
            size2--;
            if (size2 < 0) {
                break;
            }
            ArrayList<C1829490xbE> arrayList = this.LJII.get(size2);
            Intrinsics.checkExpressionValueIsNotNull(arrayList, "mChangesList[i]");
            ArrayList<C1829490xbE> arrayList2 = arrayList;
            LIZJ(viewHolder, arrayList2);
            if (arrayList2.isEmpty()) {
                this.LJII.remove(size2);
            }
        }
        int size3 = this.LJI.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            ArrayList<C1829610xbQ> arrayList3 = this.LJI.get(size3);
            Intrinsics.checkExpressionValueIsNotNull(arrayList3, "mMovesList[i]");
            ArrayList<C1829610xbQ> arrayList4 = arrayList3;
            int size4 = arrayList4.size();
            while (true) {
                size4--;
                if (size4 >= 0) {
                    C1829610xbQ c1829610xbQ2 = arrayList4.get(size4);
                    Intrinsics.checkExpressionValueIsNotNull(c1829610xbQ2, "moves[j]");
                    if (c1829610xbQ2.LIZ == viewHolder) {
                        view.setTranslationY(0.0f);
                        view.setTranslationX(0.0f);
                        dispatchMoveFinished(viewHolder);
                        arrayList4.remove(size4);
                        if (arrayList4.isEmpty()) {
                            this.LJI.remove(size3);
                        }
                    }
                }
            }
        }
        int size5 = this.LJFF.size();
        while (true) {
            size5--;
            if (size5 >= 0) {
                ArrayList<RecyclerView.ViewHolder> arrayList5 = this.LJFF.get(size5);
                Intrinsics.checkExpressionValueIsNotNull(arrayList5, "mAdditionsList[i]");
                ArrayList<RecyclerView.ViewHolder> arrayList6 = arrayList5;
                if (arrayList6.remove(viewHolder)) {
                    view.setAlpha(1.0f);
                    dispatchAddFinished(viewHolder);
                    if (arrayList6.isEmpty()) {
                        this.LJFF.remove(size5);
                    }
                }
            } else {
                this.LJIIJ.remove(viewHolder);
                this.LJIIIIZZ.remove(viewHolder);
                this.LJIIJJI.remove(viewHolder);
                this.LJIIIZ.remove(viewHolder);
                LIZIZ();
                return;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final boolean canReuseUpdatedViewHolder(RecyclerView.ViewHolder viewHolder, List<? extends Object> list) {
        if ((!list.isEmpty()) || super.canReuseUpdatedViewHolder(viewHolder, list)) {
            return true;
        }
        return false;
    }

    public final void LIZJ(RecyclerView.ViewHolder viewHolder, List list) {
        int size = list.size();
        while (true) {
            size--;
            if (size >= 0) {
                C1829490xbE c1829490xbE = (C1829490xbE) list.get(size);
                if (LIZLLL(c1829490xbE, viewHolder) && c1829490xbE.LJ == null && c1829490xbE.LJFF == null) {
                    list.remove(c1829490xbE);
                }
            } else {
                return;
            }
        }
    }

    public final boolean LIZLLL(C1829490xbE c1829490xbE, RecyclerView.ViewHolder viewHolder) {
        boolean z = false;
        if (c1829490xbE.LJFF == viewHolder) {
            c1829490xbE.LJFF = null;
        } else {
            if (c1829490xbE.LJ != viewHolder) {
                return false;
            }
            c1829490xbE.LJ = null;
            z = true;
        }
        if (viewHolder == null) {
            Intrinsics.throwNpe();
        }
        View view = viewHolder.itemView;
        Intrinsics.checkExpressionValueIsNotNull(view, "item!!.itemView");
        view.setAlpha(1.0f);
        View view2 = viewHolder.itemView;
        Intrinsics.checkExpressionValueIsNotNull(view2, "item.itemView");
        view2.setTranslationX(0.0f);
        View view3 = viewHolder.itemView;
        Intrinsics.checkExpressionValueIsNotNull(view3, "item.itemView");
        view3.setTranslationY(0.0f);
        dispatchChangeFinished(viewHolder, z);
        return true;
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateMove(RecyclerView.ViewHolder viewHolder, int i, int i2, int i3, int i4) {
        View view = viewHolder.itemView;
        Intrinsics.checkExpressionValueIsNotNull(view, "holder.itemView");
        View view2 = viewHolder.itemView;
        Intrinsics.checkExpressionValueIsNotNull(view2, "holder.itemView");
        int translationX = i + ((int) view2.getTranslationX());
        View view3 = viewHolder.itemView;
        Intrinsics.checkExpressionValueIsNotNull(view3, "holder.itemView");
        int translationY = i2 + ((int) view3.getTranslationY());
        LJII(viewHolder);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0) {
            if (i6 == 0) {
                dispatchMoveFinished(viewHolder);
                return false;
            }
        } else {
            view.setTranslationX(-i5);
            if (i6 != 0) {
            }
            this.LIZLLL.add(new C1829610xbQ(viewHolder, translationX, translationY, i3, i4));
            YaTaLog.INSTANCE.d("RecyclerViewItemAnimatorV1", new ALambdaS561S0200000_36(this, viewHolder, 7));
            return true;
        }
        view.setTranslationY(-i6);
        this.LIZLLL.add(new C1829610xbQ(viewHolder, translationX, translationY, i3, i4));
        YaTaLog.INSTANCE.d("RecyclerViewItemAnimatorV1", new ALambdaS561S0200000_36(this, viewHolder, 7));
        return true;
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateChange(final RecyclerView.ViewHolder viewHolder, final RecyclerView.ViewHolder viewHolder2, int i, final int i2, int i3, final int i4) {
        if (viewHolder == viewHolder2) {
            return animateMove(viewHolder, i, i2, i3, i4);
        }
        View view = viewHolder.itemView;
        Intrinsics.checkExpressionValueIsNotNull(view, "oldHolder.itemView");
        float translationX = view.getTranslationX();
        View view2 = viewHolder.itemView;
        Intrinsics.checkExpressionValueIsNotNull(view2, "oldHolder.itemView");
        final float translationY = view2.getTranslationY();
        int i5 = (int) ((i3 - i) - translationX);
        final int i6 = (int) ((i4 - i2) - translationY);
        LJII(viewHolder);
        View view3 = viewHolder.itemView;
        Intrinsics.checkExpressionValueIsNotNull(view3, "oldHolder.itemView");
        view3.setAlpha(0.0f);
        if (viewHolder2 != null) {
            LJII(viewHolder2);
            View view4 = viewHolder2.itemView;
            Intrinsics.checkExpressionValueIsNotNull(view4, "newHolder.itemView");
            view4.setTranslationX(-i5);
            View view5 = viewHolder2.itemView;
            Intrinsics.checkExpressionValueIsNotNull(view5, "newHolder.itemView");
            view5.setTranslationY(-i6);
            View view6 = viewHolder2.itemView;
            Intrinsics.checkExpressionValueIsNotNull(view6, "newHolder.itemView");
            view6.setAlpha(1.0f);
        }
        YaTaLog.INSTANCE.d("RecyclerViewItemAnimatorV1", new Function0<String>() { // from class: com.bytedance.android.ec.yata.view.render.controller.recyclerview.anim.RecyclerViewItemAnimatorV1.animateChange.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                String strLIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("添加Change任务    old:");
                sb.append(C1829600xbP.LIZIZ(viewHolder));
                sb.append("   new:");
                RecyclerView.ViewHolder viewHolder3 = viewHolder2;
                if (viewHolder3 != null) {
                    strLIZIZ = C1829600xbP.LIZIZ(viewHolder3);
                } else {
                    strLIZIZ = null;
                }
                sb.append(strLIZIZ);
                sb.append("  ");
                sb.append("top(");
                sb.append(i2);
                sb.append("->");
                sb.append(i4);
                sb.append(")  ");
                sb.append("prevTranslationY=");
                sb.append(translationY);
                sb.append("  ");
                sb.append("deltaY=");
                sb.append(i6);
                return StringBuilderCache.release(sb);
            }
        });
        this.LJ.add(new C1829490xbE(viewHolder, viewHolder2, i, i2, i3, i4));
        return true;
    }
}
