package com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.anim;

import X.AbstractC1461350o1S;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.log.FloatWindowDebugLog;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.anim.Reason;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.anim.SingleAnimTask;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes25.dex */
public final class SingleAnimTask extends AbstractC1461350o1S {
    public final Animator LIZLLL;
    public final Type LJ;

    @Override // X.AbstractC1461350o1S
    public final Type LIZLLL() {
        return this.LJ;
    }

    @Override // X.AbstractC1461350o1S
    public final void LIZJ() {
        Animator animator = this.LIZLLL;
        final ALambdaS861S0100000_30 aLambdaS861S0100000_30 = new ALambdaS861S0100000_30(this, 36);
        final ALambdaS861S0100000_30 aLambdaS861S0100000_302 = new ALambdaS861S0100000_30(this, 37);
        if (animator != null) {
            TimonTransmit.android_animation_Animator_addListener(animator, new AnimatorListenerAdapter() { // from class: X.0o1U
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("type ");
                    sb.append(this.a.LJ);
                    sb.append(" onAnimationEnd , reason ");
                    sb.append(this.a.LIZIZ);
                    FloatWindowDebugLog.LIZIZ("SingleAnimTask", StringBuilderCache.release(sb));
                    if (this.a.LIZIZ == Reason.CLEAR) {
                        return;
                    }
                    aLambdaS861S0100000_302.invoke();
                    SingleAnimTask singleAnimTask = this.a;
                    Iterator<InterfaceC1461410o1Y> it = singleAnimTask.LIZJ.iterator();
                    while (it.hasNext()) {
                        it.next().LIZ(singleAnimTask);
                    }
                    ((ArrayList) this.a.LIZJ).clear();
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation, boolean z) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation, z);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("type ");
                    sb.append(this.a.LJ);
                    sb.append(" onAnimationStart , reason ");
                    sb.append(this.a.LIZIZ);
                    FloatWindowDebugLog.LIZIZ("SingleAnimTask", StringBuilderCache.release(sb));
                    if (this.a.LIZIZ == Reason.CLEAR) {
                        return;
                    }
                    aLambdaS861S0100000_30.invoke();
                    SingleAnimTask singleAnimTask = this.a;
                    Iterator<InterfaceC1461410o1Y> it = singleAnimTask.LIZJ.iterator();
                    while (it.hasNext()) {
                        it.next().LIZIZ(singleAnimTask);
                    }
                }
            });
        }
        this.LIZLLL.start();
    }

    @Override // X.AbstractC1461350o1S
    public final void LIZIZ(Reason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.LIZIZ = reason;
        this.LIZLLL.cancel();
    }

    public SingleAnimTask(Animator animator, Type type) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZLLL = animator;
        this.LJ = type;
    }
}
