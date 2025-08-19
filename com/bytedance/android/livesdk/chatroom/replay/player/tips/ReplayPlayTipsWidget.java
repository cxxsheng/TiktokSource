package com.bytedance.android.livesdk.chatroom.replay.player.tips;

import X.C06Y0;
import X.C06YM;
import X.C1665706Xk;
import X.C1666406Xr;
import X.C1704406f9;
import X.C1704906fE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1616790s4A;
import X.InterfaceC1669606Yx;
import X.InterfaceC1734406jz;
import Y.AConsumerS91S0100000_3;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class ReplayPlayTipsWidget extends LiveRecyclableWidget {
    public final String a;
    public Integer b;
    public TextView c;
    public FrameLayout d;
    public InterfaceC1734406jz e;
    public Animator f;
    public C1666406Xr g;
    public CompositeDisposable h;
    public String i;
    public boolean j;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d4114;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public ReplayPlayTipsWidget() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoPlayTipsWidget[");
        sb.append(hashCode());
        sb.append(']');
        this.a = StringBuilderCache.release(sb);
        this.h = new CompositeDisposable();
        this.i = "";
    }

    public final void Ig() {
        final TextView textView = this.c;
        if (textView != null && textView.getVisibility() != 8) {
            if (this.f != null) {
                ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(100L);
                duration.addUpdateListener(new AUListenerS189S0100000_1(textView, 39));
                TimonTransmit.android_animation_Animator_addListener(duration, new Animator.AnimatorListener() { // from class: X.06Xl
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        UtilityKotlinExtentionsKt.LJIIIIZZ(textView);
                        this.f = null;
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        UtilityKotlinExtentionsKt.LJIIIIZZ(textView);
                        this.f = null;
                    }
                });
                this.f = duration;
                duration.start();
            } else {
                UtilityKotlinExtentionsKt.LJIIIIZZ(textView);
            }
        }
        FrameLayout frameLayout = this.d;
        if (frameLayout != null && frameLayout.getVisibility() != 8) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
            UtilityKotlinExtentionsKt.LJIIIIZZ(frameLayout);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCl1;
        Map<String, Boolean> map;
        C06YM c06ymProvideVSPlayerViewControlService;
        Animator animator = this.f;
        if (animator != null) {
            animator.cancel();
        }
        InterfaceC1669606Yx interfaceC1669606YxLJ = C1704906fE.LJ();
        if (interfaceC1669606YxLJ != null && (c06ymProvideVSPlayerViewControlService = interfaceC1669606YxLJ.provideVSPlayerViewControlService(this.dataCenter)) != null) {
            c06ymProvideVSPlayerViewControlService.LJ(PlayerViewControl.KEY.PlayTip);
        }
        boolean zBl1 = false;
        this.j = false;
        Ig();
        C1666406Xr c1666406Xr = this.g;
        if (c1666406Xr != null && (map = c1666406Xr.d) != null) {
            ((LinkedHashMap) map).clear();
        }
        C1666406Xr c1666406Xr2 = this.g;
        if (c1666406Xr2 != null && (interfaceC1162204ZtCl1 = c1666406Xr2.cl1()) != null) {
            C1666406Xr c1666406Xr3 = this.g;
            if (c1666406Xr3 != null) {
                zBl1 = c1666406Xr3.bl1();
            }
            interfaceC1162204ZtCl1.setValue(Boolean.valueOf(zBl1));
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        C1666406Xr c1666406XrProvideVSPlayTipsContext;
        InterfaceC1616790s4A<String> interfaceC1616790s4AZk1;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe;
        PublishSubject publishSubjectOnEvent2;
        Disposable disposableSubscribe2;
        InterfaceC1162304Zu interfaceC1162304Zu;
        C06YM c06ymProvideVSPlayerViewControlService;
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tipWidget start to load, dataCenter:");
        sb.append(this.dataCenter.hashCode());
        ALogger.i(str, StringBuilderCache.release(sb));
        C1704406f9 c1704406f9 = ReplayDataContext.Q;
        DataCenter dataCenter = this.dataCenter;
        c1704406f9.getClass();
        C1704406f9.LIZIZ(dataCenter);
        InterfaceC1734406jz interfaceC1734406jzProvideVSPlayerTipService = C1704906fE.LJ().provideVSPlayerTipService(this.dataCenter);
        this.e = interfaceC1734406jzProvideVSPlayerTipService;
        if (interfaceC1734406jzProvideVSPlayerTipService != null) {
            c1666406XrProvideVSPlayTipsContext = interfaceC1734406jzProvideVSPlayerTipService.provideVSPlayTipsContext();
        } else {
            c1666406XrProvideVSPlayTipsContext = null;
        }
        this.g = c1666406XrProvideVSPlayTipsContext;
        this.c = (TextView) findViewById(R.id._3e8_res_0x7f0abf28);
        this.d = (FrameLayout) findViewById(R.id.fj__res_0x7f0a284e);
        InterfaceC1669606Yx interfaceC1669606YxLJ = C1704906fE.LJ();
        if (interfaceC1669606YxLJ != null && (c06ymProvideVSPlayerViewControlService = interfaceC1669606YxLJ.provideVSPlayerViewControlService(this.dataCenter)) != null) {
            PlayerViewControl.KEY key = PlayerViewControl.KEY.PlayTip;
            PlayerViewControl.Type type = PlayerViewControl.Type.BOTTOM;
            PlayerViewControl.Style style = PlayerViewControl.Style.ATTACH;
            ViewGroup containerView = this.containerView;
            Intrinsics.checkNotNullExpressionValue(containerView, "containerView");
            c06ymProvideVSPlayerViewControlService.LIZLLL(C06Y0.LIZ(this.dataCenter).LIZIZ(), containerView, null, key, style, type, false, false, false);
        }
        int iHashCode = this.dataCenter.hashCode();
        Integer num = this.b;
        if (num == null || num.intValue() != iHashCode) {
            String str2 = this.a;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("dataCenter has change from [");
            sb2.append(this.b);
            sb2.append("] to [");
            sb2.append(iHashCode);
            sb2.append("],tipWidget dispose");
            ALogger.w(str2, StringBuilderCache.release(sb2));
            this.i = "";
            Ig();
            this.b = Integer.valueOf(iHashCode);
            this.h.dispose();
            this.h = new CompositeDisposable();
            C1666406Xr c1666406Xr = this.g;
            if (c1666406Xr != null) {
                InterfaceC1616790s4A<C1665706Xk> interfaceC1616790s4AAl1 = c1666406Xr.al1();
                if (interfaceC1616790s4AAl1 != null && (publishSubjectOnEvent2 = interfaceC1616790s4AAl1.onEvent()) != null && (disposableSubscribe2 = publishSubjectOnEvent2.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 354), 186))) != null) {
                    RxUtilKt.LIZIZ(disposableSubscribe2, this.h);
                }
                C1666406Xr c1666406Xr2 = this.g;
                if (c1666406Xr2 != null && (interfaceC1616790s4AZk1 = c1666406Xr2.Zk1()) != null && (publishSubjectOnEvent = interfaceC1616790s4AZk1.onEvent()) != null && (disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 355), 186))) != null) {
                    RxUtilKt.LIZIZ(disposableSubscribe, this.h);
                }
            }
        }
        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(this.dataCenter);
        if (replayDataContextLIZIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) replayDataContextLIZIZ.q.LIZ(replayDataContextLIZIZ, ReplayDataContext.R[15])) != null) {
            interfaceC1162304Zu.setValue(Boolean.TRUE);
        }
    }
}
