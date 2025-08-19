package com.bytedance.android.livesdk.gift.platform.business.normal.anim.compat;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.view.View;
import com.bytedance.android.livesdk.utils.animate.frame.ValueFrameAnimator;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.TransmitDelegateUtil;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;

/* loaded from: classes27.dex */
public final class ObjectAnimatorCompat extends Animator {
    public static final /* synthetic */ int l = 0;
    public WeakReference<View> a;
    public ValueFrameAnimator.FractionFrameAnimator c;
    public float d;
    public TimeInterpolator g;
    public boolean h;
    public final List<String> b = new ArrayList();
    public float e = 1.0f;
    public long f = 1000;
    public final Function1<? super Float, Unit> i = new ALambdaS885S0100000_1(this, 20);
    public final Function0<Unit> j = new ALambdaS863S0100000_32(this, BalanceExecutionNormalLow.ID);
    public final Function0<Unit> k = new ALambdaS863S0100000_32(this, 159);

    @Override // android.animation.Animator
    public final long getStartDelay() {
        return 0L;
    }

    @Override // android.animation.Animator
    public final void setStartDelay(long j) {
    }

    @Override // android.animation.Animator
    public final long getDuration() {
        return this.f;
    }

    @Override // android.animation.Animator
    public final TimeInterpolator getInterpolator() {
        return this.g;
    }

    @Override // android.animation.Animator
    public final boolean isRunning() {
        return this.h;
    }

    @Override // android.animation.Animator
    public final void cancel() {
        super.cancel();
        ValueFrameAnimator.FractionFrameAnimator fractionFrameAnimator = this.c;
        if (fractionFrameAnimator != null) {
            fractionFrameAnimator.cancel();
        }
        this.h = false;
    }

    @Override // android.animation.Animator
    public final void pause() {
        super.pause();
        ValueFrameAnimator.FractionFrameAnimator fractionFrameAnimator = this.c;
        if (fractionFrameAnimator != null) {
            fractionFrameAnimator.pause();
        }
    }

    @Override // android.animation.Animator
    public final void resume() {
        super.resume();
        this.h = true;
        ValueFrameAnimator.FractionFrameAnimator fractionFrameAnimator = this.c;
        if (fractionFrameAnimator != null) {
            fractionFrameAnimator.resume();
        }
    }

    @Override // android.animation.Animator
    public final void start() {
        this.c = new ValueFrameAnimator.FractionFrameAnimator("ObjectAnimatorCompat", 60, this.f, false, 0, 0L, new ALambdaS916S0100000_32(this, 386), this.j, this.k, null, null);
        super.start();
        ValueFrameAnimator.FractionFrameAnimator fractionFrameAnimator = this.c;
        if (fractionFrameAnimator != null) {
            fractionFrameAnimator.start();
        }
        this.h = true;
    }

    @Override // android.animation.Animator
    public final void addPauseListener(Animator.AnimatorPauseListener animatorPauseListener) {
        super.addPauseListener(animatorPauseListener);
    }

    @Override // android.animation.Animator
    public final Animator setDuration(long j) {
        this.f = j;
        return this;
    }

    @Override // android.animation.Animator
    public final void setInterpolator(TimeInterpolator timeInterpolator) {
        this.g = timeInterpolator;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.animation.Animator
    public final void addListener(Animator.AnimatorListener animatorListener) {
        Animator.AnimatorListener delegateAndReturn = animatorListener;
        if (animatorListener != null) {
            delegateAndReturn = TransmitDelegateUtil.setDelegateAndReturn(animatorListener, "_d_p", new DelegateAnimatorListener(animatorListener));
        }
        super.addListener(delegateAndReturn);
    }

    @Override // android.animation.Animator
    public final void setTarget(Object obj) {
        if (obj instanceof View) {
            this.a = new WeakReference<>(obj);
            return;
        }
        throw new IllegalArgumentException("must be a view");
    }
}
