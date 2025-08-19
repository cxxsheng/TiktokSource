package com.bytedance.android.livesdk.chatroom.playback4live.tetris;

import X.C04YG;
import X.C06HF;
import X.C06YA;
import X.C06YG;
import X.C1567205y7;
import X.C1618306Fe;
import X.C1621630sBy;
import X.C1669206Yt;
import X.C1699506eM;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import Y.AConsumerS91S0100000_3;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.layer.core.element.widget.WidgetElement;
import com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.platformplayer.service.ILivePlatformPlayerService;
import com.bytedance.android.live.room.api.IVisibilityControlBrickService;
import com.bytedance.android.live.room.api.IVisibilityControlService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LivePlaybackTetris extends LiveTetris {
    public static final /* synthetic */ int C = 0;
    public WidgetElement A;
    public WidgetElement B;
    public FrameLayout o;
    public FrameLayout p;
    public LinearLayout q;
    public IVisibilityControlService r;

    /* renamed from: t, reason: collision with root package name */
    public Disposable f6276t;
    public boolean u;
    public boolean z;
    public final CompositeDisposable s = new CompositeDisposable();
    public final long v = 200;
    public final float w = 60.0f;
    public final float x = 10.0f;
    public final float y = 12.0f;

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris, com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void onDestroy() {
        Disposable disposable;
        super.onDestroy();
        this.s.clear();
        Disposable disposable2 = this.f6276t;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.f6276t) != null) {
            disposable.dispose();
        }
    }

    public final void LJJJJ() {
        ILivePlatformPlayerService iLivePlatformPlayerService;
        Widget widgetCreatePlayerProgressWidget;
        ALogger.d("LivePlaybackTetris", "attachWidget");
        FrameLayout frameLayout = this.p;
        if (frameLayout != null && (iLivePlatformPlayerService = (ILivePlatformPlayerService) ServiceManager.getService(ILivePlatformPlayerService.class)) != null && (widgetCreatePlayerProgressWidget = iLivePlatformPlayerService.createPlayerProgressWidget()) != null) {
            this.A = LiveTetris.attachWidgetInstance$default(this, widgetCreatePlayerProgressWidget, frameLayout, false, null, false, 24, null);
        }
        FrameLayout frameLayout2 = this.o;
        if (frameLayout2 != null) {
            this.B = LJJIL(frameLayout2, C1669206Yt.class, false, false, null);
        }
    }

    public final IVisibilityControlService LJJJJI() {
        IVisibilityControlService iVisibilityControlServiceProvideVisibilityControlService;
        if (this.r == null) {
            IVisibilityControlBrickService iVisibilityControlBrickService = (IVisibilityControlBrickService) ServiceManager.getService(IVisibilityControlBrickService.class);
            if (iVisibilityControlBrickService != null) {
                iVisibilityControlServiceProvideVisibilityControlService = iVisibilityControlBrickService.provideVisibilityControlService(((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter());
            } else {
                iVisibilityControlServiceProvideVisibilityControlService = null;
            }
            this.r = iVisibilityControlServiceProvideVisibilityControlService;
        }
        return this.r;
    }

    public final boolean LJJJJIZL() {
        InterfaceC1162704Zy<Function0<Boolean>> interfaceC1162704ZySn1;
        Function0<Boolean> value;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter(), 0L, 2);
        if (roomContextLIZLLL != null && (interfaceC1162704ZySn1 = roomContextLIZLLL.Sn1()) != null && (value = interfaceC1162704ZySn1.getValue()) != null && value.invoke().booleanValue()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void LJJIJLIJ() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJI;
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe;
        C06YA c06yaProvideContext;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtEl1;
        Disposable disposableLIZ;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtDl1;
        Observable<Boolean> observableOnValueChanged2;
        Disposable disposableSubscribe2;
        C06YA c06yaLJI = C06HF.LJI(((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter());
        if (c06yaLJI != null && c06yaLJI.al1()) {
            LJJJJ();
        }
        C06YA.p.getClass();
        if (C06YG.LIZ()) {
            C06YA c06yaLJI2 = C06HF.LJI(((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter());
            if (c06yaLJI2 != null && (interfaceC1162204ZtDl1 = c06yaLJI2.dl1()) != null && (observableOnValueChanged2 = interfaceC1162204ZtDl1.onValueChanged()) != null && (disposableSubscribe2 = observableOnValueChanged2.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 209), 125))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe2, this.s);
            }
            if (C1618306Fe.LJIIJ((C1567205y7) LJJIJIIJI())) {
                IVisibilityControlService iVisibilityControlServiceLJJJJI = LJJJJI();
                if (iVisibilityControlServiceLJJJJI != null && (c06yaProvideContext = iVisibilityControlServiceLJJJJI.provideContext()) != null && (interfaceC1162204ZtEl1 = c06yaProvideContext.el1()) != null && (disposableLIZ = DataContextExtensionKt.LIZ(interfaceC1162204ZtEl1, new ALambdaS887S0100000_3(this, 210))) != null) {
                    RxUtilKt.LIZIZ(disposableLIZ, this.s);
                }
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter(), 0L, 2);
                if (roomContextLIZLLL != null && (interfaceC1162204ZtLJI = roomContextLIZLLL.LJI()) != null && (observableOnValueChanged = interfaceC1162204ZtLJI.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 211), 125))) != null) {
                    RxUtilKt.LIZIZ(disposableSubscribe, this.s);
                    return;
                }
                return;
            }
            FrameLayout frameLayout = this.p;
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
            }
            FrameLayout frameLayout2 = this.o;
            if (frameLayout2 == null) {
                return;
            }
            frameLayout2.setVisibility(0);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final View LJJIIZ(C1699506eM inflater) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewLIZJ = inflater.LIZJ(R.layout.__res_0x7f0d3f26);
        this.o = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.o92);
        this.p = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.o___res_0x7f0a65a3);
        this.q = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.a_x_res_0x7f0a0c61);
        this.z = false;
        this.u = false;
        DataCenter dataCenter = ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter();
        ViewGroup.LayoutParams layoutParams = null;
        if (dataCenter != null && !DataCenterExtensionsKt.isPortrait(dataCenter, true)) {
            LinearLayout linearLayout = this.q;
            if (linearLayout != null) {
                layoutParams = linearLayout.getLayoutParams();
            }
            if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams2.leftMargin = C1621630sBy.LIZJ(this.x);
                marginLayoutParams2.rightMargin = C1621630sBy.LIZJ(this.x);
                LinearLayout linearLayout2 = this.q;
                if (linearLayout2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, marginLayoutParams2);
                }
            }
        } else {
            LinearLayout linearLayout3 = this.q;
            if (linearLayout3 != null) {
                layoutParams = linearLayout3.getLayoutParams();
            }
            if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.leftMargin = C1621630sBy.LIZJ(0.0f);
                marginLayoutParams.rightMargin = C1621630sBy.LIZJ(0.0f);
                LinearLayout linearLayout4 = this.q;
                if (linearLayout4 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout4, marginLayoutParams);
                    return viewLIZJ;
                }
            }
        }
        return viewLIZJ;
    }

    public final void LJJJIL(final View view, final boolean z) {
        float f;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator listener;
        if (z) {
            if (view.getVisibility() == 0) {
                return;
            } else {
                view.setVisibility(0);
            }
        } else if (view.getVisibility() == 8) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        if (viewPropertyAnimatorAnimate != null) {
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ViewPropertyAnimator viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(f);
            if (viewPropertyAnimatorAlpha != null && (duration = viewPropertyAnimatorAlpha.setDuration(this.v)) != null && (listener = duration.setListener(new AnimatorListenerAdapter() { // from class: X.05vi
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    ALogger.d("timerTag", "PlayerProgressBarTetris.kt # alphaAnimate #  anim end listener");
                    if (!z) {
                        view.setVisibility(8);
                    }
                }
            })) != null) {
                listener.start();
            }
        }
        ALogger.d("timerTag", "PlayerProgressBarTetris.kt # alphaAnimate # start anim");
    }
}
