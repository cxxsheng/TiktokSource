package com.bytedance.android.live.openplatform.impl.miniappaudience.explaincard;

import X.C06KA;
import X.C1470520oGF;
import X.C1473360oKp;
import X.C268930AZc;
import X.InterfaceC1473390oKs;
import X.InterfaceC1721506hu;
import X.InterfaceC2344361Gj1;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.AnimatorUtilsKt;
import com.bytedance.android.live.core.utils.BaseAnimatorListener;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.wrds.syncdata.openplatform.ExplainCardSupplementInfo;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.IWidgetType;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.Rect;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes25.dex */
public final class AudienceExplainCardWidget<T> implements InterfaceC1721506hu, IWidgetType, InterfaceC1473390oKs<T> {
    public final long a;
    public final C1473360oKp<T> b;
    public InterfaceC2344361Gj1 c;
    public volatile boolean d;
    public boolean e;
    public Animator f;
    public Animator g;

    @Override // X.InterfaceC1473390oKs
    public final View getExplainCardView() {
        return this.b.getExplainCardView();
    }

    @Override // X.InterfaceC1473390oKs
    public final Function0<Unit> getOnBtnClickBlock() {
        return this.b.getOnBtnClickBlock();
    }

    @Override // X.InterfaceC1473390oKs
    public final Function0<Unit> getOnClickBlock() {
        return this.b.getOnClickBlock();
    }

    @Override // X.InterfaceC1473390oKs
    public final Function0<Unit> getOnCloseBlock() {
        return this.b.getOnCloseBlock();
    }

    @Override // X.InterfaceC1447650nfM
    public final void onLoad() {
        this.d = true;
    }

    @Override // X.InterfaceC1447650nfM
    public final void onShow() {
    }

    @Override // X.InterfaceC1447650nfM
    public final void onUnload() {
        this.d = false;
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

    @Override // X.InterfaceC1473390oKs
    public final void setData(T t2) {
        this.b.setData(t2);
    }

    @Override // X.InterfaceC1473390oKs
    public final void setOnBtnClickBlock(Function0<Unit> function0) {
        this.b.setOnBtnClickBlock(function0);
    }

    @Override // X.InterfaceC1473390oKs
    public final void setOnClickBlock(Function0<Unit> function0) {
        this.b.setOnClickBlock(function0);
    }

    @Override // X.InterfaceC1473390oKs
    public final void setOnCloseBlock(Function0<Unit> function0) {
        this.b.setOnCloseBlock(function0);
    }

    @Override // X.InterfaceC1473390oKs
    public final void setSupplementInfo(ExplainCardSupplementInfo explainCardSupplementInfo) {
        this.b.setSupplementInfo(explainCardSupplementInfo);
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IWidgetType
    public final IWidgetType.ExternalWidgetType LIZLLL() {
        return IWidgetType.ExternalWidgetType.MINI_APP_POP_CARD;
    }

    public final void LIZJ() {
        Animator animator = this.f;
        if (animator != null) {
            animator.cancel();
        }
        this.f = null;
        Animator animator2 = this.g;
        if (animator2 != null) {
            animator2.cancel();
        }
        this.g = null;
    }

    @Override // X.InterfaceC1447650nfM
    public final View getView() {
        if (this.b.getParent() != null) {
            ViewParent parent = this.b.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, this.b);
        }
        C1473360oKp<T> c1473360oKp = this.b;
        c1473360oKp.setAlpha(0.0f);
        return c1473360oKp;
    }

    public final void LJIJ(BaseAnimatorListener baseAnimatorListener) {
        if (!C06KA.LIZ.getValue().LJII()) {
            this.b.setPivotX(0.0f);
            if (this.b.getHeight() == 0) {
                C268930AZc.LIZJ("Perf", "prepare exec card anim, but height is 0");
                this.b.measure(View.MeasureSpec.makeMeasureSpec(ScreenUtils.getScreenWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ScreenUtils.getScreenWidth(), Integer.MIN_VALUE));
                this.b.setPivotY(r1.getMeasuredHeight());
            } else {
                this.b.setPivotY(r1.getHeight());
            }
        }
        Animator animator = this.f;
        if (animator != null) {
            AnimatorUtilsKt.doOnEnd(animator, new ALambdaS914S0100000_30(this, (AudienceExplainCardWidget<C1470520oGF>) 945));
            if (baseAnimatorListener != null) {
                TimonTransmit.android_animation_Animator_addListener(animator, baseAnimatorListener);
            }
            animator.start();
        }
    }

    public final void LJIIZILJ(long j, final Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (this.b.getParent() == null) {
            UtilityKotlinExtentionsKt.LJIIZILJ(j, false, false, block);
        } else if (j <= 0) {
            TimonTransmit.android_view_View_post(this.b, new Runnable(block) { // from class: X.0oKx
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
            TimonTransmit.android_view_View_postDelayed(this.b, new Runnable(block) { // from class: X.0oKx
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

    public AudienceExplainCardWidget(Context ctx, long j, C1473360oKp<T> cardView) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(cardView, "cardView");
        this.a = j;
        this.b = cardView;
    }

    public final Animator LJII(long j, Pair<Float, Float> pair, long j2, Pair<Float, Float> pair2) {
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.b, "ScaleX", pair.getFirst().floatValue(), pair.getSecond().floatValue());
        objectAnimatorOfFloat.setDuration(j);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.b, "ScaleY", pair.getFirst().floatValue(), pair.getSecond().floatValue());
        objectAnimatorOfFloat2.setDuration(j);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.b, "ScaleX", pair2.getFirst().floatValue(), pair2.getSecond().floatValue());
        objectAnimatorOfFloat3.setDuration(j2);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.b, "ScaleY", pair2.getFirst().floatValue(), pair2.getSecond().floatValue());
        objectAnimatorOfFloat4.setDuration(j2);
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).before(objectAnimatorOfFloat3).before(objectAnimatorOfFloat4);
        return animatorSet;
    }
}
