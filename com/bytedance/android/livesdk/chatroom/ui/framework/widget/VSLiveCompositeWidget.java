package com.bytedance.android.livesdk.chatroom.ui.framework.widget;

import X.C1529405s1;
import X.C1572805z1;
import X.C1633706Lc;
import X.C1756906nc;
import X.InterfaceC1162204Zt;
import X.InterfaceC1540405tn;
import X.InterfaceC1549905vK;
import X.InterfaceC1876707Go;
import Y.AConsumerS91S0100000_3;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.gift.IGiftServiceExternal;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdk.vscore_api.IEpisodeInteractiveService;
import com.bytedance.android.livesdk.widgetdescriptor.loadstrategy.LiveComponentStrategySwitch;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.message.VsScheduleMessage;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;

/* loaded from: classes34.dex */
public final class VSLiveCompositeWidget extends MiddlewareRoomWidget implements OnMessageListener {
    public InterfaceC1540405tn a;
    public final CompositeDisposable b = new CompositeDisposable();

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        IMessageManager iMessageManager;
        super.onDestroy();
        C1633706Lc.LIZLLL(this);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null)) != null) {
            iMessageManager.removeMessageListener(this);
        }
        this.b.dispose();
        this.a = null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        InterfaceC1549905vK interfaceC1549905vKLIZJ;
        PropertyOwner propertyOwnerFy0;
        Disposable disposableSubscribe;
        IMessageManager iMessageManager;
        InterfaceC1540405tn interfaceC1540405tn;
        InterfaceC1540405tn interfaceC1540405tn2;
        IGiftServiceExternal iGiftServiceExternal;
        IEpisodeInteractiveService iEpisodeInteractiveService;
        super.onCreate();
        C1633706Lc.LIZJ(this);
        this.a = C1572805z1.LIZIZ(getComponentContext());
        if (this.dataCenter != null && (iEpisodeInteractiveService = (IEpisodeInteractiveService) ServiceManager.getService(IEpisodeInteractiveService.class)) != null) {
            iEpisodeInteractiveService.setUpForTemplate(getComponentContext(), this.dataCenter);
        }
        if (LiveComponentStrategySwitch.enableVSStrategy() && ((((interfaceC1540405tn = this.a) != null && interfaceC1540405tn.LP0()) || ((interfaceC1540405tn2 = this.a) != null && interfaceC1540405tn2.isAudiencePortrait())) && C1529405s1.LIZ.getValue().booleanValue() && (iGiftServiceExternal = (IGiftServiceExternal) ServiceManager.getService(IGiftServiceExternal.class)) != null)) {
            iGiftServiceExternal.initGiftModule(getContext(), this, this.dataCenter);
        }
        runWithRoomEntered(new ALambdaS887S0100000_3(this, 516));
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null)) != null) {
            iMessageManager.addMessageListener(MessageType.VS_SCHEDULE_MESSAGE.getWsMethod(), this);
        }
        LayerContext componentContext = getComponentContext();
        if (componentContext != null && (interfaceC1549905vKLIZJ = C1572805z1.LIZJ(componentContext)) != null && (propertyOwnerFy0 = interfaceC1549905vKLIZJ.Fy0()) != null && (disposableSubscribe = propertyOwnerFy0.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 517), 283))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.b);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        InterfaceC1162204Zt<Long> interfaceC1162204ZtWl1;
        InterfaceC1876707Go interfaceC1876707GoLJIIJJI;
        if (iMessage instanceof VsScheduleMessage) {
            VsScheduleMessage vsScheduleMessage = (VsScheduleMessage) iMessage;
            if (vsScheduleMessage.getAction() == 1 || vsScheduleMessage.getAction() == 2) {
                InterfaceC1876707Go interfaceC1876707GoLJIIJJI2 = C1756906nc.LJIIJJI();
                if (interfaceC1876707GoLJIIJJI2 != null) {
                    interfaceC1876707GoLJIIJJI2.LIZJ(vsScheduleMessage.getEventId(), vsScheduleMessage.getContentId(), vsScheduleMessage.getMatchId(), this.dataCenter);
                }
                if (C1756906nc.LJIIJJI() == null || ((interfaceC1876707GoLJIIJJI = C1756906nc.LJIIJJI()) != null && !interfaceC1876707GoLJIIJJI.LJIIJJI(this.dataCenter))) {
                    MiddlewareRoomContext middlewareRoomContext = getMiddlewareRoomContext();
                    if ((middlewareRoomContext instanceof RoomContext) && middlewareRoomContext != null && (interfaceC1162204ZtWl1 = middlewareRoomContext.wl1()) != null) {
                        interfaceC1162204ZtWl1.setValue(Long.valueOf(vsScheduleMessage.getMatchId()));
                    }
                }
            }
        }
    }
}
