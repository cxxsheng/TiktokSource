package com.bytedance.android.live.broadcastgame.openplatform.miniapp.card;

import X.C828000WTj;
import X.InterfaceC1721506hu;
import Y.ACListenerS59S0100000_22;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AccelerateInterpolator;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.Rect;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS304S0300000_30;
import kotlin.jvm.internal.ALambdaS555S0200000_30;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes25.dex */
public final class IntroduceCardWidget<T> implements InterfaceC1721506hu {
    public final Context a;
    public final long b;
    public volatile boolean c;
    public boolean d;
    public C828000WTj e;
    public final Lazy f;

    @Override // X.InterfaceC1447650nfM
    public final void onLoad() {
        this.c = true;
    }

    @Override // X.InterfaceC1447650nfM
    public final void onShow() {
    }

    @Override // X.InterfaceC1447650nfM
    public final void onUnload() {
        this.c = false;
    }

    @Override // X.InterfaceC1447650nfM
    public final void onViewAttached(Rect viewContainerLayoutParam) {
        Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
    }

    @Override // X.InterfaceC1447650nfM
    public final void onViewDetached() {
    }

    @Override // X.InterfaceC1447650nfM
    public final void onViewWillAttach(Rect viewContainerLayoutParam) {
        Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
    }

    @Override // X.InterfaceC1447650nfM
    public final void onViewWillDetach() {
    }

    @Override // X.InterfaceC1447650nfM
    public final View getView() {
        C828000WTj c828000WTj = this.e;
        Intrinsics.checkNotNull(c828000WTj, "null cannot be cast to non-null type android.view.View");
        if (c828000WTj.getParent() != null) {
            C828000WTj c828000WTj2 = this.e;
            Intrinsics.checkNotNull(c828000WTj2, "null cannot be cast to non-null type android.view.View");
            ViewParent parent = c828000WTj2.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            C828000WTj c828000WTj3 = this.e;
            Intrinsics.checkNotNull(c828000WTj3, "null cannot be cast to non-null type android.view.View");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, c828000WTj3);
        }
        C828000WTj c828000WTj4 = this.e;
        Intrinsics.checkNotNull(c828000WTj4, "null cannot be cast to non-null type android.view.View");
        c828000WTj4.setAlpha(0.0f);
        return c828000WTj4;
    }

    public final void LJII(View.OnClickListener onClickListener) {
        C828000WTj c828000WTj = this.e;
        if (c828000WTj != null) {
            c828000WTj.setOnClickBlock(new ALambdaS555S0200000_30(onClickListener, (View.OnClickListener) this, 57));
        }
    }

    public final void LJIIZILJ(ACListenerS59S0100000_22 aCListenerS59S0100000_22) {
        C828000WTj c828000WTj = this.e;
        if (c828000WTj != null) {
            c828000WTj.setOnCloseBlock(new ALambdaS555S0200000_30((View.OnClickListener) aCListenerS59S0100000_22, (View.OnClickListener) this, 58));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZJ(Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        C828000WTj c828000WTj = this.e;
        Intrinsics.checkNotNull(c828000WTj, "null cannot be cast to non-null type android.view.View");
        if (c828000WTj.getParent() == null) {
            block.invoke();
            return;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = block;
        C828000WTj c828000WTj2 = this.e;
        Intrinsics.checkNotNull(c828000WTj2, "null cannot be cast to non-null type android.view.View");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(c828000WTj2, "ScaleX", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(280L);
        objectAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
        C828000WTj c828000WTj3 = this.e;
        Intrinsics.checkNotNull(c828000WTj3, "null cannot be cast to non-null type android.view.View");
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(c828000WTj3, "ScaleY", 1.0f, 0.0f);
        objectAnimatorOfFloat2.setDuration(280L);
        objectAnimatorOfFloat2.setInterpolator(new AccelerateInterpolator());
        C828000WTj c828000WTj4 = this.e;
        Intrinsics.checkNotNull(c828000WTj4, "null cannot be cast to non-null type android.view.View");
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(c828000WTj4, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat3.setDuration(280L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3);
        LIZLLL(200L, new ALambdaS835S0100000_4(objectRef, (Ref.ObjectRef<Dialog>) 36));
        LIZLLL(0L, new ALambdaS304S0300000_30((IntroduceCardWidget) this, animatorSet, (AnimatorSet) objectRef, (Ref.ObjectRef<Function0<Unit>>) 7));
    }

    public IntroduceCardWidget(Context ctx, long j) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.a = ctx;
        this.b = j;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30((IntroduceCardWidget) this, 434));
    }

    public final void LIZLLL(long j, final Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        C828000WTj c828000WTj = this.e;
        Intrinsics.checkNotNull(c828000WTj, "null cannot be cast to non-null type android.view.View");
        if (c828000WTj.getParent() == null) {
            UtilityKotlinExtentionsKt.LJIIZILJ(j, false, false, block);
            return;
        }
        if (j <= 0) {
            C828000WTj c828000WTj2 = this.e;
            Intrinsics.checkNotNull(c828000WTj2, "null cannot be cast to non-null type android.view.View");
            TimonTransmit.android_view_View_post(c828000WTj2, new Runnable(block) { // from class: X.0oQf
                public CallbackRunnable _d_p;
                public final /* synthetic */ Function0 a;

                {
                    Intrinsics.checkNotNullParameter(block, "function");
                    this.a = block;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.a.invoke();
                }
            });
        } else {
            C828000WTj c828000WTj3 = this.e;
            Intrinsics.checkNotNull(c828000WTj3, "null cannot be cast to non-null type android.view.View");
            TimonTransmit.android_view_View_postDelayed(c828000WTj3, new Runnable(block) { // from class: X.0oQf
                public CallbackRunnable _d_p;
                public final /* synthetic */ Function0 a;

                {
                    Intrinsics.checkNotNullParameter(block, "function");
                    this.a = block;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.a.invoke();
                }
            }, j);
        }
    }
}
