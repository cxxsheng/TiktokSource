package com.bytedance.android.live.liveinteract.manager;

import X.AbstractC313110C9a;
import X.C0C92;
import X.C0C9G;
import X.C0C9Z;
import X.C0CA0;
import X.C0CAH;
import X.C0CB7;
import X.C0CLA;
import X.C0Q6Z;
import X.C12M5;
import X.C1637570sbg;
import X.C21248617yr;
import X.C300510BjS;
import X.C307660Buz;
import X.C309300Bxd;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C310350BzK;
import X.C313120C9b;
import X.C313330C9w;
import X.C316200CKx;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC313210C9k;
import X.InterfaceC313280C9r;
import X.InterfaceC313400CAd;
import X.InterfaceC316030CKg;
import X.InterfaceC316100CKn;
import Y.AConsumerS94S0100000_6;
import Y.AObjectS146S0100000_6;
import android.text.TextUtils;
import android.view.SurfaceView;
import android.view.TextureView;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.manager.MultiLinkAdminManager;
import com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAudienceApi;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livesdk.chatroom.model.IJoinChannelResult;
import com.bytedance.android.livesdk.chatroom.model.ILockPositionData;
import com.bytedance.android.livesdk.chatroom.model.LinkFinishResult;
import com.bytedance.android.livesdk.chatroom.model.interact.EnlargeGuestInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.EnlargeGuestInfoKt;
import com.bytedance.android.livesdk.chatroom.model.interact.PermitResponse;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.avframework.livestreamv2.core.ILayerControl;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamSycnInfoConfig;
import com.ss.bytertc.engine.data.VideoFrameInfo;
import com.ss.bytertc.engine.type.NetworkDetectionLinkType;
import com.ss.bytertc.engine.type.NetworkQualityStats;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS0S0002100_6;
import kotlin.jvm.internal.ALambdaS23S0200100_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class MultiLinkAdminManager implements InterfaceC313210C9k, OnMessageListener {
    public final C316200CKx a;
    public boolean b;
    public boolean c;
    public String d;
    public final HashSet<String> e;
    public final ArrayList<IBaseUser> f;
    public final HashMap<String, Long> g;
    public final HashMap<String, Long> h;
    public String i;
    public final C0CA0 j;
    public final HashSet<String> k;
    public final C313330C9w l;

    /* renamed from: m, reason: collision with root package name */
    public final CopyOnWriteArrayList<InterfaceC313280C9r> f5911m;
    public final IMessageManager n;
    public final CompositeDisposable o;

    @Override // X.InterfaceC313210C9k
    public final String LIZIZ() {
        return this.d;
    }

    @Override // X.InterfaceC313210C9k
    public final void LJJLIIIJILLIZJL() {
        DataCenter dataCenter;
        boolean zBooleanValue;
        Boolean bool;
        if (C307660Buz.LIZLLL()) {
            C0C9Z c0c9zLIZ = C0C92.LIZ();
            if (c0c9zLIZ != null) {
                dataCenter = c0c9zLIZ.b;
            } else {
                dataCenter = null;
            }
            if (dataCenter != null && (bool = (Boolean) dataCenter.get("cmd_ready_starting_live", (String) Boolean.FALSE)) != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            AObjectS146S0100000_6 aObjectS146S0100000_6 = new AObjectS146S0100000_6(this, 27);
            if (!zBooleanValue) {
                if (dataCenter != null) {
                    dataCenter.observe("cmd_ready_starting_live", aObjectS146S0100000_6);
                    return;
                }
                return;
            } else if (dataCenter != null) {
                dataCenter.removeObserver(aObjectS146S0100000_6);
            }
        }
        this.j.LIZ = System.currentTimeMillis();
        InterfaceC313400CAd interfaceC313400CAd = this.a.a;
        if (interfaceC313400CAd != null) {
            interfaceC313400CAd.LJIJI(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene());
        }
    }

    @Override // X.InterfaceC313210C9k
    public final void LIZ(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.d = uid;
    }

    @Override // X.InterfaceC313210C9k
    public final void LIZJ(InterfaceC313280C9r listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.f5911m.contains(listener)) {
            this.f5911m.remove(listener);
        }
    }

    @Override // X.InterfaceC313210C9k
    public final void LJI(InterfaceC313280C9r listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!this.f5911m.contains(listener)) {
            this.f5911m.add(listener);
        }
    }

    @Override // X.InterfaceC313210C9k
    public final void LIZLLL(String requestFrom) {
        Intrinsics.checkNotNullParameter(requestFrom, "requestFrom");
        if (this.b) {
            return;
        }
        this.b = true;
        this.l.LIZ = System.currentTimeMillis();
        C313330C9w c313330C9w = this.l;
        c313330C9w.getClass();
        c313330C9w.LIZIZ = requestFrom;
        InterfaceC313400CAd interfaceC313400CAd = this.a.a;
        if (interfaceC313400CAd != null) {
            interfaceC313400CAd.LIZLLL(requestFrom, true);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) throws JSONException {
        if ((iMessage instanceof ILinkMicMessageBridge) && ((int) ((C0C9G) iMessage).getType()) == 14) {
            ILinkMicMessageBridge iLinkMicMessageBridge = (ILinkMicMessageBridge) iMessage;
            C0CB7.LIZJ(iLinkMicMessageBridge.getMessageId(), iLinkMicMessageBridge.getFromUserIdStr());
            IBaseUser iBaseUser = (IBaseUser) C21248617yr.LIZLLL(IBaseUser.class);
            iBaseUser.setIdString(iLinkMicMessageBridge.getGetFromUserId());
            iBaseUser.setSecUid(iLinkMicMessageBridge.getSecFromUserId());
            LJJIJLIJ(iBaseUser);
        }
    }

    public final void LJII(String str) throws JSONException {
        IBaseUser iBaseUserO;
        String idString;
        int iZk1;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkUserInfoCenter();
        if (linkUserInfoCenter != null && (iBaseUserO = linkUserInfoCenter.O(str)) != null && (idString = iBaseUserO.getIdString()) != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long l = this.g.get(idString);
            if (l != null) {
                long jLongValue = l.longValue();
                if (jLongValue > 0) {
                    long j = jCurrentTimeMillis - jLongValue;
                    C0C9Z c0c9zLIZ = C0C92.LIZ();
                    if (c0c9zLIZ != null) {
                        iZk1 = c0c9zLIZ.Zk1();
                    } else {
                        iZk1 = 0;
                    }
                    C0CB7.LJJIJ(iZk1, j);
                }
                this.g.remove(idString);
            }
        }
    }

    public MultiLinkAdminManager(C316200CKx rtcManager) {
        IMessageManager iMessageManager;
        Intrinsics.checkNotNullParameter(rtcManager, "rtcManager");
        this.a = rtcManager;
        this.d = "";
        this.e = new HashSet<>();
        this.f = new ArrayList<>();
        this.g = new HashMap<>();
        this.h = new HashMap<>();
        this.i = "";
        this.j = new C0CA0();
        this.k = new HashSet<>();
        this.l = new C313330C9w();
        this.f5911m = new CopyOnWriteArrayList<>();
        DataCenter dataCenter = C309360Bxj.LJIIJ().getDataCenter();
        if (dataCenter != null) {
            iMessageManager = (IMessageManager) dataCenter.get("data_message_manager");
        } else {
            iMessageManager = null;
        }
        this.n = iMessageManager;
        this.o = new CompositeDisposable();
        C0CLA c0cla = new C0CLA() { // from class: X.0C9W
            @Override // X.C0CA4
            public final /* synthetic */ void A2() {
            }

            @Override // X.C0CLA
            public final void A3(ILinkerMessageBridge msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
            }

            @Override // X.InterfaceC316060CKj
            public final void C2(long j, Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }

            @Override // X.InterfaceC313320C9v
            public final void Fb(long j, Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }

            @Override // X.C0CLA
            public final void K9(ILinkMicMessage msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
            }

            @Override // X.InterfaceC316280CLf
            public final void L2(Client client, int i, long j, Object... params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.InterfaceC299950BiY
            public final /* synthetic */ void LLLLL(long j, OperateType operateType, BaseCheckException baseCheckException) {
                C299920BiV.LIZ(operateType, baseCheckException);
            }

            @Override // X.InterfaceC299950BiY
            public final void LLLLLLLLL(long j, OperateType operationType) {
                Intrinsics.checkNotNullParameter(operationType, "operationType");
            }

            @Override // X.InterfaceC316350CLm
            public final void T8(int i, int i2, Exception exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
            }

            @Override // X.C0CLA
            public final void W2(ILinkMicMessageBridge msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
            }

            @Override // X.C0CA3
            public final /* synthetic */ void W4() {
            }

            @Override // X.InterfaceC313320C9v
            public final InterfaceC316240CLb Xa(String liveCoreSetting) {
                Intrinsics.checkNotNullParameter(liveCoreSetting, "liveCoreSetting");
                return null;
            }

            @Override // X.InterfaceC316080CKl
            public final void ab(long j, C12M5 response) {
                Intrinsics.checkNotNullParameter(response, "response");
            }

            @Override // X.InterfaceC313320C9v
            public final void cb(long j, InterfaceC316240CLb client) {
                Intrinsics.checkNotNullParameter(client, "client");
            }

            @Override // X.InterfaceC316060CKj
            public final void e5(long j, C12M5 response) {
                Intrinsics.checkNotNullParameter(response, "response");
            }

            @Override // X.InterfaceC316260CLd
            public final /* synthetic */ void g1(Client client, String str) {
                C0C93.LIZIZ(client, str);
            }

            @Override // X.InterfaceC316350CLm
            public final /* synthetic */ void ha(int i, int i2, int i3) {
            }

            @Override // X.InterfaceC316040CKh
            public final void ja(long j, Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }

            @Override // X.InterfaceC316260CLd
            public final /* synthetic */ void mg(InterfaceC316240CLb interfaceC316240CLb, String str) {
                C0C93.LIZ(interfaceC316240CLb, str);
            }

            @Override // X.InterfaceC316040CKh
            public final void n7(long j, C12M5 response) {
                Intrinsics.checkNotNullParameter(response, "response");
            }

            @Override // X.InterfaceC316260CLd
            public final /* synthetic */ void o0() {
            }

            @Override // X.InterfaceC316080CKl
            public final void oe(long j, Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }

            @Override // X.InterfaceC316290CLg
            public final void p3(long j, Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }

            @Override // X.InterfaceC316260CLd
            public final /* synthetic */ void q0() {
            }

            @Override // X.InterfaceC316290CLg
            public final void q1(long j, Client client) {
                Intrinsics.checkNotNullParameter(client, "client");
            }

            @Override // X.C0CLA
            public final /* synthetic */ void q9() {
            }

            @Override // X.C0CLA
            public final void u(ILinkMicMessageBridge msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
            }

            @Override // X.InterfaceC316280CLf
            public final /* synthetic */ void ue(Client client, int i, long j, Exception exc) {
            }

            @Override // X.C0CLA
            public final void B() {
                Iterator<InterfaceC313280C9r> it = this.a.f5911m.iterator();
                while (it.hasNext()) {
                    it.next().B();
                }
            }

            @Override // X.C0CLA
            public final void LJJJJ() {
                Iterator<InterfaceC313280C9r> it = this.a.f5911m.iterator();
                while (it.hasNext()) {
                    it.next().p4();
                }
            }

            @Override // X.C0CLA
            public final void LLLLLLLZIL() throws JSONException {
                this.a.getClass();
                Iterator<IBaseUser> it = this.a.f.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    IBaseUser next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    this.a.LJJIJLIJ(next);
                }
                this.a.f.clear();
                Iterator<InterfaceC313280C9r> it2 = this.a.f5911m.iterator();
                while (it2.hasNext()) {
                    it2.next().LLLLLLLZIL();
                }
            }

            @Override // X.C0CLA
            public final void LLZLL(C0CLR error) {
                Intrinsics.checkNotNullParameter(error, "error");
                this.a.getClass();
                Iterator<InterfaceC313280C9r> it = this.a.f5911m.iterator();
                while (it.hasNext()) {
                    it.next().LLZLL(error);
                }
            }

            @Override // X.C0CLA
            public final void LLIIII(ILinkMicMessageBridge msg) throws JSONException {
                Intrinsics.checkNotNullParameter(msg, "msg");
                if (!C307660Buz.LIZLLL()) {
                    return;
                }
                if (!this.a.a.isEngineOn()) {
                    this.a.LJJLIIIJILLIZJL();
                }
                if (this.a.h.containsKey(msg.getGetFromUserId())) {
                    this.a.h.put(msg.getFromUserIdStr(), Long.valueOf(System.currentTimeMillis()));
                }
                InteractLinkFullLinkMonitor.LJJIJIIJIL((ILinkMicMessage) msg.castTo(ILinkMicMessage.class));
                long messageId = msg.getMessageId();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("msg_id", Long.valueOf(messageId));
                C0CB7.LJLJJL("anchor_receive_admin_agree_msg", linkedHashMap);
                C0CKR.LJIJJ(msg.getMessageId());
            }

            @Override // X.C0CLA
            public final void LLLZIL(ILinkMicMessageBridge messageBridge) throws JSONException {
                Intrinsics.checkNotNullParameter(messageBridge, "messageBridge");
                C0CB7.LIZIZ(messageBridge.getReplyType(), messageBridge.getMessageId());
                InteractLinkFullLinkMonitor.LJJIJIL((ILinkMicMessage) messageBridge.castTo(ILinkMicMessage.class));
                TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
                ILinkMicMessage iLinkMicMessage = (ILinkMicMessage) messageBridge.castTo(ILinkMicMessage.class);
                talkRoomBusinessFullLinkMonitor.getClass();
                TalkRoomBusinessFullLinkMonitor.LJLI(iLinkMicMessage);
                if (messageBridge.getReplyType() == 1) {
                    if (!this.a.a.isEngineOn() && C307660Buz.LIZLLL()) {
                        this.a.LJJLIIIJILLIZJL();
                        return;
                    }
                    return;
                }
                if (!TextUtils.isEmpty(messageBridge.getReplyPrompts())) {
                    ToastUtil.centerToast(messageBridge.getReplyPrompts());
                } else {
                    ToastUtil.centerToast(R.string.__res_0x7f11a1d8);
                }
            }

            @Override // X.InterfaceC316050CKi
            public final void LLFII(long j, Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                C0CB7.LJJIFFI(System.currentTimeMillis() - this.a.j.LIZ, throwable);
                TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
                long j2 = this.a.j.LIZ;
                talkRoomBusinessFullLinkMonitor.getClass();
                TalkRoomBusinessFullLinkMonitor.LJJJJJ(j2, throwable);
                Iterator<InterfaceC313280C9r> it = this.a.f5911m.iterator();
                while (it.hasNext()) {
                    it.next().LJJJJJL(throwable);
                }
            }

            @Override // X.InterfaceC316050CKi
            public final void LLZZ(long j, C12M5<? extends IJoinChannelResult> response) {
                String strLIZ;
                DataCenter dataCenter2;
                Intrinsics.checkNotNullParameter(response, "response");
                C0C9Z c0c9zLIZ = C0C92.LIZ();
                if (c0c9zLIZ != null && (dataCenter2 = c0c9zLIZ.b) != null) {
                    dataCenter2.lambda$put$1("cmd_interact_state_change", new C304610Bq4(7));
                }
                List<IAnchorLinkUserBridge> linkedUsers = ((IJoinChannelResult) response.LIZJ).getLinkedUsers();
                if (linkedUsers == null || (strLIZ = C266560APz.LIZ(linkedUsers)) == null) {
                    strLIZ = "";
                }
                C0CB7.LJJII(System.currentTimeMillis() - this.a.j.LIZ, ((C0CA8) response.LIZJ).getToken(), Long.valueOf(((IJoinChannelResult) response.LIZJ).getVersion()), strLIZ);
                TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
                long j2 = this.a.j.LIZ;
                talkRoomBusinessFullLinkMonitor.getClass();
                TalkRoomBusinessFullLinkMonitor.LJJJJJL(j2, response);
                this.a.getClass();
                Iterator<InterfaceC313280C9r> it = this.a.f5911m.iterator();
                while (it.hasNext()) {
                    it.next().LJJLIL(response);
                }
            }

            @Override // X.InterfaceC316070CKk
            public final void Z6(long j, Throwable throwable) throws JSONException {
                DataCenter dataCenter2;
                DataCenter dataCenter3;
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                MultiLinkAdminManager multiLinkAdminManager = this.a;
                multiLinkAdminManager.b = false;
                TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
                C313330C9w c313330C9w = multiLinkAdminManager.l;
                long j2 = c313330C9w.LIZ;
                String str = c313330C9w.LIZIZ;
                talkRoomBusinessFullLinkMonitor.getClass();
                TalkRoomBusinessFullLinkMonitor.LJJIIZI(j2, str, throwable);
                C0CB7.LJIILJJIL(System.currentTimeMillis() - this.a.l.LIZ, this.a.l.LIZIZ, throwable);
                ToastUtil.centerToast(R.string.__res_0x7f11a29c);
                ExceptionUtils.handleException(C442650HHg.LIZ(), throwable);
                Iterator<InterfaceC313280C9r> it = this.a.f5911m.iterator();
                while (it.hasNext()) {
                    it.next().LJJJJJ(throwable);
                }
                C0C9Z c0c9zLIZ = C0C92.LIZ();
                if (c0c9zLIZ != null && (dataCenter3 = c0c9zLIZ.b) != null) {
                    dataCenter3.lambda$put$1("cmd_finish_voice_talk_room_result", Boolean.FALSE);
                }
                C0C9Z c0c9zLIZ2 = C0C92.LIZ();
                if (c0c9zLIZ2 != null && (dataCenter2 = c0c9zLIZ2.b) != null) {
                    dataCenter2.lambda$put$1("cmd_finish_video_talk_room_result", Boolean.FALSE);
                }
            }

            @Override // X.InterfaceC316070CKk
            public final void Z1(long j, C12M5<LinkFinishResult> response) throws JSONException {
                DataCenter dataCenter2;
                DataCenter dataCenter3;
                IRoom value;
                Intrinsics.checkNotNullParameter(response, "response");
                MultiLinkAdminManager multiLinkAdminManager = this.a;
                multiLinkAdminManager.b = false;
                TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
                C313330C9w c313330C9w = multiLinkAdminManager.l;
                long j2 = c313330C9w.LIZ;
                String str = c313330C9w.LIZIZ;
                talkRoomBusinessFullLinkMonitor.getClass();
                TalkRoomBusinessFullLinkMonitor.LJJIJ(j2, str, response);
                C0CB7.LJIILL(System.currentTimeMillis() - this.a.l.LIZ, this.a.l.LIZIZ);
                InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
                if (room != null && (value = room.getValue()) != null) {
                    value.setLinkInitResult(null);
                }
                if (!this.a.a.isEngineOn()) {
                    this.a.getClass();
                    C0C7H.LJIIJ().LJIILL(0);
                    DataCenter dataCenter4 = C309360Bxj.LJIIJ().getDataCenter();
                    if (dataCenter4 != null) {
                        dataCenter4.lambda$put$1("cmd_interact_state_change", new C304610Bq4(8));
                    }
                    RxBus.LIZJ().LIZ(new C0BYY(1));
                }
                LinkFinishResult linkFinishResult = response.LIZJ;
                if (linkFinishResult != null) {
                    long totalApplyNum = linkFinishResult.getTotalApplyNum();
                    long totalLinkedNum = linkFinishResult.getTotalLinkedNum();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("total_apply_cnt", String.valueOf(totalApplyNum));
                    linkedHashMap.put("total_link_cnt", String.valueOf(totalLinkedNum));
                    MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_link_data_collection", linkedHashMap, IRoom.class);
                }
                Iterator<InterfaceC313280C9r> it = this.a.f5911m.iterator();
                while (it.hasNext()) {
                    it.next().LJJJJZ();
                }
                C0C9Z c0c9zLIZ = C0C92.LIZ();
                if (c0c9zLIZ != null && (dataCenter3 = c0c9zLIZ.b) != null) {
                    dataCenter3.lambda$put$1("cmd_finish_video_talk_room_result", Boolean.TRUE);
                }
                C0C9Z c0c9zLIZ2 = C0C92.LIZ();
                if (c0c9zLIZ2 != null && (dataCenter2 = c0c9zLIZ2.b) != null) {
                    dataCenter2.lambda$put$1("cmd_finish_voice_talk_room_result", Boolean.TRUE);
                }
            }
        };
        InterfaceC313400CAd interfaceC313400CAd = rtcManager.a;
        if (interfaceC313400CAd != null) {
            interfaceC313400CAd.LJIJJ(c0cla, true);
        }
        rtcManager.LJIILJJIL(new AbstractC313110C9a() { // from class: X.0C9X
            @Override // X.AbstractC313110C9a, X.C0CL2
            public /* bridge */ /* synthetic */ void C7() {
            }

            @Override // X.AbstractC313110C9a, X.C0CL2
            public /* bridge */ /* synthetic */ void E7(int i) {
            }

            @Override // X.AbstractC313110C9a, X.C0CL2, X.C0CL8
            public /* bridge */ /* synthetic */ void LJJJI(String str, ByteBuffer byteBuffer, int i) {
            }

            @Override // X.AbstractC313110C9a, X.C0CL2
            public /* bridge */ /* synthetic */ void LLIZLLLIL(String str, String str2) {
                C0PAR.LIZIZ(str, str2);
            }

            @Override // X.AbstractC313110C9a, X.C0CL2, X.C0CL8
            public /* bridge */ /* synthetic */ void LLJLL(String str) {
            }

            @Override // X.AbstractC313110C9a, X.C0CL2
            public /* bridge */ /* synthetic */ void LLLI(String str, String str2) {
                C0PAR.LIZ(str, str2);
            }

            @Override // X.AbstractC313110C9a, X.C0CL2, X.C0CL8
            public /* bridge */ /* synthetic */ void LLLJL(String str, int i) {
            }

            @Override // X.AbstractC313110C9a, X.C0CL2, X.C0CL8
            public /* bridge */ /* synthetic */ void LLLLLLZ(String str, VideoFrameInfo videoFrameInfo) {
            }

            @Override // X.AbstractC313110C9a, X.C0CL2
            public /* bridge */ /* synthetic */ void LLLLLZ(String str, String str2) {
                C0PAR.LIZJ(str, str2);
            }

            @Override // X.AbstractC313110C9a, X.C0CL2
            public void Nb(int i, String deviceId, int i2) {
                Intrinsics.checkNotNullParameter(deviceId, "deviceId");
            }

            @Override // X.AbstractC313110C9a, X.C0CL2
            public /* bridge */ /* synthetic */ void U5(RemoteStreamKey remoteStreamKey, StreamSycnInfoConfig.SyncInfoStreamType syncInfoStreamType, ByteBuffer byteBuffer) {
                C0PAR.LJ(remoteStreamKey, syncInfoStreamType, byteBuffer);
            }

            @Override // X.AbstractC313110C9a, X.C0CL2
            public void Yd(int i, int i2, String taskId) {
                Intrinsics.checkNotNullParameter(taskId, "taskId");
            }

            @Override // X.AbstractC313110C9a, X.C0CL2
            public void eg(NetworkDetectionLinkType type, int i, int i2, double d, int i3, int i4) {
                Intrinsics.checkNotNullParameter(type, "type");
            }

            @Override // X.AbstractC313110C9a, X.C0CL2
            public /* bridge */ /* synthetic */ void i4() {
                C0C8Z.LJIJI(this);
            }

            @Override // X.AbstractC313110C9a, X.C0CL2
            /* renamed from: if */
            public /* bridge */ /* synthetic */ void mo7if(NetworkQualityStats networkQualityStats, NetworkQualityStats[] networkQualityStatsArr) {
                C0PAR.LIZLLL(networkQualityStats, networkQualityStatsArr);
            }

            @Override // X.AbstractC313110C9a, X.C0CL2
            public void n6(String interactId, int i) {
                Intrinsics.checkNotNullParameter(interactId, "interactId");
            }

            @Override // X.AbstractC313110C9a, X.C0CL2, X.C0CL8
            public void onFirstRemoteAudioFrame(String str) throws JSONException {
                IBaseUser iBaseUserO;
                String idString;
                int iZk1;
                ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkUserInfoCenter();
                if (linkUserInfoCenter != null && (iBaseUserO = linkUserInfoCenter.O(str)) != null && (idString = iBaseUserO.getIdString()) != null) {
                    MultiLinkAdminManager multiLinkAdminManager = this.a;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Long l = multiLinkAdminManager.h.get(idString);
                    if (l != null) {
                        long jLongValue = l.longValue();
                        if (jLongValue > 0) {
                            long j = jCurrentTimeMillis - jLongValue;
                            C0C9Z c0c9zLIZ = C0C92.LIZ();
                            if (c0c9zLIZ != null) {
                                iZk1 = c0c9zLIZ.Zk1();
                            } else {
                                iZk1 = 0;
                            }
                            C0CKR.LJJII(iZk1, j, multiLinkAdminManager.i);
                        }
                        multiLinkAdminManager.h.remove(idString);
                        multiLinkAdminManager.i = "";
                    }
                }
            }

            @Override // X.AbstractC313110C9a, X.C0CL2, X.C0CL8
            public void LJIJI(String str, TextureView textureView, int i, int i2) throws JSONException {
                this.a.LJII(str);
            }

            @Override // X.AbstractC313110C9a, X.C0CL2, X.C0CL8
            public void LJIJJ(String str, SurfaceView surfaceView, int i, int i2) throws JSONException {
                this.a.LJII(str);
            }

            @Override // X.AbstractC313110C9a, X.C0CL2, X.C0CL8
            public void LJZ(String str, ILayerControl.ILayer iLayer, int i, int i2) throws JSONException {
                this.a.LJII(str);
            }
        });
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.LINK_MIC.getKey(), this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.0C9U] */
    public final void LJIIIIZZ(final IBaseUser iBaseUser) throws JSONException {
        IRoom value;
        InterfaceC316030CKg interfaceC316030CKgLJIIJ;
        long id;
        if (this.e.contains(iBaseUser.getIdString())) {
            ToastUtil.centerToast(R.string.__res_0x7f11a71c);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("permit request already sent for ");
            sb.append(iBaseUser.getIdString());
            ALogger.e("ttlive_link", StringBuilderCache.release(sb));
            return;
        }
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        this.e.add(iBaseUser.getIdString());
        final long jCurrentTimeMillis = System.currentTimeMillis();
        InteractLinkFullLinkMonitor.LJJIIZI(iBaseUser.getIdString(), iBaseUser.getSecUid());
        InterfaceC313400CAd interfaceC313400CAd = this.a.a;
        if (interfaceC313400CAd != null && (interfaceC316030CKgLJIIJ = interfaceC313400CAd.LJIIJ()) != 0) {
            if (value != null) {
                id = value.getId();
            } else {
                id = 0;
            }
            interfaceC316030CKgLJIIJ.LJJI(id, iBaseUser.getIdString(), iBaseUser.getSecUid(), new C0CAH() { // from class: X.0C9U
                @Override // X.C0CAH
                public final void LIZIZ(long j, Throwable throwable) throws JSONException {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    this.LIZ.e.remove(iBaseUser.getIdString());
                    InteractLinkFullLinkMonitor.LJJIJ(iBaseUser.getIdString(), j, iBaseUser.getSecUid(), throwable);
                    String idString = iBaseUser.getIdString();
                    MultiLinkAdminManager multiLinkAdminManager = this.LIZ;
                    long j2 = jCurrentTimeMillis;
                    multiLinkAdminManager.getClass();
                    C0CB7.LJJLIIIJ(System.currentTimeMillis() - j2, idString, throwable);
                    TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
                    String idString2 = iBaseUser.getIdString();
                    String secUid = iBaseUser.getSecUid();
                    long j3 = jCurrentTimeMillis;
                    talkRoomBusinessFullLinkMonitor.getClass();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("target_user_id", idString2);
                    jSONObject.put("target_sec_user_id", secUid);
                    TalkRoomBusinessFullLinkMonitor.LJJLI(LinkMonitorData.PermitApiMonitorData, TalkRoomBusinessFullLinkMonitor.LJIIIZ(j3), throwable, jSONObject);
                    CopyOnWriteArrayList<InterfaceC313280C9r> copyOnWriteArrayList = this.LIZ.f5911m;
                    IBaseUser iBaseUser2 = iBaseUser;
                    Iterator<InterfaceC313280C9r> it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        it.next().LJIILIIL(iBaseUser2.getIdString(), throwable);
                    }
                }

                @Override // X.C0CAH
                public final void LIZ(long j, C12M5<PermitResponse> response) throws JSONException {
                    Intrinsics.checkNotNullParameter(response, "response");
                    this.LIZ.e.remove(iBaseUser.getIdString());
                    InteractLinkFullLinkMonitor.LJJIJIIJI(iBaseUser.getIdString(), iBaseUser.getSecUid(), j, response.logId, response.LIZJ);
                    String idString = iBaseUser.getIdString();
                    MultiLinkAdminManager multiLinkAdminManager = this.LIZ;
                    long j2 = jCurrentTimeMillis;
                    multiLinkAdminManager.getClass();
                    C0CB7.LJJLIIIIJ(System.currentTimeMillis() - j2, idString);
                    TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
                    String idString2 = iBaseUser.getIdString();
                    String secUid = iBaseUser.getSecUid();
                    long j3 = jCurrentTimeMillis;
                    talkRoomBusinessFullLinkMonitor.getClass();
                    TalkRoomBusinessFullLinkMonitor.LJJLIIIJLJLI(j3, response, idString2, secUid);
                    CopyOnWriteArrayList<InterfaceC313280C9r> copyOnWriteArrayList = this.LIZ.f5911m;
                    IBaseUser iBaseUser2 = iBaseUser;
                    Iterator<InterfaceC313280C9r> it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        it.next().onPermitSuccess(iBaseUser2.getIdString());
                    }
                    C0C58.LJIIL().LJJI = response.LIZJ.getRemoteLinkerSessionId();
                    IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
                    if (iKtvService != null) {
                        iKtvService.onPermitSuccess(iBaseUser.getIdString());
                    }
                }
            });
            return;
        }
        ALogger.e("ttlive_link", "permit while link service is null");
    }

    @Override // X.InterfaceC313210C9k
    public final void invite(C313120C9b inviteParams) throws JSONException {
        long roomId;
        int iIntValue;
        Intrinsics.checkNotNullParameter(inviteParams, "inviteParams");
        if (this.k.contains(inviteParams.LIZIZ())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invite request already sent for ");
            sb.append(inviteParams.LIZIZ());
            ALogger.e("ttlive_link", StringBuilderCache.release(sb));
            return;
        }
        this.k.add(inviteParams.LIZIZ());
        long jCurrentTimeMillis = System.currentTimeMillis();
        InteractLinkFullLinkMonitor.LJIIJJI(inviteParams.LIZIZ(), inviteParams.LIZ());
        LinkAudienceApi linkAudienceApi = (LinkAudienceApi) LiveClient.get().getService(LinkAudienceApi.class);
        IRoom iRoom = inviteParams.LIZ;
        if (iRoom != null) {
            roomId = iRoom.getRoomId();
        } else {
            roomId = 0;
        }
        String strLIZIZ = inviteParams.LIZIZ();
        String strLIZIZ2 = inviteParams.LIZIZ();
        String string = new JSONArray((Collection) CollectionsKt__CollectionsJVMKt.listOf(inviteParams.LIZIZ())).toString();
        String string2 = new JSONArray((Collection) CollectionsKt__CollectionsJVMKt.listOf(inviteParams.LIZIZ())).toString();
        int i = inviteParams.LIZJ;
        int i2 = inviteParams.LIZLLL;
        int i3 = inviteParams.LJ;
        long j = inviteParams.LJI;
        Integer num = inviteParams.LJII;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        Disposable disposableSubscribe = linkAudienceApi.invite(roomId, strLIZIZ, strLIZIZ2, string, string2, i, i2, 0, i3, j, iIntValue).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS23S0200100_6(this, inviteParams, jCurrentTimeMillis, 10), 115), new AConsumerS94S0100000_6((Function1) new ALambdaS23S0200100_6(this, inviteParams, jCurrentTimeMillis, 11), 115));
        if (disposableSubscribe != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.o);
        }
    }

    @Override // X.InterfaceC313210C9k
    public final void LJJIJLIJ(IBaseUser iBaseUser) throws JSONException {
        LiveMode streamType;
        IRoom value;
        if (iBaseUser == null) {
            return;
        }
        if (C307660Buz.LIZLLL()) {
            InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
            if (room != null && (value = room.getValue()) != null) {
                streamType = value.getStreamType();
            } else {
                streamType = null;
            }
            if (streamType == LiveMode.VIDEO && C0Q6Z.LIZ()) {
                if (!this.a.isEngineOn()) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    this.g.put(iBaseUser.getIdString(), Long.valueOf(jCurrentTimeMillis));
                    this.h.put(iBaseUser.getIdString(), Long.valueOf(jCurrentTimeMillis));
                    this.i = "apply";
                    C0C9Z c0c9zLIZ = C0C92.LIZ();
                    if (c0c9zLIZ != null && c0c9zLIZ.isAnchor()) {
                        LJJLIIIJILLIZJL();
                    }
                }
                LJIIIIZZ(iBaseUser);
                return;
            }
            if (!this.a.isEngineOn()) {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                this.g.put(iBaseUser.getIdString(), Long.valueOf(jCurrentTimeMillis2));
                this.h.put(iBaseUser.getIdString(), Long.valueOf(jCurrentTimeMillis2));
                this.i = "apply";
                Iterator<IBaseUser> it = this.f.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (true) {
                    if (it.hasNext()) {
                        IBaseUser next = it.next();
                        Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                        IBaseUser iBaseUser2 = next;
                        if (Intrinsics.areEqual(iBaseUser.getSecUid(), iBaseUser2.getSecUid()) && Intrinsics.areEqual(iBaseUser2.getIdString(), iBaseUser.getIdString())) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("user already in permitting list ");
                            sb.append(iBaseUser.getIdString());
                            ALogger.e("ttlive_link", StringBuilderCache.release(sb));
                            break;
                        }
                    } else {
                        this.f.add(iBaseUser);
                        break;
                    }
                }
                LJJLIIIJILLIZJL();
                return;
            }
        }
        this.h.put(iBaseUser.getIdString(), Long.valueOf(System.currentTimeMillis()));
        this.i = "apply";
        LJIIIIZZ(iBaseUser);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0C9Y] */
    @Override // X.InterfaceC313210C9k
    public final void LJFF(final IBaseUser targetUser, String requestFrom) throws JSONException {
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        InterfaceC316030CKg interfaceC316030CKgLJIIJ;
        InterfaceC1162204Zt<EnlargeGuestInfo> interfaceC1162204ZtZk1;
        EnlargeGuestInfo value2;
        List<String> enlargedUserIdList;
        Intrinsics.checkNotNullParameter(targetUser, "targetUser");
        Intrinsics.checkNotNullParameter(requestFrom, "requestFrom");
        if (!this.c && (room = C309360Bxj.LJIIJ().getRoom()) != null && (value = room.getValue()) != null) {
            final String applicantId = targetUser.getIdString();
            final String secUid = targetUser.getSecUid();
            if (this.a.a != null) {
                this.c = true;
                final long jCurrentTimeMillis = System.currentTimeMillis();
                InteractLinkFullLinkMonitor.LJIIZILJ(applicantId);
                if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getMultiLinkBridgeService() != null) {
                    C310350BzK c310350BzK = TalkRoomLogUtils.LIZJ;
                    if (c310350BzK.LIZ == 26) {
                        C300510BjS.d.getClass();
                        C300510BjS c300510BjSLIZLLL = C309300Bxd.LIZLLL();
                        if (c300510BjSLIZLLL != null && (interfaceC1162204ZtZk1 = c300510BjSLIZLLL.Zk1()) != null && (value2 = interfaceC1162204ZtZk1.getValue()) != null && (enlargedUserIdList = EnlargeGuestInfoKt.getEnlargedUserIdList(value2)) != null) {
                            c310350BzK.LIZJ = enlargedUserIdList;
                        }
                    }
                }
                InterfaceC313400CAd interfaceC313400CAd = this.a.a;
                if (interfaceC313400CAd != null && (interfaceC316030CKgLJIIJ = interfaceC313400CAd.LJIIJ()) != 0) {
                    interfaceC316030CKgLJIIJ.LJIL(value.getId(), applicantId, secUid, new InterfaceC316100CKn() { // from class: X.0C9Y
                        @Override // X.InterfaceC316100CKn
                        public final void LIZ(AbstractC19783912Ly response) throws JSONException {
                            Intrinsics.checkNotNullParameter(response, "response");
                            MultiLinkAdminManager multiLinkAdminManager = this.LIZ;
                            multiLinkAdminManager.c = false;
                            String str = applicantId;
                            multiLinkAdminManager.d = str;
                            InteractLinkFullLinkMonitor.LJIJI(System.currentTimeMillis() - jCurrentTimeMillis, str, response.logId);
                            TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
                            String str2 = applicantId;
                            String str3 = secUid;
                            long j = jCurrentTimeMillis;
                            String str4 = response.logId;
                            talkRoomBusinessFullLinkMonitor.getClass();
                            TalkRoomBusinessFullLinkMonitor.LJJJJLI(j, str2, str3, str4);
                            String targetId = applicantId;
                            Intrinsics.checkNotNullParameter(targetId, "targetId");
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            linkedHashMap.put("target_user_id", targetId);
                            C0CB7.LJLJJL("kickout_audience_success", linkedHashMap);
                            CopyOnWriteArrayList<InterfaceC313280C9r> copyOnWriteArrayList = this.LIZ.f5911m;
                            IBaseUser iBaseUser = targetUser;
                            Iterator<InterfaceC313280C9r> it = copyOnWriteArrayList.iterator();
                            while (it.hasNext()) {
                                it.next().Ia(iBaseUser);
                            }
                        }

                        @Override // X.InterfaceC316100CKn
                        public final void LIZIZ(Throwable throwable) throws JSONException {
                            Intrinsics.checkNotNullParameter(throwable, "throwable");
                            this.LIZ.c = false;
                            InteractLinkFullLinkMonitor.LJIJ(System.currentTimeMillis() - jCurrentTimeMillis, applicantId, throwable);
                            TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
                            String str = applicantId;
                            String str2 = secUid;
                            long j = jCurrentTimeMillis;
                            talkRoomBusinessFullLinkMonitor.getClass();
                            TalkRoomBusinessFullLinkMonitor.LJJJJL(str, j, str2, throwable);
                            String targetId = applicantId;
                            Intrinsics.checkNotNullParameter(targetId, "targetId");
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            linkedHashMap.put("target_user_id", targetId);
                            C0CB7.LJJLI(throwable, linkedHashMap);
                            C0CB7.LJLJJL("kickout_audience_failed", linkedHashMap);
                            CopyOnWriteArrayList<InterfaceC313280C9r> copyOnWriteArrayList = this.LIZ.f5911m;
                            IBaseUser iBaseUser = targetUser;
                            Iterator<InterfaceC313280C9r> it = copyOnWriteArrayList.iterator();
                            while (it.hasNext()) {
                                it.next().Je(iBaseUser, throwable);
                            }
                        }
                    });
                }
            } else {
                this.c = false;
                ALogger.e("ttlive_link", "kickOut while link service is null");
            }
            if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getMultiLinkBridgeService() != null) {
                Intrinsics.checkNotNullParameter(applicantId, "applicantId");
                TalkRoomLogUtils.LJI(applicantId, "anchor", C309430Bxq.LJJLIIIJJI(applicantId));
            }
        }
    }

    @Override // X.InterfaceC313210C9k
    public final void LJ(int i, int i2, long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Single<C12M5<ILockPositionData>> singleLockPostion = ((LinkApi) LiveClient.get().getService(LinkApi.class)).lockPostion(j, i, i2);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.o.add(singleLockPostion.compose(new C945080aal()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS0S0002100_6(i, i2, jCurrentTimeMillis, 0), 115), new AConsumerS94S0100000_6((Function1) new ALambdaS0S0002100_6(i, i2, jCurrentTimeMillis, 1), 115)));
    }
}
