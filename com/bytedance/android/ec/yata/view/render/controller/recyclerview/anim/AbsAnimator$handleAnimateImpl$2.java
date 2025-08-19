package com.bytedance.android.ec.yata.view.render.controller.recyclerview.anim;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.ALambdaS867S0100000_36;

/* loaded from: classes31.dex */
public final class AbsAnimator$handleAnimateImpl$2 extends AnimatorListenerAdapter {
    public DelegateAnimatorListener _d_p;
    public final /* synthetic */ AbsAnimator a;
    public final /* synthetic */ RecyclerView.ViewHolder b;
    public final /* synthetic */ ViewPropertyAnimator c;

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        YaTaLog.INSTANCE.d("RecyclerViewItemAnimator-AbsAnimator", new ALambdaS867S0100000_36(this, 9));
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.a.LIZLLL.dispatchAddStarting(this.b);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        YaTaLog.INSTANCE.d("RecyclerViewItemAnimator-AbsAnimator", new ALambdaS867S0100000_36(this, 10));
        this.c.setListener(null);
        this.a.LJII(this.b);
        this.a.LIZIZ.remove(this.b);
        this.a.LIZIZ(this.b);
        this.a.LIZLLL.LJ();
    }

    public AbsAnimator$handleAnimateImpl$2(AbsAnimator absAnimator, RecyclerView.ViewHolder viewHolder, ViewPropertyAnimator viewPropertyAnimator) {
        this.a = absAnimator;
        this.b = viewHolder;
        this.c = viewPropertyAnimator;
    }
}
