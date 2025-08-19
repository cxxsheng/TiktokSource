package com.bytedance.android.livesdk.chatroom.ui.framework.widget;

import X.C062V;
import X.C1572805z1;
import X.C1621630sBy;
import X.C1633706Lc;
import X.C2359291HGy;
import X.C274770Aj2;
import X.C274780Aj3;
import X.C944660aa5;
import X.InterfaceC1540405tn;
import X.InterfaceC1543605uJ;
import X.InterfaceC1554905w8;
import X.InterfaceC1558805wl;
import X.InterfaceC1572905z2;
import X.InterfaceC1830106zQ;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.ui.framework.IComponentAbilityKt;
import com.bytedance.android.livesdk.chatroom.widget.CountDownView;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.widgetdescriptor.loadstrategy.LiveComponentStrategySwitch;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.security.SecureRandom;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class ShowCountDownWidget extends MiddlewareRoomWidget {
    public InterfaceC1554905w8 a;
    public InterfaceC1558805wl b;
    public InterfaceC1540405tn c;
    public CountDownView d;
    public TextView e;
    public boolean f;
    public boolean g;
    public final CompositeDisposable h = new CompositeDisposable();

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        C1633706Lc.LIZLLL(this);
        this.h.dispose();
        this.g = false;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        super.onPause();
        this.f = false;
        NewBroadcastMonitor.LJIIIZ(NewBroadcastMonitor.SERVICE.SERVICE_INTERACTION_PAUSE);
    }

    public final void Ig() {
        InterfaceC1572905z2 interfaceC1572905z2LIZ;
        InterfaceC1543605uJ interfaceC1543605uJ;
        if (this.f) {
            C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_SEND_START_EVENT, null, null, null);
            c944660aa5LIZJ.LJIIIIZZ("immediately", "style");
            c944660aa5LIZJ.LIZ().LIZ();
            RxBus.LIZJ().LIZ(new LiveEvent(3));
        } else {
            NewBroadcastMonitor.LJIIIZ(NewBroadcastMonitor.SERVICE.SERVICE_DELAY_SEND_START_EVENT);
            this.g = true;
        }
        LayerContext componentContext = getComponentContext();
        if (componentContext != null && (interfaceC1572905z2LIZ = componentContext.LIZ()) != null && (interfaceC1543605uJ = (InterfaceC1543605uJ) interfaceC1572905z2LIZ.getAbility(InterfaceC1543605uJ.class)) != null) {
            interfaceC1543605uJ.fetch();
        }
        TextView textView = this.e;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        this.f = true;
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_INTERACTION_RESUME, null, null, null);
        c944660aa5LIZJ.LJIIIIZZ(Boolean.valueOf(this.g), "send_live_start_on_resume");
        c944660aa5LIZJ.LIZ().LIZ();
        if (this.g) {
            C944660aa5 c944660aa5LIZJ2 = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_SEND_START_EVENT, null, null, null);
            c944660aa5LIZJ2.LJIIIIZZ("delay", "style");
            c944660aa5LIZJ2.LIZ().LIZ();
            RxBus.LIZJ().LIZ(new LiveEvent(3));
            this.g = false;
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        View viewIF;
        CountDownView countDownView;
        TextView textViewES;
        CountDownView countDownView2;
        InterfaceC1540405tn interfaceC1540405tn;
        Room room;
        InterfaceC1540405tn interfaceC1540405tn2;
        Bundle bundleD70;
        InterfaceC1558805wl interfaceC1558805wlLJI;
        View rootView;
        PropertyOwner loadState;
        Disposable disposableLIZIZ;
        super.onCreate();
        C1633706Lc.LIZJ(this);
        this.a = C1572805z1.LIZ(getComponentContext());
        this.b = C1572805z1.LJI(getComponentContext());
        this.c = C1572805z1.LIZIZ(getComponentContext());
        InterfaceC1558805wl interfaceC1558805wl = this.b;
        LiveMode liveMode = null;
        if (interfaceC1558805wl != null) {
            viewIF = interfaceC1558805wl.IF();
        } else {
            viewIF = null;
        }
        if (viewIF instanceof CountDownView) {
            countDownView = (CountDownView) viewIF;
        } else {
            countDownView = null;
        }
        this.d = countDownView;
        InterfaceC1558805wl interfaceC1558805wl2 = this.b;
        if (interfaceC1558805wl2 != null) {
            textViewES = interfaceC1558805wl2.eS();
        } else {
            textViewES = null;
        }
        this.e = textViewES;
        InterfaceC1540405tn interfaceC1540405tn3 = this.c;
        if (interfaceC1540405tn3 != null) {
            liveMode = interfaceC1540405tn3.getLiveMode();
        }
        if ((liveMode == null || !liveMode.isStreamingBackground) && (C062V.LIZ.getValue().booleanValue() || !LiveComponentStrategySwitch.enableAnchorStrategy())) {
            InterfaceC1540405tn interfaceC1540405tn4 = this.c;
            if (interfaceC1540405tn4 != null && interfaceC1540405tn4.D70() != null && (interfaceC1540405tn2 = this.c) != null && (bundleD70 = interfaceC1540405tn2.D70()) != null && bundleD70.getBoolean("extra_start_live_optimization", false)) {
                LayerContext componentContext = getComponentContext();
                if (componentContext != null && (interfaceC1558805wlLJI = C1572805z1.LJI(componentContext)) != null && (rootView = interfaceC1558805wlLJI.getRootView()) != null) {
                    TimonTransmit.android_view_View_postDelayed(rootView, new Runnable() { // from class: X.062X
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.Ig();
                        }
                    }, PageSessionHandleDelay.DEFAULT);
                }
            } else {
                ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
                if ((!(filter instanceof C274770Aj2) || !((C274770Aj2) filter).LJII) && (countDownView2 = this.d) != null) {
                    countDownView2.setVisibility(0);
                }
                CountDownView countDownView3 = this.d;
                if (countDownView3 != null) {
                    countDownView3.setNeedAccessibility(true);
                }
                CountDownView countDownView4 = this.d;
                if (countDownView4 != null) {
                    countDownView4.setCountDownListener(new InterfaceC1830106zQ() { // from class: X.062k
                        @Override // X.InterfaceC1830106zQ
                        public final void LIZJ() {
                            this.LIZ.Ig();
                        }
                    });
                }
                CountDownView countDownView5 = this.d;
                if (countDownView5 != null) {
                    countDownView5.LIZLLL();
                }
                InterfaceC1540405tn interfaceC1540405tn5 = this.c;
                if (interfaceC1540405tn5 != null && interfaceC1540405tn5.getRoom() != null && (interfaceC1540405tn = this.c) != null && (room = interfaceC1540405tn.getRoom()) != null && room.visibilityRange == 11) {
                    String[] strArrLJJIIJZLJL = C1621630sBy.LJJIIJZLJL();
                    if (strArrLJJIIJZLJL != null && strArrLJJIIJZLJL.length > 0) {
                        String str = strArrLJJIIJZLJL[new SecureRandom().nextInt(strArrLJJIIJZLJL.length)];
                        Intrinsics.checkNotNullExpressionValue(str, "get(...)");
                        TextView textView = this.e;
                        if (textView != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("小贴士：");
                            sb.append(str);
                            textView.setText(StringBuilderCache.release(sb));
                        }
                    }
                    TextView textView2 = this.e;
                    if (textView2 != null) {
                        textView2.setVisibility(0);
                    }
                }
            }
        }
        InterfaceC1554905w8 interfaceC1554905w8 = this.a;
        if (interfaceC1554905w8 != null && (loadState = interfaceC1554905w8.getLoadState()) != null && (disposableLIZIZ = IComponentAbilityKt.LIZIZ(loadState, new ALambdaS834S0100000_3(this, 236))) != null) {
            RxUtilKt.LIZIZ(disposableLIZIZ, this.h);
        }
    }
}
