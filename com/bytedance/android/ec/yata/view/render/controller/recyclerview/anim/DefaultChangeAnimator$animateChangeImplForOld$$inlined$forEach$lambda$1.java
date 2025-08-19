package com.bytedance.android.ec.yata.view.render.controller.recyclerview.anim;

import X.C1829680xbX;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.ALambdaS867S0100000_36;

/* loaded from: classes31.dex */
public final class DefaultChangeAnimator$animateChangeImplForOld$$inlined$forEach$lambda$1 extends AnimatorListenerAdapter {
    public DelegateAnimatorListener _d_p;
    public final /* synthetic */ RecyclerView.ViewHolder a;
    public final /* synthetic */ ViewPropertyAnimator b;
    public final /* synthetic */ C1829680xbX c;

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        YaTaLog.INSTANCE.d("RecyclerViewItemAnimator-Main", new ALambdaS867S0100000_36(this, 17));
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        YaTaLog.INSTANCE.d("RecyclerViewItemAnimator-Main", new ALambdaS867S0100000_36(this, 16));
        this.c.LJI.dispatchChangeStarting(this.a, true);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.b.setListener(null);
        C1829680xbX c1829680xbX = this.c;
        RecyclerView.ViewHolder viewHolder = this.a;
        c1829680xbX.getClass();
        C1829680xbX.LJFF(viewHolder);
        this.c.LJFF.remove(this.a);
        this.c.LJI.dispatchChangeFinished(this.a, true);
        this.c.LJI.LJ();
        YaTaLog.INSTANCE.d("RecyclerViewItemAnimator-Main", new ALambdaS867S0100000_36(this, 18));
    }

    public DefaultChangeAnimator$animateChangeImplForOld$$inlined$forEach$lambda$1(RecyclerView.ViewHolder viewHolder, ViewPropertyAnimator viewPropertyAnimator, C1829680xbX c1829680xbX) {
        this.a = viewHolder;
        this.b = viewPropertyAnimator;
        this.c = c1829680xbX;
    }
}
