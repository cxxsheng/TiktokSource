package com.bytedance.android.live.liveinteract.videotalk.cposition;

import X.C0C8O;
import X.C0C8P;
import X.C0CAV;
import X.C0CHZ;
import X.C0CKT;
import X.C12M5;
import X.C1637570sbg;
import X.C183P;
import X.C183Q;
import X.C21248617yr;
import X.C300510BjS;
import X.C308150Bvm;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C312290C5w;
import X.C312800C7v;
import X.C313420CAf;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1702406ep;
import X.InterfaceC21248317yo;
import X.InterfaceC309910Byc;
import X.InterfaceC309940Byf;
import X.InterfaceC312270C5u;
import Y.AConsumerS94S0100000_6;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.model.message.ILinkmicEnlargeGuestMessage;
import com.bytedance.android.live.base.model.message.LinkmicEnlargeGuestChangeUserContent;
import com.bytedance.android.live.base.model.message.LinkmicEnlargeGuestTurnOnContent;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import com.bytedance.android.livesdk.chatroom.model.interact.EnlargeGuestInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.IPlayModeInfoResponse;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdk.link.model.ILinkerDetail;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class CPositionWidget extends MiddlewareRoomWidget implements OnMessageListener {
    public IMessageManager a;
    public C300510BjS b;
    public C308150Bvm c;
    public final CompositeDisposable d = new CompositeDisposable();
    public boolean e;

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final C0CAV Jg() {
        C0CAV c0cavLJJIJIIJI;
        InterfaceC309940Byf.o2.getClass();
        InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
        if (interfaceC309940ByfLIZ == null || (c0cavLJJIJIIJI = interfaceC309940ByfLIZ.LJJIJIIJI()) == null) {
            InterfaceC309910Byc.n2.getClass();
            InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
            if (interfaceC309910BycLIZ != null) {
                return interfaceC309910BycLIZ.LJJIJIIJI();
            }
            return null;
        }
        return c0cavLJJIJIIJI;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        C308150Bvm c308150Bvm = this.c;
        if (c308150Bvm != null) {
            C0C8O.e.getClass();
            C0CHZ c0chzLIZIZ = C0C8P.LIZIZ();
            if (c0chzLIZIZ != null) {
                c0chzLIZIZ.LJJIIJ(c308150Bvm);
            }
        }
        IMessageManager iMessageManager = this.a;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        this.d.clear();
        this.e = false;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        C0CHZ c0chzLIZIZ;
        BehaviorSubject<List<ILinkPlayerInfoBridge>> behaviorSubject;
        Disposable disposableSubscribe;
        IRoom value;
        ILinkerDetail linkerDetail;
        IRoom value2;
        boolean z;
        C0CAV c0cavJg;
        List<Long> playModes;
        super.onCreate();
        Pair pairLIZ = C183P.LIZ(CPositionWidget$initDataContext$pair$1.INSTANCE);
        C300510BjS c300510BjS = (C300510BjS) pairLIZ.getFirst();
        C183Q.LIZ(C300510BjS.class, c300510BjS);
        this.b = c300510BjS;
        this.d.add((Disposable) pairLIZ.getSecond());
        C0C8O.e.getClass();
        C0CHZ c0chzLIZIZ2 = C0C8P.LIZIZ();
        if (c0chzLIZIZ2 != null) {
            C308150Bvm c308150Bvm = new C308150Bvm();
            this.c = c308150Bvm;
            Intrinsics.checkNotNull(c308150Bvm);
            c308150Bvm.LIZLLL(c0chzLIZIZ2);
            c0chzLIZIZ2.LJIJJLI(c308150Bvm);
        }
        List<Long> playModes2 = null;
        IMessageManager iMessageManager = (IMessageManager) this.dataCenter.get("data_message_manager", (String) null);
        this.a = iMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.LINK_MIC_ENLARGE_GUEST_MESSAGE.getKey(), this);
        }
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJJI(this).getRoom();
        if (room != null && (value2 = room.getValue()) != null) {
            ILinkerDetail linkerDetail2 = value2.getLinkerDetail();
            if (linkerDetail2 != null && (playModes = linkerDetail2.getPlayModes()) != null && playModes.contains(13L)) {
                z = true;
            } else {
                z = false;
            }
            C300510BjS c300510BjS2 = this.b;
            if (c300510BjS2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDataContext");
                c300510BjS2 = null;
            }
            c300510BjS2.al1().setValue(Boolean.valueOf(z));
            C308150Bvm c308150Bvm2 = this.c;
            if (c308150Bvm2 != null) {
                c308150Bvm2.LJFF(z, null);
            }
            C300510BjS c300510BjS3 = this.b;
            if (c300510BjS3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDataContext");
                c300510BjS3 = null;
            }
            if (c300510BjS3.al1().getValue().booleanValue() && (c0cavJg = Jg()) != null) {
                c0cavJg.d(13);
            }
        }
        InterfaceC1162204Zt<IRoom> room2 = C309360Bxj.LJIIJJI(this).getRoom();
        if (room2 != null && (value = room2.getValue()) != null) {
            ILinkerDetail linkerDetail3 = value.getLinkerDetail();
            if (linkerDetail3 != null) {
                playModes2 = linkerDetail3.getPlayModes();
            }
            if (LinkMicPlayMode.hasCPositionPlayMode(playModes2) || ((linkerDetail = value.getLinkerDetail()) != null && linkerDetail.getUiLayout() == 28)) {
                Ig(value.getId());
            }
        }
        if (C309430Bxq.LJIIL() && (c0chzLIZIZ = C0C8P.LIZIZ()) != null && (behaviorSubject = c0chzLIZIZ.LJII) != null && (disposableSubscribe = behaviorSubject.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 378), 180))) != null) {
            this.d.add(disposableSubscribe);
        }
    }

    public final void Ig(long j) {
        Single<C12M5<IPlayModeInfoResponse>> singleFetchPlayModeInfo = ((LinkApi) LiveClient.get().getService(LinkApi.class)).fetchPlayModeInfo(j, true);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(singleFetchPlayModeInfo.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 376), 180), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 377), 180)), this.d);
    }

    public final void Lg(boolean z) {
        InterfaceC312270C5u value;
        C312290C5w c312290C5wLJJIII;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ = C309360Bxj.LJI(this).LJJ();
        if (interfaceC1702406epLJJ != null && (value = interfaceC1702406epLJJ.getValue()) != null && (c312290C5wLJJIII = value.LJJIII()) != null) {
            ArrayList arrayList = new ArrayList();
            List<Integer> list = c312290C5wLJJIII.LIZJ;
            if (list != null) {
                arrayList.addAll(list);
            }
            if (z) {
                if (!arrayList.contains(13)) {
                    arrayList.add(13);
                }
            } else if (arrayList.contains(13)) {
                arrayList.remove((Object) 13);
            }
            c312290C5wLJJIII.LIZJ = arrayList;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) throws JSONException {
        EnlargeGuestInfo enlargeGuestInfo;
        EnlargeGuestInfo enlargeGuestInfo2;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        EnlargeGuestInfo enlargeGuestInfo3;
        EnlargeGuestInfo enlargeGuestInfo4;
        if (iMessage instanceof ILinkmicEnlargeGuestMessage) {
            ILinkmicEnlargeGuestMessage iLinkmicEnlargeGuestMessage = (ILinkmicEnlargeGuestMessage) iMessage;
            int msg_type = iLinkmicEnlargeGuestMessage.getMsg_type();
            C300510BjS c300510BjS = null;
            numValueOf = null;
            Integer numValueOf = null;
            numValueOf = null;
            Integer numValueOf2 = null;
            if (msg_type == ILinkmicEnlargeGuestMessage.LinkmicEnlargeGuestMessageType.EnlargeGuestMessageType_TurnOn.ordinal()) {
                C300510BjS c300510BjS2 = this.b;
                if (c300510BjS2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mDataContext");
                    c300510BjS2 = null;
                }
                c300510BjS2.al1().setValue(Boolean.TRUE);
                LinkmicEnlargeGuestTurnOnContent turn_on_content = iLinkmicEnlargeGuestMessage.getTurn_on_content();
                if (turn_on_content != null && (enlargeGuestInfo4 = turn_on_content.getEnlargeGuestInfo()) != null) {
                    C300510BjS c300510BjS3 = this.b;
                    if (c300510BjS3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mDataContext");
                        c300510BjS3 = null;
                    }
                    c300510BjS3.Zk1().setValue(enlargeGuestInfo4);
                }
                long messageId = iLinkmicEnlargeGuestMessage.getMessageId();
                LinkmicEnlargeGuestTurnOnContent turn_on_content2 = iLinkmicEnlargeGuestMessage.getTurn_on_content();
                if (turn_on_content2 != null && (enlargeGuestInfo3 = turn_on_content2.getEnlargeGuestInfo()) != null) {
                    numValueOf = Integer.valueOf(enlargeGuestInfo3.getEnlargeGuestType());
                }
                Kg(messageId, numValueOf, "turn_on");
                C0CAV c0cavJg = Jg();
                if (c0cavJg != null) {
                    c0cavJg.d(13);
                }
                long messageId2 = iLinkmicEnlargeGuestMessage.getMessageId();
                DataCenter dataCenter = this.dataCenter;
                if (dataCenter != null && DataCenterMiddlewareExKt.isMiddlewareAnchor(dataCenter, false) && (room = C309360Bxj.LJIIJJI(this).getRoom()) != null && (value = room.getValue()) != null && value.isLiveTypeAudio()) {
                    TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
                    JSONObject jSONObject = new JSONObject();
                    talkRoomBusinessFullLinkMonitor.getClass();
                    TalkRoomBusinessFullLinkMonitor.LIZ(messageId2, jSONObject);
                }
                Lg(true);
                return;
            }
            if (msg_type == ILinkmicEnlargeGuestMessage.LinkmicEnlargeGuestMessageType.EnlargeGuestMessageType_ChangeUser.ordinal()) {
                C300510BjS c300510BjS4 = this.b;
                if (c300510BjS4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mDataContext");
                    c300510BjS4 = null;
                }
                c300510BjS4.al1().setValue(Boolean.TRUE);
                LinkmicEnlargeGuestChangeUserContent change_user_content = iLinkmicEnlargeGuestMessage.getChange_user_content();
                if (change_user_content != null && (enlargeGuestInfo2 = change_user_content.getEnlargeGuestInfo()) != null) {
                    C300510BjS c300510BjS5 = this.b;
                    if (c300510BjS5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mDataContext");
                        c300510BjS5 = null;
                    }
                    c300510BjS5.Zk1().setValue(enlargeGuestInfo2);
                }
                long messageId3 = iLinkmicEnlargeGuestMessage.getMessageId();
                LinkmicEnlargeGuestChangeUserContent change_user_content2 = iLinkmicEnlargeGuestMessage.getChange_user_content();
                if (change_user_content2 != null && (enlargeGuestInfo = change_user_content2.getEnlargeGuestInfo()) != null) {
                    numValueOf2 = Integer.valueOf(enlargeGuestInfo.getEnlargeGuestType());
                }
                Kg(messageId3, numValueOf2, "change_user");
                return;
            }
            if (msg_type != ILinkmicEnlargeGuestMessage.LinkmicEnlargeGuestMessageType.EnlargeGuestMessageType_TurnOff.ordinal()) {
                return;
            }
            C300510BjS c300510BjS6 = this.b;
            if (c300510BjS6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDataContext");
                c300510BjS6 = null;
            }
            c300510BjS6.al1().setValue(Boolean.FALSE);
            C300510BjS c300510BjS7 = this.b;
            if (c300510BjS7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDataContext");
            } else {
                c300510BjS = c300510BjS7;
            }
            InterfaceC1162204Zt<EnlargeGuestInfo> interfaceC1162204ZtZk1 = c300510BjS.Zk1();
            InterfaceC21248317yo interfaceC21248317yoLIZLLL = C21248617yr.LIZLLL(EnlargeGuestInfo.class);
            EnlargeGuestInfo.EnlargeGuestType enlargeGuestType = EnlargeGuestInfo.EnlargeGuestType.EnlargeGuestType_Unkown;
            ((EnlargeGuestInfo) interfaceC21248317yoLIZLLL).setEnlargeGuestType(enlargeGuestType.ordinal());
            interfaceC1162204ZtZk1.setValue(interfaceC21248317yoLIZLLL);
            Kg(iLinkmicEnlargeGuestMessage.getMessageId(), Integer.valueOf(enlargeGuestType.ordinal()), "turn_off");
            C0CAV c0cavJg2 = Jg();
            if (c0cavJg2 != null) {
                c0cavJg2.d(13);
            }
            Lg(false);
        }
    }

    public static void Kg(long j, Integer num, String msgType) throws JSONException {
        TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
        Intrinsics.checkNotNullParameter(msgType, "msgType");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("msg_id", j);
        jSONObject.put("msg_type", msgType);
        jSONObject.put("enlarge_guest_type", num);
        if (Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE) || ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isAudienceLinkEngineOn()) {
            C0CKT.LJIJJ(LinkMonitorData.ReceiveEnlargeGuestMessageMonitorData, jSONObject, 0, null, false, 28);
        }
    }
}
