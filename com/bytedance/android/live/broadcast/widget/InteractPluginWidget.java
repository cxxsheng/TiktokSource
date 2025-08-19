package com.bytedance.android.live.broadcast.widget;

import X.AbstractC1459490nyS;
import X.C061G;
import X.C068J;
import X.C0C5F;
import X.C1424600n4B;
import X.C1424720n4N;
import X.C1459510nyU;
import X.C1459520nyV;
import X.C1479240oUJ;
import X.C1479390oUY;
import X.C1593530rSe;
import X.C18485075s;
import X.C309360Bxj;
import X.C638160Otn;
import X.InterfaceC1162204Zt;
import X.InterfaceC1702406ep;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.live.base.model.message.IInteractPluginContainerMessage;
import com.bytedance.android.live.base.model.message.IInteractionPluginContainerData;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService;
import com.bytedance.android.live.broadcast.business.PluginState;
import com.bytedance.android.live.broadcast.context.MiniAppPluginContext;
import com.bytedance.android.live.broadcast.network.InteractToolsNetWorkUtils;
import com.bytedance.android.live.broadcast.service.IInteractPluginService;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.event.BroadcastPauseEvent;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.ALambdaS97S1300000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class InteractPluginWidget extends AbstractC1459490nyS implements OnMessageListener, Observer<KVData> {
    public MiniAppPluginContext a;
    public C1479240oUJ b;
    public final Map<String, C1459510nyU> c = new LinkedHashMap();
    public final C1424600n4B d = new C1424600n4B();
    public final C1459520nyV e = new C1459520nyV();
    public final CompositeDisposable f = new CompositeDisposable();
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 254));

    @Override // X.AbstractC1459490nyS, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final View getLayoutView() {
        return Kg();
    }

    public final ViewGroup Kg() {
        return (ViewGroup) this.g.getValue();
    }

    public final MiniAppPluginContext Lg() {
        MiniAppPluginContext miniAppPluginContext = this.a;
        if (miniAppPluginContext instanceof MiniAppPluginContext) {
            Intrinsics.checkNotNull(miniAppPluginContext, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.context.MiniAppPluginContext");
            return miniAppPluginContext;
        }
        return null;
    }

    public final void Ig() {
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS861S0100000_30(this, 253));
        if (!this.c.isEmpty()) {
            uh("", "", true);
        }
        ((LinkedHashMap) this.c).clear();
        C1424600n4B.LIZ(this.d, PluginState.CLOSE_ALL, null, 0, 14);
    }

    public final Rect Jg() {
        int iIntValue;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtHl1;
        Rect rect = new Rect();
        if (C638160Otn.LIZJ()) {
            Rect rectLIZ = C638160Otn.LIZ();
            if (rectLIZ != null) {
                return new Rect(rectLIZ.left, rectLIZ.top, rectLIZ.right, rectLIZ.bottom);
            }
            return rect;
        }
        rect.top = ((int) UtilityKotlinExtentionsKt.LJIIIZ(128.0f)) + Kg().getTop();
        int bottom = Kg().getBottom();
        C1593530rSe.A.getClass();
        C1593530rSe c1593530rSeLIZ = C061G.LIZ();
        if (c1593530rSeLIZ != null && (interfaceC1162204ZtHl1 = c1593530rSeLIZ.hl1()) != null) {
            iIntValue = interfaceC1162204ZtHl1.getValue().intValue();
        } else {
            iIntValue = 0;
        }
        rect.bottom = (bottom - iIntValue) - ((int) UtilityKotlinExtentionsKt.LJIIIZ(52.0f));
        rect.right = Kg().getRight();
        rect.left = Kg().getLeft();
        return rect;
    }

    public final void th() {
        IRoom value;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            RxUtilKt.LIZIZ(InteractToolsNetWorkUtils.LIZ().stopAllTask(value.getRoomId(), "1,2,3").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(82), 174), new AConsumerS117S0100000_30((Function1) AFLambdaS386S0000000_28.get$arr$(3), 174)), this.f);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        CompositeDisposable compositeDisposable = this.f;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        MiniAppPluginContext miniAppPluginContext = this.a;
        if (miniAppPluginContext != null) {
            Lifecycle.Event event = Lifecycle.Event.ON_DESTROY;
            Intrinsics.checkNotNullParameter(event, "event");
            ((LifecycleRegistry) miniAppPluginContext.b.getValue()).handleLifecycleEvent(event);
            if (event == Lifecycle.Event.ON_CREATE) {
                miniAppPluginContext.LJFF();
            }
            miniAppPluginContext.LIZIZ();
        }
        this.a = null;
        IInteractPluginService iInteractPluginService = (IInteractPluginService) ServiceManager.getService(IInteractPluginService.class);
        if (iInteractPluginService != null) {
            iInteractPluginService.releaseInteractPluginWidget();
        }
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL = C309360Bxj.LJIILJJIL(0L, this.dataCenter).LJIIL();
        if (interfaceC1702406epLJIIL != null) {
            interfaceC1702406epLJIIL.LIZ(new ALambdaS914S0100000_30(this, 329));
        }
        Set<String> setKeySet = this.e.LIZ.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        for (String str : setKeySet) {
            IMiddlewareBroadcastService iMiddlewareBroadcastService = (IMiddlewareBroadcastService) ServiceManager.getService(IBroadcastService.class);
            if (iMiddlewareBroadcastService != null) {
                iMiddlewareBroadcastService.stopCast(3, str);
            }
        }
        C1479240oUJ c1479240oUJ = this.b;
        if (c1479240oUJ != null) {
            c1479240oUJ.LJI.clear();
            c1479240oUJ.LJII.clear();
            c1479240oUJ.LJIIIIZZ.clear();
            c1479240oUJ.LJIIIZ.clear();
            c1479240oUJ.LJIIJ.clear();
            c1479240oUJ.LJIIJJI.clear();
            Iterator<Map.Entry<C1479390oUY, Disposable>> it = c1479240oUJ.LJIIL.entrySet().iterator();
            while (it.hasNext()) {
                Disposable value = it.next().getValue();
                if (!(!value.isDisposed())) {
                    value = null;
                }
                Disposable disposable = value;
                if (disposable != null) {
                    disposable.dispose();
                }
            }
            c1479240oUJ.LJIIL.clear();
            c1479240oUJ.LJIILIIL.clear();
        }
        C1459520nyV c1459520nyV = this.e;
        Iterator<Map.Entry<String, HybridCard>> it2 = c1459520nyV.LIZ.entrySet().iterator();
        while (it2.hasNext()) {
            c1459520nyV.LIZ(it2.next().getKey());
        }
        c1459520nyV.LIZ.clear();
        c1459520nyV.LIZIZ.clear();
        c1459520nyV.LIZJ.clear();
        ((ArrayList) this.d.LIZIZ).clear();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        InterfaceC1702406ep<C0C5F> interfaceC1702406epEb;
        C0C5F value;
        if (!C068J.LIZ.getValue().LIZ && (interfaceC1702406epEb = C309360Bxj.LJIIJ().eb()) != null && (value = interfaceC1702406epEb.getValue()) != null && value.LIZIZ) {
            if (C1424720n4N.LIZ.getValue().booleanValue()) {
                th();
            } else {
                uh("", "", true);
            }
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        List<IInteractionPluginContainerData> containerDataList;
        if ((iMessage instanceof IInteractPluginContainerMessage) && (containerDataList = ((IInteractPluginContainerMessage) iMessage).getContainerDataList()) != null) {
            for (IInteractionPluginContainerData iInteractionPluginContainerData : containerDataList) {
                String miniAppId = iInteractionPluginContainerData.getMiniAppId();
                String payload = iInteractionPluginContainerData.getPayload();
                if (miniAppId != null && payload != null) {
                    wh(miniAppId, payload);
                }
            }
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        BroadcastPauseEvent broadcastPauseEvent;
        C1479240oUJ c1479240oUJ;
        ConstraintLayout constraintLayout;
        ConstraintLayout constraintLayout2;
        KVData kVData = (KVData) obj;
        if (kVData != null && kVData.getKey() != null && kVData.getData() != null) {
            String key = kVData.getKey();
            if (key.hashCode() == -1900110224 && key.equals("data_broadcast_active_pause") && (broadcastPauseEvent = (BroadcastPauseEvent) kVData.getData()) != null) {
                int i = broadcastPauseEvent.LIZ;
                if (i == 1) {
                    C1479240oUJ c1479240oUJ2 = this.b;
                    if (c1479240oUJ2 != null && (constraintLayout2 = c1479240oUJ2.LIZLLL) != null) {
                        constraintLayout2.setVisibility(8);
                        return;
                    }
                    return;
                }
                if (i != 3 || (c1479240oUJ = this.b) == null || (constraintLayout = c1479240oUJ.LIZLLL) == null) {
                    return;
                }
                constraintLayout.setVisibility(0);
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        Observable<C18485075s> observableRegisterJsEventSubscriber;
        Disposable disposableSubscribe;
        ViewGroup containerView = this.containerView;
        Intrinsics.checkNotNullExpressionValue(containerView, "containerView");
        UtilityKotlinExtentionsKt.LJIL(containerView);
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        MiniAppPluginContext miniAppPluginContext = new MiniAppPluginContext(context);
        this.a = miniAppPluginContext;
        Lifecycle.Event event = Lifecycle.Event.ON_CREATE;
        Intrinsics.checkNotNullParameter(event, "event");
        ((LifecycleRegistry) miniAppPluginContext.b.getValue()).handleLifecycleEvent(event);
        miniAppPluginContext.LJFF();
        if (event == Lifecycle.Event.ON_DESTROY) {
            miniAppPluginContext.LIZIZ();
        }
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL = C309360Bxj.LJIILJJIL(0L, this.dataCenter).LJIIL();
        if (interfaceC1702406epLJIIL != null) {
            interfaceC1702406epLJIIL.LIZ(new ALambdaS914S0100000_30(this, 326));
        }
        IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.getService(IBrowserService.class);
        if (iBaseBrowserService != null && (observableRegisterJsEventSubscriber = iBaseBrowserService.registerJsEventSubscriber("live_broadcast_interact_tool_lynx_did_load")) != null && (disposableSubscribe = observableRegisterJsEventSubscriber.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 327), 174))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.f);
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.observe("data_broadcast_active_pause", this);
        }
        if (!C068J.LIZ.getValue().LIZ) {
            RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(LiveEvent.class).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 328), 174)), this.f);
        }
    }

    public final boolean wh(String containerId, String payload) {
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        Intrinsics.checkNotNullParameter(payload, "payload");
        C1459520nyV c1459520nyV = this.e;
        c1459520nyV.getClass();
        HybridCard hybridCard = c1459520nyV.LIZ.get(containerId);
        if (hybridCard == null) {
            return false;
        }
        hybridCard.updateData(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("container_payload", payload)));
        return true;
    }

    public final boolean vh(String pluginId, View cardView, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(pluginId, "pluginId");
        Intrinsics.checkNotNullParameter(cardView, "cardView");
        if (this.c.containsKey(pluginId)) {
            return false;
        }
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS97S1300000_30(this, (InteractPluginWidget) pluginId, (String) cardView, (View) map, (Map<String, ? extends Object>) 1));
        return true;
    }

    public final void uh(String str, String str2, boolean z) {
        IRoom value;
        String str3 = str;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            long roomId = value.getRoomId();
            Lazy lazy = InteractToolsNetWorkUtils.LIZ;
            String str4 = "";
            if (str3 == null) {
                str3 = "";
            }
            if (str2 != null) {
                str4 = str2;
            }
            RxUtilKt.LIZIZ(InteractToolsNetWorkUtils.LIZ().stopTask(str3, roomId, str4, 1, Boolean.valueOf(z)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(83), 174), new AConsumerS117S0100000_30((Function1) AFLambdaS386S0000000_28.get$arr$(4), 174)), this.f);
        }
    }
}
