package X;

import O.O;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.message.guestlink.ILinkmicGuestLinkMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkApplyType;
import com.bytedance.android.live.liveinteract.component.api.multilink.dynamiclink.MultiLinkHybGuestLinkCBEvent;
import com.bytedance.android.live.liveinteract.component.api.multilink.dynamiclink.MultiLinkHybGuestLinkChangeAction;
import com.bytedance.android.live.liveinteract.component.api.multilink.dynamiclink.MultiLinkHybLinkCallScene;
import com.bytedance.android.live.liveinteract.component.api.multilink.dynamiclink.MultiLinkHybMainLinkCBEvent;
import com.bytedance.android.live.liveinteract.component.api.multilink.dynamiclink.MultiLinkHybMainLinkChangeAction;
import com.bytedance.android.live.liveinteract.component.api.multilink.dynamiclink.MultiLinkHybMediaCBEvent;
import com.bytedance.android.live.liveinteract.component.api.multilink.dynamiclink.MultiLinkHybMediaChangeAction;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livesdk.chatroom.model.IApplyResult;
import com.bytedance.android.livesdk.chatroom.model.IJoinChannelResult;
import com.bytedance.android.livesdk.chatroom.model.ILeaveChannelResponse;
import com.bytedance.android.livesdk.chatroom.model.LinkFinishResult;
import com.bytedance.android.livesdk.chatroom.model.interact.IAudienceLinkReplyResult;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdk.multilink.base.model.guestlink.IGuestLinkEnterChannelResponse;
import com.bytedance.android.livesdk.multilink.base.model.guestlink.IGuestLinkJoinLinkedChannelResponse;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PCD, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PCD implements InterfaceC312040C4x {
    public static final /* synthetic */ int LJ = 0;
    public final C0C8G LIZ;
    public C0PMT LIZIZ;
    public C647740PMb LIZJ;
    public CompositeDisposable LIZLLL;

    static {
        new C295700Bbh();
    }

    public final void LIZJ() {
        C0C8G c0c8g;
        InterfaceC313400CAd interfaceC313400CAdMw;
        C0C8G c0c8g2;
        InterfaceC299080Bh9 interfaceC299080Bh9DD;
        C0PMT c0pmt = this.LIZIZ;
        if (c0pmt != null && (c0c8g2 = this.LIZ) != null && (interfaceC299080Bh9DD = c0c8g2.DD()) != null) {
            interfaceC299080Bh9DD.LIZJ(c0pmt);
        }
        this.LIZIZ = null;
        C647740PMb c647740PMb = this.LIZJ;
        if (c647740PMb != null && (c0c8g = this.LIZ) != null && (interfaceC313400CAdMw = c0c8g.mw()) != null) {
            interfaceC313400CAdMw.LJIJ(c647740PMb);
        }
        this.LIZJ = null;
        CompositeDisposable compositeDisposable = this.LIZLLL;
        if (compositeDisposable != null) {
            compositeDisposable.clear();
        }
        this.LIZLLL = null;
        ALogger.i("HybLinkManager", "onDestroy");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [X.0PMb] */
    /* JADX WARN: Type inference failed for: r1v6, types: [X.0PMT] */
    public final void LIZLLL() {
        InterfaceC313400CAd interfaceC313400CAdMw;
        InterfaceC299080Bh9 interfaceC299080Bh9DD;
        ALogger.i("HybLinkManager", "onInit");
        C0PMT c0pmt = this.LIZIZ;
        C0PMT c0pmt2 = c0pmt;
        if (c0pmt == null) {
            c0pmt2 = new C299350Bha() { // from class: X.0PMT
                @Override // X.C299350Bha, X.InterfaceC299490Bho
                public final void LJI(ILinkmicGuestLinkMessage msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                }

                @Override // X.C299350Bha, X.InterfaceC299510Bhq
                public final void LJFF() {
                    LJJI(MultiLinkHybGuestLinkCBEvent.RtcRoomInitFailCB, new JsonObject());
                }

                @Override // X.C299350Bha, X.InterfaceC299510Bhq
                public final void LJIIIZ() {
                    LJJI(MultiLinkHybGuestLinkCBEvent.RtcRoomBothJoinSuccCB, new JsonObject());
                }

                @Override // X.C299350Bha, X.InterfaceC299510Bhq
                public final void LJIJ() {
                    LJJI(MultiLinkHybGuestLinkCBEvent.RtcRoomSelfConnLostOrFailCB, new JsonObject());
                }

                @Override // X.C299350Bha, X.InterfaceC299550Bhu
                public final void onCountDownEnd() {
                    LJJI(MultiLinkHybGuestLinkCBEvent.RtcCallCountDownEndCB, new JsonObject());
                }

                @Override // X.C299350Bha, X.InterfaceC299510Bhq
                public final void onInitSuccess() {
                    LJJI(MultiLinkHybGuestLinkCBEvent.RtcRoomInitSuccCB, new JsonObject());
                }

                @Override // X.C299350Bha, X.InterfaceC299510Bhq
                public final void LJIJJ(String rtcRoomId) {
                    Intrinsics.checkNotNullParameter(rtcRoomId, "rtcRoomId");
                    LJJI(MultiLinkHybGuestLinkCBEvent.RtcRoomSelfLeaveSuccCB, new JsonObject());
                }

                @Override // X.C299350Bha, X.InterfaceC299510Bhq
                public final void LIZ(String str) {
                    JsonObject jsonObject = new JsonObject();
                    if (str == null) {
                        str = "";
                    }
                    jsonObject.addProperty("rtc_user_id", str);
                    LJJI(MultiLinkHybGuestLinkCBEvent.RtcRoomRemoteUserJoinedCB, jsonObject);
                }

                @Override // X.C299350Bha
                public final void LJIL(int i) {
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("error_code", Integer.valueOf(i));
                    LJJI(MultiLinkHybGuestLinkCBEvent.RtcRoomSelfLeaveFailCB, jsonObject);
                }

                @Override // X.C299350Bha
                public final void LJJ(int i) {
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("error_code", Integer.valueOf(i));
                    LJJI(MultiLinkHybGuestLinkCBEvent.RtcRoomSelfRtcErrCB, jsonObject);
                }

                @Override // X.C299350Bha, X.InterfaceC299510Bhq
                public final void LIZJ(String rtcRoomId, String rtcUserId) {
                    Intrinsics.checkNotNullParameter(rtcRoomId, "rtcRoomId");
                    Intrinsics.checkNotNullParameter(rtcUserId, "rtcUserId");
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("rtc_room_id", rtcRoomId);
                    jsonObject.addProperty("rtc_user_id", rtcUserId);
                    LJJI(MultiLinkHybGuestLinkCBEvent.RtcRoomSelfJoinSuccCB, jsonObject);
                }

                @Override // X.C299350Bha, X.InterfaceC299510Bhq
                public final void LJIIL(String rtcRoomId, int i) {
                    Intrinsics.checkNotNullParameter(rtcRoomId, "rtcRoomId");
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("error_code", Integer.valueOf(i));
                    LJJI(MultiLinkHybGuestLinkCBEvent.RtcRoomSelfJoinFailCB, jsonObject);
                }

                @Override // X.C299350Bha, X.InterfaceC299670Bi6
                public final void LJIILJJIL(long j, C12M5<? extends C2521009nZ> response) {
                    Intrinsics.checkNotNullParameter(response, "response");
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("duration", Long.valueOf(j));
                    LJJI(MultiLinkHybGuestLinkCBEvent.OnlookerLeaveChannelSuccCB, jsonObject);
                }

                @Override // X.C299350Bha, X.InterfaceC299550Bhu
                public final void LJIILL(long j, long j2) {
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("duration", Long.valueOf(j));
                    jsonObject.addProperty("remain_time", Long.valueOf(j2));
                    LJJI(MultiLinkHybGuestLinkCBEvent.RtcCallCountDownUpdateCB, jsonObject);
                }

                @Override // X.C299350Bha, X.InterfaceC299510Bhq
                public final void LJIIZILJ(String str, int i) {
                    JsonObject jsonObject = new JsonObject();
                    if (str == null) {
                        str = "";
                    }
                    jsonObject.addProperty("rtc_user_id", str);
                    jsonObject.addProperty("reason_code", Integer.valueOf(i));
                    LJJI(MultiLinkHybGuestLinkCBEvent.RtcRoomRemoteUserLeavedCB, jsonObject);
                }

                public static void LJJI(MultiLinkHybGuestLinkCBEvent multiLinkHybGuestLinkCBEvent, JsonObject jsonObject) {
                    InterfaceC314510CEk interfaceC314510CEkDynamicService;
                    JsonObject jsonObjectLIZ = C0PMW.LIZ(new C0PMX(MultiLinkHybLinkCallScene.GuestLinkControl, multiLinkHybGuestLinkCBEvent, jsonObject));
                    IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                    if (iInteractService != null && (interfaceC314510CEkDynamicService = iInteractService.dynamicService()) != null) {
                        interfaceC314510CEkDynamicService.X3("root", jsonObjectLIZ, "link_service_event", false);
                    }
                }

                @Override // X.C299350Bha, X.InterfaceC299660Bi5
                public final void LJIILIIL(long j, Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("duration", Long.valueOf(j));
                    jsonObject.addProperty("error_msg", throwable.getMessage());
                    LJJI(MultiLinkHybGuestLinkCBEvent.OwnerFinishChannelFailCB, jsonObject);
                }

                @Override // X.C299350Bha, X.InterfaceC299670Bi6
                public final void LJIILLIIL(long j, Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("duration", Long.valueOf(j));
                    jsonObject.addProperty("error_msg", throwable.getMessage());
                    LJJI(MultiLinkHybGuestLinkCBEvent.OnlookerLeaveChannelFailCB, jsonObject);
                }

                @Override // X.C299350Bha, X.InterfaceC299570Bhw
                public final void LLFII(long j, Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("duration", Long.valueOf(j));
                    jsonObject.addProperty("error_msg", throwable.getMessage());
                    LJJI(MultiLinkHybGuestLinkCBEvent.OwnerJoinChannelFailCB, jsonObject);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.C299350Bha, X.InterfaceC299570Bhw
                public final void LLZZ(long j, C12M5<? extends IGuestLinkJoinLinkedChannelResponse> response) {
                    Intrinsics.checkNotNullParameter(response, "response");
                    try {
                        JsonObject jsonObject = new JsonObject();
                        jsonObject.addProperty("duration", Long.valueOf(j));
                        jsonObject.addProperty("channel_info", GsonHelper.get().toJson(((IGuestLinkJoinLinkedChannelResponse) response.LIZJ).b));
                        LJJI(MultiLinkHybGuestLinkCBEvent.OwnerJoinChannelSuccCB, jsonObject);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.man.dy.ev.mul54", "ojocha2su", "java/lang/Exception", ProfileManager.VERSION);
                        ALogger.e("HybLinkManager-GuestLinkCBAdapter", O.C("onJoinChannelSuccess fail exception=", e.getMessage()));
                    }
                }

                @Override // X.C299350Bha, X.InterfaceC299660Bi5
                public final void LJII(long j, String requestSource, C12M5<? extends C2520809nX> response) {
                    Intrinsics.checkNotNullParameter(requestSource, "requestSource");
                    Intrinsics.checkNotNullParameter(response, "response");
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("duration", Long.valueOf(j));
                    jsonObject.addProperty("source", requestSource);
                    LJJI(MultiLinkHybGuestLinkCBEvent.OwnerFinishChannelSuccCB, jsonObject);
                }

                @Override // X.C299350Bha, X.InterfaceC299540Bht
                public final void LJIJI(long j, Throwable throwable, long j2) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("duration", Long.valueOf(j));
                    jsonObject.addProperty("error_msg", throwable.getMessage());
                    jsonObject.addProperty("enter_type", Long.valueOf(j2));
                    LJJI(MultiLinkHybGuestLinkCBEvent.OnlookerEnterChannelFailCB, jsonObject);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.C299350Bha, X.InterfaceC299540Bht
                public final void LJIIJ(long j, C12M5<? extends IGuestLinkEnterChannelResponse> response, long j2) {
                    Intrinsics.checkNotNullParameter(response, "response");
                    try {
                        JsonObject jsonObject = new JsonObject();
                        jsonObject.addProperty("duration", Long.valueOf(j));
                        jsonObject.addProperty("enter_type", Long.valueOf(j2));
                        jsonObject.addProperty("channel_info", GsonHelper.get().toJson(((IGuestLinkEnterChannelResponse) response.LIZJ).b));
                        LJJI(MultiLinkHybGuestLinkCBEvent.OnlookerEnterChannelSuccCB, jsonObject);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.man.dy.ev.mul54", "oencha2su", "java/lang/Exception", ProfileManager.VERSION);
                        ALogger.e("HybLinkManager-GuestLinkCBAdapter", O.C("onEnterChannelSuccess fail exception=", e.getMessage()));
                    }
                }
            };
        }
        this.LIZIZ = c0pmt2;
        C0C8G c0c8g = this.LIZ;
        if (c0c8g != null && (interfaceC299080Bh9DD = c0c8g.DD()) != null) {
            interfaceC299080Bh9DD.LIZLLL(c0pmt2, true);
        }
        C647740PMb c647740PMb = this.LIZJ;
        C647740PMb c647740PMb2 = c647740PMb;
        if (c647740PMb == null) {
            c647740PMb2 = new C0CLA() { // from class: X.0PMb
                @Override // X.C0CA4
                public final void A2() {
                }

                @Override // X.InterfaceC316260CLd
                public final /* synthetic */ void o0() {
                }

                @Override // X.InterfaceC316260CLd
                public final /* synthetic */ void q0() {
                }

                @Override // X.C0CLA
                public final /* synthetic */ void q9() {
                }

                @Override // X.C0CLA
                public final void B() {
                    LIZ(MultiLinkHybMainLinkCBEvent.RtcAdvanceStartSuccCB, new JsonObject());
                }

                @Override // X.C0CLA
                public final void LJJJJ() {
                    LIZ(MultiLinkHybMainLinkCBEvent.LinkEndSuccessCB, new JsonObject());
                }

                @Override // X.C0CLA
                public final void LLLLLLLZIL() {
                    LIZ(MultiLinkHybMainLinkCBEvent.LinkSuccessCB, new JsonObject());
                }

                @Override // X.C0CA3
                public final void W4() {
                    LIZ(MultiLinkHybMainLinkCBEvent.LinkSuccessPreCB, new JsonObject());
                }

                @Override // X.C0CLA
                public final void LLIIII(ILinkMicMessageBridge msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                }

                @Override // X.InterfaceC313320C9v
                public final InterfaceC316240CLb Xa(String liveCoreSetting) {
                    Intrinsics.checkNotNullParameter(liveCoreSetting, "liveCoreSetting");
                    return null;
                }

                @Override // X.C0CLA
                public final void A3(ILinkerMessageBridge msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    try {
                        JsonObject jsonObject = new JsonObject();
                        jsonObject.addProperty("msg", GsonHelper.get().toJson(msg));
                        LIZ(MultiLinkHybMainLinkCBEvent.SysKickOutMsgCB, jsonObject);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.man.dy.ev.mul6", "orec1sys2kicoums", "java/lang/Exception", ProfileManager.VERSION);
                        ALogger.e("HybLinkManager-MainLinkCBAdapter", O.C("onReceiveSysKickOutMsg fail exception=", e.getMessage()));
                    }
                }

                @Override // X.C0CLA
                public final void K9(ILinkMicMessage msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    try {
                        JsonObject jsonObject = new JsonObject();
                        jsonObject.addProperty("msg", GsonHelper.get().toJson(msg));
                        LIZ(MultiLinkHybMainLinkCBEvent.AudienceReceiveInviteMsg, jsonObject);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.man.dy.ev.mul6", "oaudrec1inv3ms", "java/lang/Exception", ProfileManager.VERSION);
                        ALogger.e("HybLinkManager-MainLinkCBAdapter", O.C("onAudienceReceiveInviteMsg fail exception=", e.getMessage()));
                    }
                }

                @Override // X.C0CLA
                public final void LLLZIL(ILinkMicMessageBridge msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    try {
                        JsonObject jsonObject = new JsonObject();
                        jsonObject.addProperty("msg", GsonHelper.get().toJson(msg));
                        LIZ(MultiLinkHybMainLinkCBEvent.AudienceReplyMsg, jsonObject);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.man.dy.ev.mul6", "oaudrep2ms", "java/lang/Exception", ProfileManager.VERSION);
                        ALogger.e("HybLinkManager-MainLinkCBAdapter", O.C("onAudienceReplyMsg fail exception=", e.getMessage()));
                    }
                }

                @Override // X.C0CLA
                public final void LLZLL(C0CLR error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("error_code", Long.valueOf(error.LIZ));
                    jsonObject.addProperty("error_msg", error.LIZIZ);
                    LIZ(MultiLinkHybMainLinkCBEvent.LinkFailCB, jsonObject);
                }

                @Override // X.C0CLA
                public final void W2(ILinkMicMessageBridge msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    try {
                        JsonObject jsonObject = new JsonObject();
                        jsonObject.addProperty("msg", GsonHelper.get().toJson(msg));
                        LIZ(MultiLinkHybMainLinkCBEvent.KickOutMsgCB, jsonObject);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.man.dy.ev.mul6", "orec1kicoums", "java/lang/Exception", ProfileManager.VERSION);
                        ALogger.e("HybLinkManager-MainLinkCBAdapter", O.C("onReceiveKickOutMsg fail exception=", e.getMessage()));
                    }
                }

                @Override // X.C0CLA
                public final void u(ILinkMicMessageBridge msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    try {
                        JsonObject jsonObject = new JsonObject();
                        jsonObject.addProperty("msg", GsonHelper.get().toJson(msg));
                        LIZ(MultiLinkHybMainLinkCBEvent.PermitMsgCB, jsonObject);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.man.dy.ev.mul6", "orec1per11ms", "java/lang/Exception", ProfileManager.VERSION);
                        ALogger.e("HybLinkManager-MainLinkCBAdapter", O.C("onReceivePermitMsg fail exception=", e.getMessage()));
                    }
                }

                @Override // X.InterfaceC316260CLd
                public final void g1(Client client, String source) {
                    Intrinsics.checkNotNullParameter(client, "client");
                    Intrinsics.checkNotNullParameter(source, "source");
                    C0C93.LIZIZ(client, source);
                }

                @Override // X.InterfaceC316260CLd
                public final void mg(InterfaceC316240CLb client, String source) {
                    Intrinsics.checkNotNullParameter(client, "client");
                    Intrinsics.checkNotNullParameter(source, "source");
                    C0C93.LIZ(client, source);
                }

                @Override // X.InterfaceC313320C9v
                public final void cb(long j, InterfaceC316240CLb client) {
                    Intrinsics.checkNotNullParameter(client, "client");
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("duration", Long.valueOf(j));
                    LIZ(MultiLinkHybMainLinkCBEvent.LiveClientInitSuccCB, jsonObject);
                }

                @Override // X.InterfaceC316290CLg
                public final void q1(long j, Client client) {
                    Intrinsics.checkNotNullParameter(client, "client");
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("duration", Long.valueOf(j));
                    LIZ(MultiLinkHybMainLinkCBEvent.RtcClientInitSuccCB, jsonObject);
                }

                public static void LIZ(MultiLinkHybMainLinkCBEvent multiLinkHybMainLinkCBEvent, JsonObject jsonObject) {
                    InterfaceC314510CEk interfaceC314510CEkDynamicService;
                    JsonObject jsonObjectLIZ = C0PMW.LIZ(new C0PMX(MultiLinkHybLinkCallScene.LinkControl, multiLinkHybMainLinkCBEvent, jsonObject));
                    IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                    if (iInteractService != null && (interfaceC314510CEkDynamicService = iInteractService.dynamicService()) != null) {
                        interfaceC314510CEkDynamicService.X3("root", jsonObjectLIZ, "link_service_event", false);
                    }
                }

                public static void LIZIZ(MultiLinkHybMediaCBEvent multiLinkHybMediaCBEvent, JsonObject jsonObject) {
                    InterfaceC314510CEk interfaceC314510CEkDynamicService;
                    JsonObject jsonObjectLIZ = C0PMW.LIZ(new C0PMX(MultiLinkHybLinkCallScene.MediaControl, multiLinkHybMediaCBEvent, jsonObject));
                    IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                    if (iInteractService != null && (interfaceC314510CEkDynamicService = iInteractService.dynamicService()) != null) {
                        interfaceC314510CEkDynamicService.X3("root", jsonObjectLIZ, "link_service_event", false);
                    }
                }

                @Override // X.InterfaceC316060CKj
                public final void C2(long j, Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("duration", Long.valueOf(j));
                    jsonObject.addProperty("error_msg", throwable.getMessage());
                    LIZ(MultiLinkHybMainLinkCBEvent.LeaveChannelFailCB, jsonObject);
                }

                @Override // X.InterfaceC313320C9v
                public final void Fb(long j, Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("duration", Long.valueOf(j));
                    jsonObject.addProperty("error_msg", throwable.getMessage());
                    LIZ(MultiLinkHybMainLinkCBEvent.LiveClientInitFailCB, jsonObject);
                }

                @Override // X.InterfaceC316050CKi
                public final void LLFII(long j, Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("duration", Long.valueOf(j));
                    jsonObject.addProperty("error_msg", throwable.getMessage());
                    LIZ(MultiLinkHybMainLinkCBEvent.JoinChannelFailCB, jsonObject);
                }

                @Override // X.InterfaceC299950BiY
                public final void LLLLLLLLL(long j, OperateType operationType) {
                    Intrinsics.checkNotNullParameter(operationType, "operationType");
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("duration", Long.valueOf(j));
                    jsonObject.addProperty("operate_type", operationType.getOpTypeStr());
                    LIZ(MultiLinkHybMainLinkCBEvent.LinkPermissionCheckSuccCB, jsonObject);
                }

                @Override // X.InterfaceC316070CKk
                public final void Z6(long j, Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("duration", Long.valueOf(j));
                    jsonObject.addProperty("error_msg", throwable.getMessage());
                    LIZ(MultiLinkHybMainLinkCBEvent.FinishChannelFailCB, jsonObject);
                }

                @Override // X.InterfaceC316040CKh
                public final void ja(long j, Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("duration", Long.valueOf(j));
                    jsonObject.addProperty("error_msg", throwable.getMessage());
                    LIZ(MultiLinkHybMainLinkCBEvent.ApplyFailCB, jsonObject);
                }

                @Override // X.InterfaceC316080CKl
                public final void oe(long j, Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("duration", Long.valueOf(j));
                    jsonObject.addProperty("error_msg", throwable.getMessage());
                    LIZ(MultiLinkHybMainLinkCBEvent.ReplyFailCB, jsonObject);
                }

                @Override // X.InterfaceC316290CLg
                public final void p3(long j, Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("duration", Long.valueOf(j));
                    jsonObject.addProperty("error_msg", throwable.getMessage());
                    LIZ(MultiLinkHybMainLinkCBEvent.RtcClientInitFailCB, jsonObject);
                }

                @Override // X.InterfaceC316050CKi
                public final void LLZZ(long j, C12M5<? extends IJoinChannelResult> response) {
                    Intrinsics.checkNotNullParameter(response, "response");
                    try {
                        JsonObject jsonObject = new JsonObject();
                        jsonObject.addProperty("duration", Long.valueOf(j));
                        jsonObject.addProperty("result", GsonHelper.get().toJson(response.LIZJ));
                        LIZ(MultiLinkHybMainLinkCBEvent.JoinChannelSuccCB, jsonObject);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.man.dy.ev.mul6", "ojocha2su", "java/lang/Exception", ProfileManager.VERSION);
                        ALogger.e("HybLinkManager-MainLinkCBAdapter", O.C("onJoinChannelSuccess fail exception=", e.getMessage()));
                    }
                }

                @Override // X.InterfaceC316070CKk
                public final void Z1(long j, C12M5<LinkFinishResult> response) {
                    Intrinsics.checkNotNullParameter(response, "response");
                    try {
                        JsonObject jsonObject = new JsonObject();
                        jsonObject.addProperty("duration", Long.valueOf(j));
                        jsonObject.addProperty("result", GsonHelper.get().toJson(response.LIZJ));
                        LIZ(MultiLinkHybMainLinkCBEvent.FinishChannelSuccCB, jsonObject);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.man.dy.ev.mul6", "ofin1su", "java/lang/Exception", ProfileManager.VERSION);
                        ALogger.e("HybLinkManager-MainLinkCBAdapter", O.C("onFinishSuccess fail exception=", e.getMessage()));
                    }
                }

                @Override // X.InterfaceC316080CKl
                public final void ab(long j, C12M5<IAudienceLinkReplyResult> response) {
                    Intrinsics.checkNotNullParameter(response, "response");
                    try {
                        JsonObject jsonObject = new JsonObject();
                        jsonObject.addProperty("duration", Long.valueOf(j));
                        jsonObject.addProperty("result", GsonHelper.get().toJson(response.LIZJ));
                        LIZ(MultiLinkHybMainLinkCBEvent.ReplySuccCB, jsonObject);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.man.dy.ev.mul6", "orep2su", "java/lang/Exception", ProfileManager.VERSION);
                        ALogger.e("HybLinkManager-MainLinkCBAdapter", O.C("onReplySuccess fail exception=", e.getMessage()));
                    }
                }

                @Override // X.InterfaceC316060CKj
                public final void e5(long j, C12M5<? extends ILeaveChannelResponse> response) {
                    Intrinsics.checkNotNullParameter(response, "response");
                    try {
                        JsonObject jsonObject = new JsonObject();
                        jsonObject.addProperty("duration", Long.valueOf(j));
                        jsonObject.addProperty("result", GsonHelper.get().toJson(response.LIZJ));
                        LIZ(MultiLinkHybMainLinkCBEvent.LeaveChannelSuccCB, jsonObject);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.man.dy.ev.mul6", "olea1su", "java/lang/Exception", ProfileManager.VERSION);
                        ALogger.e("HybLinkManager-MainLinkCBAdapter", O.C("onLeaveSuccess fail exception=", e.getMessage()));
                    }
                }

                @Override // X.InterfaceC316040CKh
                public final void n7(long j, C12M5<? extends IApplyResult> response) {
                    Intrinsics.checkNotNullParameter(response, "response");
                    try {
                        JsonObject jsonObject = new JsonObject();
                        jsonObject.addProperty("duration", Long.valueOf(j));
                        jsonObject.addProperty("result", GsonHelper.get().toJson(response.LIZJ));
                        LIZ(MultiLinkHybMainLinkCBEvent.ApplySuccCB, jsonObject);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.man.dy.ev.mul6", "oapp1su", "java/lang/Exception", ProfileManager.VERSION);
                        ALogger.e("HybLinkManager-MainLinkCBAdapter", O.C("onApplySuccess fail exception=", e.getMessage()));
                    }
                }

                @Override // X.InterfaceC316350CLm
                public final void T8(int i, int i2, Exception exception) {
                    Intrinsics.checkNotNullParameter(exception, "exception");
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("type", Integer.valueOf(i));
                    jsonObject.addProperty("main_code", Integer.valueOf(i2));
                    jsonObject.addProperty("error_msg", exception.getMessage());
                    LIZIZ(MultiLinkHybMediaCBEvent.LiveClientStreamErrorCB, jsonObject);
                }

                @Override // X.InterfaceC316350CLm
                public final void ha(int i, int i2, int i3) {
                    if (C295710Bbi.LIZ.getValue().LIZJ && C295700Bbh.LIZIZ()) {
                        JsonObject jsonObject = new JsonObject();
                        jsonObject.addProperty("type", Integer.valueOf(i));
                        jsonObject.addProperty("main_code", Integer.valueOf(i2));
                        jsonObject.addProperty("sub_code", Integer.valueOf(i3));
                        LIZIZ(MultiLinkHybMediaCBEvent.LiveClientStreamInfoCB, jsonObject);
                    }
                }

                @Override // X.InterfaceC299950BiY
                public final void LLLLL(long j, OperateType operationType, BaseCheckException exception) {
                    Intrinsics.checkNotNullParameter(operationType, "operationType");
                    Intrinsics.checkNotNullParameter(exception, "exception");
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("duration", Long.valueOf(j));
                    jsonObject.addProperty("operate_type", operationType.getOpTypeStr());
                    jsonObject.addProperty("check_type", exception.getCheckType().getCheckTypeStr());
                    jsonObject.addProperty("link_type", Integer.valueOf(exception.getLinkType()));
                    LIZ(MultiLinkHybMainLinkCBEvent.LinkPermissionCheckFailCB, jsonObject);
                }

                @Override // X.InterfaceC316280CLf
                public final void ue(Client client, int i, long j, Exception exc) {
                    String message;
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("type", Integer.valueOf(i));
                    jsonObject.addProperty("main_code", Long.valueOf(j));
                    if (exc == null || (message = exc.getMessage()) == null) {
                        message = "";
                    }
                    jsonObject.addProperty("error_msg", message);
                    LIZIZ(MultiLinkHybMediaCBEvent.LinkRtcErrorCB, jsonObject);
                }

                public static void LIZJ(MultiLinkHybMediaCBEvent multiLinkHybMediaCBEvent, int i, long j, Object[] objArr) {
                    String str;
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("type", Integer.valueOf(i));
                    jsonObject.addProperty("main_code", Long.valueOf(j));
                    if (objArr.length >= 2) {
                        String str2 = null;
                        if (1 != 0) {
                            Object obj = objArr[0];
                            if (obj instanceof String) {
                                str = (String) obj;
                            } else {
                                str = null;
                            }
                            jsonObject.addProperty("uid", str);
                            Object obj2 = objArr[1];
                            if (obj2 instanceof String) {
                                str2 = (String) obj2;
                            }
                            jsonObject.addProperty("message", str2);
                        }
                    }
                    LIZIZ(multiLinkHybMediaCBEvent, jsonObject);
                }

                @Override // X.InterfaceC316280CLf
                public final void L2(Client client, int i, long j, Object... params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    if (C295710Bbi.LIZ.getValue().LIZIZ && C295700Bbh.LIZIZ()) {
                        JsonObject jsonObject = new JsonObject();
                        jsonObject.addProperty("type", Integer.valueOf(i));
                        jsonObject.addProperty("main_code", Long.valueOf(j));
                        LIZIZ(MultiLinkHybMediaCBEvent.LinkRtcInfoCB, jsonObject);
                    }
                    if (C295700Bbh.LIZIZ() && LinkPanelUtilKt.LIZLLL() == 63) {
                        if (i != 202) {
                            if (i == 204) {
                                LIZJ(MultiLinkHybMediaCBEvent.LinkRtcRtsRoomMessageCB, i, j, params);
                                return;
                            }
                            return;
                        }
                        LIZJ(MultiLinkHybMediaCBEvent.LinkRtcRtsUserMessageCB, i, j, params);
                    }
                }
            };
        }
        this.LIZJ = c647740PMb2;
        C0C8G c0c8g2 = this.LIZ;
        if (c0c8g2 != null && (interfaceC313400CAdMw = c0c8g2.mw()) != null) {
            interfaceC313400CAdMw.LJIJJ(c647740PMb2, true);
        }
        this.LIZLLL = new CompositeDisposable();
    }

    public C0PCD(C0C8G c0c8g) {
        this.LIZ = c0c8g;
    }

    /* JADX WARN: Removed duplicated region for block: B:165:0x032d A[Catch: Exception -> 0x0339, TRY_LEAVE, TryCatch #1 {Exception -> 0x0339, blocks: (B:150:0x02dd, B:152:0x02e3, B:154:0x02e9, B:156:0x0308, B:158:0x030c, B:159:0x0319, B:161:0x031f, B:164:0x0324, B:165:0x032d), top: B:186:0x02dd }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    @Override // X.InterfaceC312040C4x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.gson.JsonObject LIZIZ(com.google.gson.JsonObject r14) {
        /*
            Method dump skipped, instructions count: 986
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0PCD.LIZIZ(com.google.gson.JsonObject):com.google.gson.JsonObject");
    }

    @Override // X.InterfaceC312040C4x
    public final JsonObject LIZ(JsonObject jsonObject) {
        boolean z;
        C0CAV c0cavLIZLLL;
        C0C3I audioTalkService;
        int asInt;
        int asInt2;
        C0C3F videoTalkService;
        long id;
        String asString;
        String asString2;
        int asInt3;
        int asInt4;
        int asInt5;
        InterfaceC313180C9h interfaceC313180C9hGh;
        InterfaceC313180C9h interfaceC313180C9hGh2;
        InterfaceC313400CAd interfaceC313400CAdB1;
        InterfaceC313180C9h interfaceC313180C9hGh3;
        InterfaceC313210C9k interfaceC313210C9kR1;
        String asString3;
        DataCenter dataCenter;
        InterfaceC313180C9h interfaceC313180C9hGh4;
        InterfaceC271200AdH commonService;
        String asString4;
        String asString5;
        String str;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
        Collection onlineUserList;
        Object next;
        IBaseUser user;
        InterfaceC313210C9k interfaceC313210C9kR12;
        String idString;
        C0PC9 c0pc9 = null;
        try {
            if (!jsonObject.has("call_scene")) {
                z = false;
            } else {
                z = true;
            }
            if (z && jsonObject.has("act_type")) {
                C0PCB c0pcb = MultiLinkHybLinkCallScene.Companion;
                String asString6 = jsonObject.get("call_scene").getAsString();
                Intrinsics.checkNotNullExpressionValue(asString6, "getAsString(...)");
                c0pcb.getClass();
                MultiLinkHybLinkCallScene multiLinkHybLinkCallSceneLIZ = C0PCB.LIZ(asString6);
                C0PC3 c0pc3 = C0PC6.LJJJIL;
                String asString7 = jsonObject.get("act_type").getAsString();
                Intrinsics.checkNotNullExpressionValue(asString7, "getAsString(...)");
                c0pc3.getClass();
                C0PC6 c0pc6LIZ = C0PC3.LIZ(multiLinkHybLinkCallSceneLIZ, asString7);
                JsonObject asJsonObject = jsonObject.get("act_extra").getAsJsonObject();
                Intrinsics.checkNotNullExpressionValue(asJsonObject, "getAsJsonObject(...)");
                C0PC8 c0pc8 = new C0PC8(multiLinkHybLinkCallSceneLIZ, c0pc6LIZ, asJsonObject);
                C0PC6 c0pc6LIZIZ = c0pc8.LIZIZ();
                if (c0pc6LIZIZ instanceof MultiLinkHybMediaChangeAction) {
                    return C0PC7.LIZ(C0PA2.LIZIZ.LJIIIIZZ(c0pc8, this.LIZ));
                }
                if (c0pc6LIZIZ instanceof MultiLinkHybMainLinkChangeAction) {
                    C0C8G c0c8g = this.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("routeMainLinkChangeCall, callScene=");
                    sb.append(c0pc8.LIZ());
                    sb.append(" changeAction=");
                    sb.append(c0pc8.LIZIZ());
                    ALogger.d("HybLinkManager-MainLinkChangeRoute", StringBuilderCache.release(sb));
                    if (c0pc8.LIZ() != MultiLinkHybLinkCallScene.LinkControl && !(c0pc8.LIZIZ() instanceof MultiLinkHybMainLinkChangeAction)) {
                        ALogger.i("HybLinkManager-MainLinkChangeRoute", "routeMainLinkChangeCall but not match");
                    } else {
                        JsonObject jsonObject2 = new JsonObject();
                        C0PC6 c0pc6LIZIZ2 = c0pc8.LIZIZ();
                        if (c0pc6LIZIZ2 == MultiLinkHybMainLinkChangeAction.AudienceApplyLink) {
                            try {
                                JsonObject jsonObjectLIZJ = c0pc8.LIZJ();
                                if (jsonObjectLIZJ.has("position") && jsonObjectLIZJ.has("apply_type")) {
                                    IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                                    if (iInteractService == null || (videoTalkService = iInteractService.getVideoTalkService()) == null || (c0cavLIZLLL = videoTalkService.LIZLLL()) == null) {
                                        IInteractService iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class);
                                        if (iInteractService2 != null && (audioTalkService = iInteractService2.getAudioTalkService()) != null) {
                                            c0cavLIZLLL = audioTalkService.LIZLLL();
                                        } else {
                                            c0cavLIZLLL = null;
                                        }
                                    }
                                    JsonElement jsonElement = jsonObjectLIZJ.get("position");
                                    if (jsonElement != null) {
                                        asInt = jsonElement.getAsInt();
                                    } else {
                                        asInt = -1;
                                    }
                                    JsonElement jsonElement2 = jsonObjectLIZJ.get("apply_type");
                                    if (jsonElement2 != null) {
                                        asInt2 = jsonElement2.getAsInt();
                                    } else {
                                        asInt2 = 0;
                                    }
                                    LinkApplyType linkApplyTypeLIZ = C0C8A.LIZ(asInt2);
                                    if (c0cavLIZLLL != null) {
                                        c0cavLIZLLL.k(asInt, linkApplyTypeLIZ);
                                    }
                                } else {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("routeMainLinkChangeCall AudienceApplyLink param position=");
                                    sb2.append(jsonObjectLIZJ.get("position"));
                                    sb2.append(" apply_type=");
                                    sb2.append(jsonObjectLIZJ.get("apply_type"));
                                    ALogger.i("HybLinkManager-MainLinkChangeRoute", StringBuilderCache.release(sb2));
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.man.dy.upd.mul12", "roumailinchacal", "java/lang/Exception", ProfileManager.VERSION);
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("routeMainLinkChangeCall AudienceApplyLink param json parse failed ==> ");
                                sb3.append(e.getMessage());
                                ALogger.i("HybLinkManager-MainLinkChangeRoute", StringBuilderCache.release(sb3));
                            }
                            c0pc9 = new C0PC9(false, MultiLinkHybLinkCallScene.LinkControl, MultiLinkHybMainLinkChangeAction.AudienceApplyLink, jsonObject2);
                        } else {
                            String str2 = "";
                            if (c0pc6LIZIZ2 == MultiLinkHybMainLinkChangeAction.AudienceReplyLink) {
                                try {
                                    JsonObject jsonObjectLIZJ2 = c0pc8.LIZJ();
                                    if (jsonObjectLIZJ2.has("reply_type") && jsonObjectLIZJ2.has("link_type")) {
                                        Room currentRoom = C309360Bxj.LJIIJ().getCurrentRoom();
                                        if (currentRoom != null) {
                                            id = currentRoom.getId();
                                        } else {
                                            id = 0;
                                        }
                                        JsonElement jsonElement3 = jsonObjectLIZJ2.get("sec_to_user_id");
                                        if (jsonElement3 == null || (asString = jsonElement3.getAsString()) == null) {
                                            asString = "";
                                        }
                                        JsonElement jsonElement4 = jsonObjectLIZJ2.get("to_user_id");
                                        if (jsonElement4 == null || (asString2 = jsonElement4.getAsString()) == null) {
                                            asString2 = "";
                                        }
                                        JsonElement jsonElement5 = jsonObjectLIZJ2.get("reply_type");
                                        if (jsonElement5 != null) {
                                            asInt3 = jsonElement5.getAsInt();
                                        } else {
                                            asInt3 = 0;
                                        }
                                        JsonElement jsonElement6 = jsonObjectLIZJ2.get("link_type");
                                        if (jsonElement6 != null) {
                                            asInt4 = jsonElement6.getAsInt();
                                        } else {
                                            asInt4 = 0;
                                        }
                                        JsonElement jsonElement7 = jsonObjectLIZJ2.get("layout");
                                        if (jsonElement7 != null) {
                                            asInt5 = jsonElement7.getAsInt();
                                        } else {
                                            asInt5 = 0;
                                        }
                                        C313200C9j c313200C9j = new C313200C9j(id, asString, asString2, asInt3, asInt4, asInt5);
                                        if (c0c8g != null && (interfaceC313180C9hGh = c0c8g.Gh()) != null) {
                                            interfaceC313180C9hGh.LJIIIZ(c313200C9j);
                                        }
                                    } else {
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("routeMainLinkChangeCall AudienceReplyLink param reply_type=");
                                        sb4.append(jsonObjectLIZJ2.get("reply_type"));
                                        sb4.append(" link_type=");
                                        sb4.append(jsonObjectLIZJ2.get("link_type"));
                                        ALogger.i("HybLinkManager-MainLinkChangeRoute", StringBuilderCache.release(sb4));
                                    }
                                } catch (Exception e2) {
                                    CatcherTrace.reportThrowable(e2, "c.b.a.l.liv1.man.dy.upd.mul12", "roumailinchacal", "java/lang/Exception", ProfileManager.VERSION);
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("routeMainLinkChangeCall AudienceReplyLink param json parse failed ==> ");
                                    sb5.append(e2.getMessage());
                                    ALogger.i("HybLinkManager-MainLinkChangeRoute", StringBuilderCache.release(sb5));
                                }
                                c0pc9 = new C0PC9(false, MultiLinkHybLinkCallScene.LinkControl, MultiLinkHybMainLinkChangeAction.AudienceReplyLink, jsonObject2);
                            } else if (c0pc6LIZIZ2 == MultiLinkHybMainLinkChangeAction.AudienceApplySilenceLink) {
                                try {
                                    JsonObject jsonObjectLIZJ3 = c0pc8.LIZJ();
                                    if (jsonObjectLIZJ3.has("live_core_info") && jsonObjectLIZJ3.has("rtc_ext_info") && jsonObjectLIZJ3.has("is_auto_publish")) {
                                        String asString8 = jsonObjectLIZJ3.get("live_core_info").getAsString();
                                        String asString9 = jsonObjectLIZJ3.get("rtc_ext_info").getAsString();
                                        boolean asBoolean = jsonObjectLIZJ3.get("is_auto_publish").getAsBoolean();
                                        if (c0c8g != null && (interfaceC313180C9hGh2 = c0c8g.Gh()) != null && (interfaceC313400CAdB1 = interfaceC313180C9hGh2.B1()) != null) {
                                            Intrinsics.checkNotNull(asString8);
                                            Intrinsics.checkNotNull(asString9);
                                            interfaceC313400CAdB1.LJJLL(asString8, asString9, asBoolean);
                                        }
                                    } else {
                                        StringBuilder sb6 = StringBuilderCache.get();
                                        sb6.append("routeMainLinkChangeCall AudienceApplySilenceLink param rtc_info=");
                                        sb6.append(jsonObjectLIZJ3.get("rtc_ext_info"));
                                        sb6.append(" livecore_info=");
                                        sb6.append(jsonObjectLIZJ3.get("live_core_info"));
                                        sb6.append(" isAutoPublish=");
                                        sb6.append(jsonObjectLIZJ3.get("is_auto_publish"));
                                        ALogger.i("HybLinkManager-MainLinkChangeRoute", StringBuilderCache.release(sb6));
                                    }
                                } catch (Exception e3) {
                                    CatcherTrace.reportThrowable(e3, "c.b.a.l.liv1.man.dy.upd.mul12", "roumailinchacal", "java/lang/Exception", ProfileManager.VERSION);
                                    StringBuilder sb7 = StringBuilderCache.get();
                                    sb7.append("routeMainLinkChangeCall AudienceApplySilenceLink param json parse failed ==> ");
                                    sb7.append(e3.getMessage());
                                    ALogger.i("HybLinkManager-MainLinkChangeRoute", StringBuilderCache.release(sb7));
                                }
                                c0pc9 = new C0PC9(false, MultiLinkHybLinkCallScene.LinkControl, MultiLinkHybMainLinkChangeAction.AudienceApplySilenceLink, jsonObject2);
                            } else if (c0pc6LIZIZ2 == MultiLinkHybMainLinkChangeAction.JoinLink) {
                                try {
                                    if (C307660Buz.LIZLLL()) {
                                        if (c0c8g != null && (interfaceC313210C9kR1 = c0c8g.r1()) != null) {
                                            interfaceC313210C9kR1.LJJLIIIJILLIZJL();
                                        }
                                    } else if (c0c8g != null && (interfaceC313180C9hGh3 = c0c8g.Gh()) != null) {
                                        interfaceC313180C9hGh3.LJJLIIIJILLIZJL();
                                    }
                                } catch (Exception e4) {
                                    CatcherTrace.reportThrowable(e4, "c.b.a.l.liv1.man.dy.upd.mul12", "roumailinchacal", "java/lang/Exception", ProfileManager.VERSION);
                                    StringBuilder sb8 = StringBuilderCache.get();
                                    sb8.append("routeMainLinkChangeCall JoinLink param json parse failed ==> ");
                                    sb8.append(e4.getMessage());
                                    ALogger.i("HybLinkManager-MainLinkChangeRoute", StringBuilderCache.release(sb8));
                                }
                                c0pc9 = new C0PC9(false, MultiLinkHybLinkCallScene.LinkControl, MultiLinkHybMainLinkChangeAction.JoinLink, jsonObject2);
                            } else if (c0pc6LIZIZ2 == MultiLinkHybMainLinkChangeAction.CloseLink) {
                                try {
                                    JsonObject jsonObjectLIZJ4 = c0pc8.LIZJ();
                                    if (C307660Buz.LIZLLL()) {
                                        IInteractService iInteractService3 = (IInteractService) ServiceManager.getService(IInteractService.class);
                                        if (iInteractService3 != null) {
                                            commonService = iInteractService3.getCommonService();
                                        } else {
                                            commonService = null;
                                        }
                                        if (commonService instanceof C0C3F) {
                                            C0C3F c0c3f = (C0C3F) commonService;
                                            JsonElement jsonElement8 = jsonObjectLIZJ4.get("request_source");
                                            if (jsonElement8 != null && (asString5 = jsonElement8.getAsString()) != null) {
                                                str2 = asString5;
                                            }
                                            c0c3f.finishVideoTalk(str2);
                                        } else if (commonService instanceof C0C3I) {
                                            C0C3I c0c3i = (C0C3I) commonService;
                                            JsonElement jsonElement9 = jsonObjectLIZJ4.get("request_source");
                                            if (jsonElement9 != null && (asString4 = jsonElement9.getAsString()) != null) {
                                                str2 = asString4;
                                            }
                                            c0c3i.finishAudioTalk(str2);
                                        }
                                    } else {
                                        JsonElement jsonElement10 = jsonObjectLIZJ4.get("request_source");
                                        if (jsonElement10 == null || (asString3 = jsonElement10.getAsString()) == null) {
                                            asString3 = "";
                                        }
                                        if (Intrinsics.areEqual(asString3, "201")) {
                                            str2 = "seat";
                                        } else if (Intrinsics.areEqual(asString3, "202")) {
                                            str2 = "bottom";
                                        }
                                        if (LinkPanelUtilKt.LJIILIIL(null)) {
                                            if (c0c8g != null && (interfaceC313180C9hGh4 = c0c8g.Gh()) != null) {
                                                interfaceC313180C9hGh4.LIZLLL("leave_normally", false);
                                            }
                                        } else {
                                            IInteractService iInteractService4 = (IInteractService) ServiceManager.getService(IInteractService.class);
                                            if (iInteractService4 != null) {
                                                C0C9Z c0c9zLIZ = C0C92.LIZ();
                                                if (c0c9zLIZ != null) {
                                                    dataCenter = c0c9zLIZ.b;
                                                } else {
                                                    dataCenter = null;
                                                }
                                                iInteractService4.handleLinkLynxPanelLinkControlAction(0, dataCenter, str2);
                                            }
                                        }
                                    }
                                } catch (Exception e5) {
                                    CatcherTrace.reportThrowable(e5, "c.b.a.l.liv1.man.dy.upd.mul12", "roumailinchacal", "java/lang/Exception", ProfileManager.VERSION);
                                    StringBuilder sb9 = StringBuilderCache.get();
                                    sb9.append("routeMainLinkChangeCall CloseLink param json parse failed ==> ");
                                    sb9.append(e5.getMessage());
                                    ALogger.i("HybLinkManager-MainLinkChangeRoute", StringBuilderCache.release(sb9));
                                }
                                c0pc9 = new C0PC9(false, MultiLinkHybLinkCallScene.LinkControl, MultiLinkHybMainLinkChangeAction.CloseLink, jsonObject2);
                            } else if (c0pc6LIZIZ2 != MultiLinkHybMainLinkChangeAction.InviteLink) {
                                if (c0pc6LIZIZ2 == MultiLinkHybMainLinkChangeAction.PermitLink) {
                                    try {
                                        JsonObject jsonObjectLIZJ5 = c0pc8.LIZJ();
                                        if (jsonObjectLIZJ5.has("sec_to_user_id") && jsonObjectLIZJ5.has("to_user_id")) {
                                            jsonObjectLIZJ5.get("sec_to_user_id").getAsString();
                                            jsonObjectLIZJ5.get("to_user_id").getAsString();
                                        } else {
                                            StringBuilder sb10 = StringBuilderCache.get();
                                            sb10.append("routeMainLinkChangeCall PermitLink param secToUserId=");
                                            sb10.append(jsonObjectLIZJ5.get("sec_to_user_id"));
                                            sb10.append(" toUserId=");
                                            sb10.append(jsonObjectLIZJ5.get("to_user_id"));
                                            sb10.append(' ');
                                            ALogger.i("HybLinkManager-MainLinkChangeRoute", StringBuilderCache.release(sb10));
                                        }
                                    } catch (Exception e6) {
                                        CatcherTrace.reportThrowable(e6, "c.b.a.l.liv1.man.dy.upd.mul12", "roumailinchacal", "java/lang/Exception", ProfileManager.VERSION);
                                        StringBuilder sb11 = StringBuilderCache.get();
                                        sb11.append("routeMainLinkChangeCall PermitLink param json parse failed ==> ");
                                        sb11.append(e6.getMessage());
                                        ALogger.i("HybLinkManager-MainLinkChangeRoute", StringBuilderCache.release(sb11));
                                    }
                                    c0pc9 = new C0PC9(true, MultiLinkHybLinkCallScene.LinkControl, MultiLinkHybMainLinkChangeAction.PermitLink, jsonObject2);
                                } else if (c0pc6LIZIZ2 == MultiLinkHybMainLinkChangeAction.KickOut) {
                                    try {
                                        JsonObject jsonObjectLIZJ6 = c0pc8.LIZJ();
                                        if (jsonObjectLIZJ6.has("sec_to_user_id") && jsonObjectLIZJ6.has("to_user_id")) {
                                            jsonObjectLIZJ6.get("sec_to_user_id").getAsString();
                                            String asString10 = jsonObjectLIZJ6.get("to_user_id").getAsString();
                                            if (C307660Buz.LIZLLL()) {
                                                str = "anchor_stop_normal";
                                            } else {
                                                str = "admin_stop_normal";
                                            }
                                            IInteractService iInteractService5 = (IInteractService) ServiceManager.getService(IInteractService.class);
                                            if (iInteractService5 != null && (linkUserInfoCenter = iInteractService5.getLinkUserInfoCenter()) != null && (onlineUserList = linkUserInfoCenter.getOnlineUserList()) != null) {
                                                Iterator it = onlineUserList.iterator();
                                                while (true) {
                                                    if (it.hasNext()) {
                                                        next = it.next();
                                                        IBaseUser user2 = ((ILinkPlayerInfoBridge) next).getUser();
                                                        if (user2 != null) {
                                                            idString = user2.getIdString();
                                                        } else {
                                                            idString = null;
                                                        }
                                                        if (Intrinsics.areEqual(idString, asString10)) {
                                                            break;
                                                        }
                                                    } else {
                                                        next = null;
                                                        break;
                                                    }
                                                }
                                                ILinkPlayerInfoBridge iLinkPlayerInfoBridge = (ILinkPlayerInfoBridge) next;
                                                if (iLinkPlayerInfoBridge != null && (user = iLinkPlayerInfoBridge.getUser()) != null && c0c8g != null && (interfaceC313210C9kR12 = c0c8g.r1()) != null) {
                                                    interfaceC313210C9kR12.LJFF(user, str);
                                                }
                                            }
                                        } else {
                                            StringBuilder sb12 = StringBuilderCache.get();
                                            sb12.append("routeMainLinkChangeCall kick_out param secToUserId=");
                                            sb12.append(jsonObjectLIZJ6.get("sec_to_user_id"));
                                            sb12.append(" toUserId=");
                                            sb12.append(jsonObjectLIZJ6.get("to_user_id"));
                                            sb12.append(' ');
                                            ALogger.i("HybLinkManager-MainLinkChangeRoute", StringBuilderCache.release(sb12));
                                        }
                                    } catch (Exception e7) {
                                        CatcherTrace.reportThrowable(e7, "c.b.a.l.liv1.man.dy.upd.mul12", "roumailinchacal", "java/lang/Exception", ProfileManager.VERSION);
                                        StringBuilder sb13 = StringBuilderCache.get();
                                        sb13.append("routeMainLinkChangeCall kick_out param json parse failed ==> ");
                                        sb13.append(e7.getMessage());
                                        ALogger.i("HybLinkManager-MainLinkChangeRoute", StringBuilderCache.release(sb13));
                                    }
                                    c0pc9 = new C0PC9(false, MultiLinkHybLinkCallScene.LinkControl, MultiLinkHybMainLinkChangeAction.KickOut, jsonObject2);
                                } else {
                                    StringBuilder sb14 = StringBuilderCache.get();
                                    sb14.append("routeMainLinkChangeCall unknown updateAction ");
                                    sb14.append(c0pc8.LIZIZ());
                                    ALogger.i("HybLinkManager-MainLinkChangeRoute", StringBuilderCache.release(sb14));
                                    c0pc9 = null;
                                }
                            } else {
                                c0pc9 = null;
                            }
                        }
                    }
                    return C0PC7.LIZ(c0pc9);
                }
                if (!(c0pc6LIZIZ instanceof MultiLinkHybGuestLinkChangeAction)) {
                    return null;
                }
                return C0PC7.LIZ(C0PC1.LIZ(c0pc8, this.LIZ));
            }
            StringBuilder sb15 = StringBuilderCache.get();
            sb15.append("getHybLinkChangeCall fail callSceneReady=");
            sb15.append(Boolean.valueOf(jsonObject.has("call_scene")));
            sb15.append(" callTypeReady=");
            sb15.append(Boolean.valueOf(jsonObject.has("act_type")));
            ALogger.i("HybLinkManager-BaseChangeRoute", StringBuilderCache.release(sb15));
            return null;
        } catch (Exception e8) {
            CatcherTrace.reportThrowable(e8, "c.b.a.l.liv1.man.dy.upd.mul103", "ghyb3linchacal", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb16 = StringBuilderCache.get();
            sb16.append("getHybLinkChangeCall jsonException=");
            sb16.append(e8.getMessage());
            ALogger.e("HybLinkManager-BaseChangeRoute", StringBuilderCache.release(sb16));
            return null;
        }
    }
}
