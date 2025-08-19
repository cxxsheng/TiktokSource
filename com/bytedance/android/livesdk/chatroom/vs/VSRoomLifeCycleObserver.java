package com.bytedance.android.livesdk.chatroom.vs;

import X.AnonymousClass0701;
import X.C07JV;
import X.C07NN;
import X.C1706606fV;
import X.C1712206gP;
import X.C1718006hL;
import X.C1724606iP;
import X.C18479075m;
import X.InterfaceC1131904Oc;
import X.InterfaceC1162204Zt;
import X.InterfaceC1702406ep;
import Y.AConsumerS91S0100000_3;
import Y.AObjectS142S0100000_2;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.base.model.message.IVSSwitchControlMessage;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService;
import com.bytedance.android.livesdk.chatroom.vs.gesture.VSGestureViewManagerHelper;
import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.VSSettingKeys;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService;
import com.bytedance.android.livesdk.room.data.EnterExtra;
import com.bytedance.android.livesdk.room.data.RoomError;
import com.bytedance.android.livesdk.vs.model.VSRoomAuthStatus;
import com.bytedance.android.livesdk.vs.model.VSRoomKt;
import com.bytedance.android.livesdk.vs.model.message.VSMessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class VSRoomLifeCycleObserver implements InterfaceC1131904Oc, OnMessageListener {
    public final DataCenter a;
    public C1718006hL b;
    public final CompositeDisposable c = new CompositeDisposable();

    @Override // X.InterfaceC1131904Oc
    public final void onOrientationChangeV2(int i) {
    }

    @Override // X.InterfaceC1131904Oc
    public final void onRoomBackgroundV2() {
    }

    @Override // X.InterfaceC1131904Oc
    public final void onRoomPrepareV2() {
    }

    public final boolean LJ() {
        IRoom iRoomLJ;
        DataCenter dataCenter = this.a;
        if (dataCenter == null || (iRoomLJ = DataCenterExtensionsKt.LJ(dataCenter)) == null || !VSRoomKt.isMergeVSLive(iRoomLJ)) {
            return true;
        }
        Boolean value = VSSettingKeys.LIVE_VS_LIVE_ENABLE_PLAY_BACK.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.booleanValue();
    }

    public final boolean LIZLLL() {
        IRoom iRoomLJ;
        boolean z;
        IRoomAuthStatus roomAuthStatus;
        VSRoomAuthStatus vSRoomAuthStatus;
        DataCenter dataCenter = this.a;
        if (dataCenter != null) {
            iRoomLJ = DataCenterExtensionsKt.LJ(dataCenter);
        } else {
            iRoomLJ = null;
        }
        if (iRoomLJ != null && (roomAuthStatus = iRoomLJ.getRoomAuthStatus()) != null && (vSRoomAuthStatus = (VSRoomAuthStatus) roomAuthStatus.castToOrNull(VSRoomAuthStatus.class)) != null && vSRoomAuthStatus.getSeek() == 1 && !AnonymousClass0701.LJJII().isVrCamera(this.a)) {
            z = true;
        } else {
            z = false;
        }
        boolean zLJ = LJ();
        if (z && zLJ) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1131904Oc
    public final void LIZ(IRoom room) {
        Intrinsics.checkNotNullParameter(room, "room");
    }

    public VSRoomLifeCycleObserver(DataCenter dataCenter) {
        this.a = dataCenter;
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtQl1;
        C1718006hL c1718006hL;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk12;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtQl12;
        IRoom iRoomLJ;
        IRoomAuthStatus roomAuthStatus;
        VSRoomAuthStatus vSRoomAuthStatus;
        long j;
        if (iMessage instanceof IVSSwitchControlMessage) {
            IVSSwitchControlMessage iVSSwitchControlMessage = (IVSSwitchControlMessage) iMessage;
            if (iVSSwitchControlMessage.getSwitchType() != 1 || !LJ()) {
                return;
            }
            DataCenter dataCenter = this.a;
            if (dataCenter != null && (iRoomLJ = DataCenterExtensionsKt.LJ(dataCenter)) != null && (roomAuthStatus = iRoomLJ.getRoomAuthStatus()) != null && (vSRoomAuthStatus = (VSRoomAuthStatus) roomAuthStatus.castToOrNull(VSRoomAuthStatus.class)) != null) {
                if (iVSSwitchControlMessage.getSwitchOn()) {
                    j = 1;
                } else {
                    j = 2;
                }
                vSRoomAuthStatus.setSeek(j);
            }
            boolean zLIZLLL = LIZLLL();
            C1718006hL c1718006hL2 = this.b;
            if (c1718006hL2 != null && (interfaceC1162204ZtQl12 = c1718006hL2.ql1()) != null && interfaceC1162204ZtQl12.getValue().booleanValue() == zLIZLLL) {
                return;
            }
            if (!zLIZLLL && ((c1718006hL = this.b) == null || (interfaceC1162204ZtZk12 = c1718006hL.Zk1()) == null || !interfaceC1162204ZtZk12.getValue().booleanValue())) {
                String switchDisplayText = iVSSwitchControlMessage.getSwitchDisplayText();
                if (switchDisplayText != null) {
                    ToastUtil.centerToast(switchDisplayText);
                }
                C1718006hL c1718006hL3 = this.b;
                if (c1718006hL3 != null && (interfaceC1162204ZtZk1 = c1718006hL3.Zk1()) != null) {
                    interfaceC1162204ZtZk1.setValue(Boolean.TRUE);
                }
            }
            C1718006hL c1718006hL4 = this.b;
            if (c1718006hL4 == null || (interfaceC1162204ZtQl1 = c1718006hL4.ql1()) == null) {
                return;
            }
            interfaceC1162204ZtQl1.setValue(Boolean.valueOf(zLIZLLL));
        }
    }

    @Override // X.InterfaceC1131904Oc
    public final void LIZIZ(IRoom room, EnterExtra enterExtra) {
        Fragment fragment;
        C18479075m c18479075mLIZ;
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJJII;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtCameraId;
        Observable<Long> observableOnValueChanged;
        Disposable disposableSubscribe;
        C1718006hL c1718006hLProvideContext;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        C1718006hL c1718006hL;
        LifecycleOwner lifecycleOwner;
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> firstFrame;
        IRoomEventHub eventHub2;
        MutableLiveData<Boolean> firstFrame2;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtQl1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtQl12;
        IPlayerProgressService iPlayerProgressServiceProvideVSProgressService;
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(enterExtra, "enterExtra");
        AnonymousClass0701.LIZ().LIZIZ(room.isVsRoom());
        LifecycleOwner lifecycleOwner2 = null;
        if (room.isMergeVSRoom()) {
            DataCenter dataCenter = this.a;
            C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(dataCenter, null);
            if (dataCenter != null) {
                IVSPlayerService iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class);
                if (iVSPlayerService != null && (iPlayerProgressServiceProvideVSProgressService = iVSPlayerService.provideVSProgressService(dataCenter)) != null) {
                    c1718006hLProvideContext = iPlayerProgressServiceProvideVSProgressService.provideContext(dataCenter);
                } else {
                    c1718006hLProvideContext = null;
                }
                this.b = c1718006hLProvideContext;
                if (c1718006hLProvideContext != null && (interfaceC1162204ZtQl12 = c1718006hLProvideContext.ql1()) != null) {
                    interfaceC1162204ZtQl12.setValue(Boolean.valueOf(LIZLLL()));
                }
                C1718006hL c1718006hL2 = this.b;
                if (c1718006hL2 != null && (interfaceC1162204ZtZk1 = c1718006hL2.Zk1()) != null && !interfaceC1162204ZtZk1.getValue().booleanValue() && ((c1718006hL = this.b) == null || (interfaceC1162204ZtQl1 = c1718006hL.ql1()) == null || !interfaceC1162204ZtQl1.getValue().booleanValue())) {
                    ILivePlayerClient iLivePlayerClientCurrentClient = AnonymousClass0701.LJIILL().currentClient();
                    if (iLivePlayerClientCurrentClient != null && (eventHub2 = iLivePlayerClientCurrentClient.getEventHub()) != null && (firstFrame2 = eventHub2.getFirstFrame()) != null && Intrinsics.areEqual(firstFrame2.getValue(), Boolean.TRUE)) {
                        iLivePlayerClientCurrentClient.seekBy(0);
                    } else {
                        DataCenter dataCenter2 = this.a;
                        if (dataCenter2 != null && (lifecycleOwner = dataCenter2.lifecycleOwner) != null && iLivePlayerClientCurrentClient != null && (eventHub = iLivePlayerClientCurrentClient.getEventHub()) != null && (firstFrame = eventHub.getFirstFrame()) != null) {
                            firstFrame.observe(lifecycleOwner, new AObjectS142S0100000_2(iLivePlayerClientCurrentClient, 38));
                        }
                    }
                }
            }
            if (c07jvLJIJI != null && (interfaceC1162204ZtCameraId = c07jvLJIJI.cameraId()) != null && (observableOnValueChanged = interfaceC1162204ZtCameraId.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 655), 438))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, this.c);
            }
            C07JV c07jvLJIJI2 = AnonymousClass0701.LJIJI(dataCenter, null);
            if (c07jvLJIJI2 != null && (interfaceC1702406epLJJII = c07jvLJIJI2.LJJII()) != null) {
                if (interfaceC1702406epLJJII.hasValue()) {
                    IMessageManager value = interfaceC1702406epLJJII.getValue();
                    if (value != null) {
                        value.addMessageListener(C1712206gP.LIZ(VSMessageType.INSTANCE.getVS_SWITCH_CONTROL_MESSAGE()), this);
                    }
                } else {
                    interfaceC1702406epLJJII.LIZIZ().subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 656), 438));
                }
            }
        }
        C07NN.LIZ(room.getId(), null).LIZIZ(room, enterExtra);
        DataCenter dataCenter3 = this.a;
        if (dataCenter3 != null) {
            lifecycleOwner2 = dataCenter3.lifecycleOwner;
        }
        if ((lifecycleOwner2 instanceof Fragment) && (fragment = (Fragment) lifecycleOwner2) != null && (c18479075mLIZ = C1724606iP.LIZ()) != null) {
            c18479075mLIZ.LIZJ(fragment.getActivity(), fragment, false);
        }
    }

    @Override // X.InterfaceC1131904Oc
    public final void LIZJ(long j, boolean z, IRoom iRoom, RoomError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.c.clear();
        IMessageManager iMessageManagerLJIIJJI = C1712206gP.LIZIZ().LJIIJJI(this.a);
        if (iMessageManagerLJIIJJI != null) {
            iMessageManagerLJIIJJI.removeMessageListener(this);
        }
        if (iRoom != null) {
            iRoom.isMergeVSRoom();
        }
        C07NN.LIZ(j, null).Cg(iRoom, error);
        if (VSSettingKeys.LIVE_VS_USE_COMPONENT_STRATEGY_IN_PORTRAIT.getValue().booleanValue() && iRoom != null && iRoom.isMergeVSRoom()) {
            C1706606fV.LIZ().LIZJ();
        }
        VSGestureViewManagerHelper.LIZIZ();
    }
}
