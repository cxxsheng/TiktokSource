package com.bytedance.android.live.liveinteract.linkcast;

import X.C0C25;
import X.C0C27;
import X.C0C2B;
import X.C0C2Q;
import X.C0C2U;
import X.C0C58;
import X.C0CFM;
import X.C0CIP;
import X.C0CKT;
import X.C12M5;
import X.C1627510sLS;
import X.C1637570sbg;
import X.C183P;
import X.C183Q;
import X.C309360Bxj;
import X.C312800C7v;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1702406ep;
import X.InterfaceC309940Byf;
import Y.AConsumerS94S0100000_6;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.model.LinkScreenCastType;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.openplatform.api.IMiddlewareOpenPlatformAudienceService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.interact.ILinkScreenCastInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.IPlayModeInfoResponse;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdk.link.model.ILinkerDetail;
import com.bytedance.android.livesdk.message.model.ILinkScreenCastCloseContent;
import com.bytedance.android.livesdk.message.model.ILinkScreenCastOpenContent;
import com.bytedance.android.livesdk.message.model.ILinkmicProfitMessage;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.avframework.livestreamv2.core.ILayerControl;
import com.ss.avframework.mixer.VideoMixer;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class LinkCastGuestWidget extends MiddlewareRoomWidget implements OnMessageListener, C0C2U {
    public final C0CFM a;
    public final CompositeDisposable b = new CompositeDisposable();

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        super.onDestroy();
        C0CIP c0cipLIZIZ = C309360Bxj.LIZIZ();
        if (c0cipLIZIZ != null && (interfaceC1702406epLJIIL = c0cipLIZIZ.LJIIL()) != null) {
            interfaceC1702406epLJIIL.LIZ(new ALambdaS890S0100000_6(this, 172));
        }
        this.b.dispose();
    }

    @Override // X.C0C2U
    public final boolean isLinkCasting() {
        boolean zContains;
        InterfaceC1162704Zy<ILinkScreenCastInfo> interfaceC1162704ZyZk1;
        IRoom value;
        ILinkerDetail linkerDetail;
        List<Long> playModes;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJJI(this).getRoom();
        if (room != null && (value = room.getValue()) != null && (linkerDetail = value.getLinkerDetail()) != null && (playModes = linkerDetail.getPlayModes()) != null) {
            zContains = playModes.contains(20L);
        } else {
            zContains = false;
        }
        C0C25.c.getClass();
        C0C25 c0c25LIZ = C0C27.LIZ();
        if ((c0c25LIZ == null || (interfaceC1162704ZyZk1 = c0c25LIZ.Zk1()) == null || interfaceC1162704ZyZk1.getValue() == null) && !zContains) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        long roomId;
        IRoom value;
        ILinkerDetail linkerDetail;
        List<Long> playModes;
        IRoom value2;
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        super.onCreate();
        C0CIP c0cipLIZIZ = C309360Bxj.LIZIZ();
        if (c0cipLIZIZ != null && (interfaceC1702406epLJIIL = c0cipLIZIZ.LJIIL()) != null) {
            interfaceC1702406epLJIIL.LIZ(new ALambdaS890S0100000_6(this, 171));
        }
        Pair pairLIZ = C183P.LIZ(LinkCastGuestWidget$onCreate$pair$1.INSTANCE);
        C183Q.LIZ(C0C2B.class, (C1627510sLS) pairLIZ.getFirst());
        this.b.add((Disposable) pairLIZ.getSecond());
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJJI(this).getRoom();
        if (room != null && (value2 = room.getValue()) != null) {
            roomId = value2.getRoomId();
        } else {
            roomId = 0;
        }
        InterfaceC1162204Zt<IRoom> room2 = C309360Bxj.LJIIJJI(this).getRoom();
        if (room2 != null && (value = room2.getValue()) != null && (linkerDetail = value.getLinkerDetail()) != null && (playModes = linkerDetail.getPlayModes()) != null && playModes.contains(20L)) {
            Single<C12M5<IPlayModeInfoResponse>> singleFetchPlayModeInfo = ((LinkApi) LiveClient.get().getService(LinkApi.class)).fetchPlayModeInfo(roomId, true);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Disposable disposableSubscribe = singleFetchPlayModeInfo.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 170), 92), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(59), 92));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            this.b.add(disposableSubscribe);
        }
    }

    public LinkCastGuestWidget(C0CFM c0cfm) {
        this.a = c0cfm;
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) throws JSONException {
        ILayerControl.ILayer iLayerL;
        InterfaceC1162704Zy<ILinkScreenCastInfo> interfaceC1162704ZyZk1;
        IRoom value;
        ILinkerDetail linkerDetail;
        List<Long> playModes;
        List mutableList;
        List<Long> mutableList2;
        ILayerControl.ILayer iLayerL2;
        ILinkScreenCastInfo screenCastInfo;
        InterfaceC1162704Zy<ILinkScreenCastInfo> interfaceC1162704ZyZk12;
        IRoom value2;
        ILinkerDetail linkerDetail2;
        IRoom value3;
        ILinkerDetail linkerDetail3;
        List<Long> playModes2;
        if (iMessage != null && (iMessage instanceof ILinkmicProfitMessage)) {
            ILinkmicProfitMessage iLinkmicProfitMessage = (ILinkmicProfitMessage) iMessage;
            int msgType = iLinkmicProfitMessage.getMsgType();
            if (msgType == ILinkmicProfitMessage.LinkmicProfitMessageType.TypeProfit_InteractiveScreenCastOpen.getValue()) {
                InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJJI(this).getRoom();
                if (room != null && (value3 = room.getValue()) != null && (linkerDetail3 = value3.getLinkerDetail()) != null && (playModes2 = linkerDetail3.getPlayModes()) != null) {
                    mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) playModes2);
                    if (mutableList2 != null) {
                        mutableList2.add(20L);
                    }
                } else {
                    mutableList2 = null;
                }
                InterfaceC1162204Zt<IRoom> room2 = C309360Bxj.LJIIJJI(this).getRoom();
                if (room2 != null && (value2 = room2.getValue()) != null && (linkerDetail2 = value2.getLinkerDetail()) != null) {
                    linkerDetail2.setPlayModes(mutableList2);
                }
                ILinkScreenCastOpenContent interactScreenCastInfoOpenContent = iLinkmicProfitMessage.getInteractScreenCastInfoOpenContent();
                if (interactScreenCastInfoOpenContent != null && (screenCastInfo = interactScreenCastInfoOpenContent.getScreenCastInfo()) != null) {
                    InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHb = C309360Bxj.LJIIJJI(this).hb();
                    if (interfaceC1162204ZtHb != null) {
                        interfaceC1162204ZtHb.setValue(Boolean.TRUE);
                    }
                    C0C25.c.getClass();
                    C0C25 c0c25LIZ = C0C27.LIZ();
                    if (c0c25LIZ != null && (interfaceC1162704ZyZk12 = c0c25LIZ.Zk1()) != null) {
                        interfaceC1162704ZyZk12.setValue(screenCastInfo);
                    }
                    if (screenCastInfo.getItemType() == LinkScreenCastType.CAST_TYPE_MINI_APP.getTypeValue()) {
                        ((IMiddlewareOpenPlatformAudienceService) ServiceManager.LJIIJ(IMiddlewareOpenPlatformAudienceService.class)).hideMiniAppExplainCard();
                    }
                    int itemType = screenCastInfo.getItemType();
                    String programId = screenCastInfo.getAppId();
                    Intrinsics.checkNotNull(programId);
                    Intrinsics.checkNotNullParameter(programId, "programId");
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("program_type", itemType);
                    jSONObject.put("program_id", programId);
                    C0CKT.LJIJJ(LinkMonitorData.LinkCastReceiveOpenData, jSONObject, 0, null, false, 28);
                }
                C0C2Q.LJI();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("source", "startLinkCastMsg");
                C0CKT.LJIJJ(LinkMonitorData.LinkCastGuestSetAnchorLayerFit, jSONObject2, 0, null, false, 28);
                C0CFM c0cfm = this.a;
                if (c0cfm != null && (iLayerL2 = c0cfm.L(C0C58.LJIIL().LJIIJ())) != null) {
                    VideoMixer.VideoMixerDescription layerDescription = iLayerL2.getLayerDescription();
                    layerDescription.setMode(1);
                    iLayerL2.updateDescription(layerDescription);
                    return;
                }
                return;
            }
            if (msgType != ILinkmicProfitMessage.LinkmicProfitMessageType.TypeProfit_InteractiveScreenCastClose.getValue()) {
                return;
            }
            InterfaceC1162204Zt<IRoom> room3 = C309360Bxj.LJIIJJI(this).getRoom();
            if (room3 != null && (value = room3.getValue()) != null && (linkerDetail = value.getLinkerDetail()) != null && (playModes = linkerDetail.getPlayModes()) != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) playModes)) != null) {
                mutableList.remove((Object) 20L);
            }
            ILinkScreenCastCloseContent interactScreenCastInfoCloseContent = iLinkmicProfitMessage.getInteractScreenCastInfoCloseContent();
            Intrinsics.checkNotNull(interactScreenCastInfoCloseContent);
            ILinkScreenCastInfo screenCastInfo2 = interactScreenCastInfoCloseContent.getScreenCastInfo();
            C0C25.c.getClass();
            C0C25 c0c25LIZ2 = C0C27.LIZ();
            if (c0c25LIZ2 != null && (interfaceC1162704ZyZk1 = c0c25LIZ2.Zk1()) != null) {
                interfaceC1162704ZyZk1.setValue(null);
            }
            if (screenCastInfo2 != null) {
                if (screenCastInfo2.getItemType() == LinkScreenCastType.CAST_TYPE_MINI_APP.getTypeValue()) {
                    ((IMiddlewareOpenPlatformAudienceService) ServiceManager.LJIIJ(IMiddlewareOpenPlatformAudienceService.class)).showMiniAppExplainCard();
                }
                int itemType2 = screenCastInfo2.getItemType();
                String programId2 = screenCastInfo2.getAppId();
                Intrinsics.checkNotNull(programId2);
                Intrinsics.checkNotNullParameter(programId2, "programId");
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("program_type", itemType2);
                jSONObject3.put("program_id", programId2);
                C0CKT.LJIJJ(LinkMonitorData.LinkCastReceiveCloseData, jSONObject3, 0, null, false, 28);
            }
            InterfaceC309940Byf.o2.getClass();
            if (C312800C7v.LIZ() == null) {
                return;
            }
            InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
            Intrinsics.checkNotNull(interfaceC309940ByfLIZ);
            C0C2Q.LJII(interfaceC309940ByfLIZ.isEngineOn());
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("source", "stopLinkCastMsg");
            C0CKT.LJIJJ(LinkMonitorData.LinkCastGuestResetAnchorLayer, jSONObject4, 0, null, false, 28);
            C0CFM c0cfm2 = this.a;
            if (c0cfm2 == null || (iLayerL = c0cfm2.L(C0C58.LJIIL().LJIIJ())) == null) {
                return;
            }
            VideoMixer.VideoMixerDescription layerDescription2 = iLayerL.getLayerDescription();
            layerDescription2.setMode(2);
            iLayerL.updateDescription(layerDescription2);
        }
    }
}
