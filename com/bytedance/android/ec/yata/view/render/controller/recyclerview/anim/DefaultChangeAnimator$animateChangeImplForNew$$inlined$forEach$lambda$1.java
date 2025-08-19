package com.bytedance.android.ec.yata.view.render.controller.recyclerview.anim;

import X.C1829680xbX;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.ALambdaS867S0100000_36;

/* loaded from: classes31.dex */
public final class DefaultChangeAnimator$animateChangeImplForNew$$inlined$forEach$lambda$1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ RecyclerView.ViewHolder a;
    public final /* synthetic */ View b;
    public final /* synthetic */ C1829680xbX c;

    public DefaultChangeAnimator$animateChangeImplForNew$$inlined$forEach$lambda$1(RecyclerView.ViewHolder viewHolder, View view, C1829680xbX c1829680xbX) {
        this.a = viewHolder;
        this.b = view;
        this.c = c1829680xbX;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (!this.c.LJ.containsKey(this.a)) {
            return;
        }
        this.c.LJ.remove(this.a);
        this.c.LJFF.put(this.a, Boolean.FALSE);
        ViewPropertyAnimator viewPropertyAnimatorAnimate = this.b.animate();
        viewPropertyAnimatorAnimate.setDuration(this.c.LIZJ).setInterpolator(this.c.LIZ).translationX(0.0f).translationY(0.0f).alpha(1.0f).setListener(new AnonymousClass1(viewPropertyAnimatorAnimate)).start();
    }

    /* renamed from: com.bytedance.android.ec.yata.view.render.controller.recyclerview.anim.DefaultChangeAnimator$animateChangeImplForNew$$inlined$forEach$lambda$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends AnimatorListenerAdapter {
        public DelegateAnimatorListener _d_p;
        public final /* synthetic */ ViewPropertyAnimator b;

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            YaTaLog.INSTANCE.d("RecyclerViewItemAnimator-Main", new ALambdaS867S0100000_36(this, 14));
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            DefaultChangeAnimator$animateChangeImplForNew$$inlined$forEach$lambda$1 defaultChangeAnimator$animateChangeImplForNew$$inlined$forEach$lambda$1 = DefaultChangeAnimator$animateChangeImplForNew$$inlined$forEach$lambda$1.this;
            defaultChangeAnimator$animateChangeImplForNew$$inlined$forEach$lambda$1.c.LJI.dispatchChangeStarting(defaultChangeAnimator$animateChangeImplForNew$$inlined$forEach$lambda$1.a, false);
            YaTaLog.INSTANCE.d("RecyclerViewItemAnimator-Main", new ALambdaS867S0100000_36(this, 13));
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            this.b.setListener(null);
            DefaultChangeAnimator$animateChangeImplForNew$$inlined$forEach$lambda$1 defaultChangeAnimator$animateChangeImplForNew$$inlined$forEach$lambda$1 = DefaultChangeAnimator$animateChangeImplForNew$$inlined$forEach$lambda$1.this;
            C1829680xbX c1829680xbX = defaultChangeAnimator$animateChangeImplForNew$$inlined$forEach$lambda$1.c;
            RecyclerView.ViewHolder viewHolder = defaultChangeAnimator$animateChangeImplForNew$$inlined$forEach$lambda$1.a;
            c1829680xbX.getClass();
            C1829680xbX.LJFF(viewHolder);
            DefaultChangeAnimator$animateChangeImplForNew$$inlined$forEach$lambda$1 defaultChangeAnimator$animateChangeImplForNew$$inlined$forEach$lambda$12 = DefaultChangeAnimator$animateChangeImplForNew$$inlined$forEach$lambda$1.this;
            defaultChangeAnimator$animateChangeImplForNew$$inlined$forEach$lambda$12.c.LJFF.remove(defaultChangeAnimator$animateChangeImplForNew$$inlined$forEach$lambda$12.a);
            DefaultChangeAnimator$animateChangeImplForNew$$inlined$forEach$lambda$1 defaultChangeAnimator$animateChangeImplForNew$$inlined$forEach$lambda$13 = DefaultChangeAnimator$animateChangeImplForNew$$inlined$forEach$lambda$1.this;
            defaultChangeAnimator$animateChangeImplForNew$$inlined$forEach$lambda$13.c.LJI.dispatchChangeFinished(defaultChangeAnimator$animateChangeImplForNew$$inlined$forEach$lambda$13.a, false);
            DefaultChangeAnimator$animateChangeImplForNew$$inlined$forEach$lambda$1.this.c.LJI.LJ();
            YaTaLog.INSTANCE.d("RecyclerViewItemAnimator-Main", new ALambdaS867S0100000_36(this, 15));
        }

        public AnonymousClass1(ViewPropertyAnimator viewPropertyAnimator) {
            this.b = viewPropertyAnimator;
        }
    }
}
