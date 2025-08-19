package com.bytedance.android.live.liveinteract.revenue.game.linker;

import X.C0C58;
import X.C0C8C;
import X.C0C8G;
import X.C0CBI;
import X.C0CHG;
import X.C0CI6;
import X.C0CIP;
import X.C0CLA;
import X.C0PBU;
import X.C2422909Uq;
import X.C274780Aj3;
import X.C307660Buz;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C641780Ozd;
import X.C643370P5g;
import X.C644630PAc;
import X.InterfaceC1702406ep;
import X.InterfaceC313400CAd;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import com.bytedance.android.live.liveinteract.revenue.game.linker.GameRtcRoomController;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livesdk.chatroom.model.interact.GameBarrageRtcInfo;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.AnchorLinkGameVoiceMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.bytertc.engine.RTCRoomConfig;
import com.ss.bytertc.engine.SubscribeConfig;
import com.ss.bytertc.engine.UserInfo;
import com.ss.bytertc.engine.data.AudioContentTypeConfig;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.data.StreamKey;
import com.ss.bytertc.engine.handler.IRTCRoomEventHandler;
import com.ss.bytertc.engine.handler.IRTCRoomEventHandlerEx;
import com.ss.bytertc.engine.type.MediaStreamType;
import com.ss.bytertc.engine.type.RTCRoomStats;
import com.ss.bytertc.engine.type.RoomProfile;
import com.ss.bytertc.engine.type.RoomState;
import com.ss.bytertc.engine.type.RoomStateChangeReason;
import com.ss.bytertc.engine.type.StreamRemoveReason;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes8.dex */
public abstract class GameRtcRoomController implements C0PBU {
    public final C0C8C LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public String LIZLLL;
    public long LJ;
    public IMessageManager LJFF;
    public long LJI;
    public final HashSet<String> LJII;
    public List<C0CI6> LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final C644630PAc LJIIJ;
    public final C643370P5g LJIIJJI;

    public void LJIIJ(String str, String str2, boolean z) {
    }

    public static String LIZLLL() {
        return LJFF(C309430Bxq.LIZ());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C0C8G LJ() {
        return (C0C8G) this.LIZ.getScopeServiceOrNullInMultiLinkRoom(C0C8G.class);
    }

    public final void LJIIJJI() {
        if (this.LIZJ) {
            LJIIIIZZ("onGameUnload", "主播关玩法");
        }
    }

    public void LJIILIIL() {
        ALogger.i("GameRtcRoomController", "onleaveGameRtcRoom");
        this.LIZJ = false;
        this.LIZLLL = null;
        LJI();
    }

    public final void LJI() {
        C0C8G c0c8gLJ;
        C0CBI c0cbiLJLJLJ;
        Client client;
        if (C309430Bxq.LJJI() && (c0c8gLJ = LJ()) != null && (c0cbiLJLJLJ = c0c8gLJ.LJLJLJ()) != null && (client = c0cbiLJLJLJ.getClient()) != null) {
            ALogger.i("GameRtcRoomController", "invalidateSei");
            client.LIZLLL();
        }
    }

    @Override // X.C0PBU
    public void detach() {
        ALogger.i("GameRtcRoomController", "detach");
        IMessageManager iMessageManager = this.LJFF;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener((OnMessageListener) this.LJIIIZ.getValue());
        }
        if (this.LIZJ) {
            LJIIIIZZ("linkmicClose", "退出聊天室");
        }
    }

    @Override // X.C0PBU
    public void LIZIZ() {
        IMessageManager value;
        InterfaceC313400CAd interfaceC313400CAdMw;
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        ALogger.i("GameRtcRoomController", "attach");
        C0CIP c0cipLIZIZ = C309360Bxj.LIZIZ();
        if (c0cipLIZIZ != null && (interfaceC1702406epLJIIL = c0cipLIZIZ.LJIIL()) != null) {
            value = interfaceC1702406epLJIIL.getValue();
        } else {
            value = null;
        }
        this.LJFF = value;
        if (value != null) {
            value.addMessageListener(MessageType.LINK_MIC.getIntType(), (OnMessageListener) this.LJIIIZ.getValue());
        }
        IMessageManager iMessageManager = this.LJFF;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.ANCHOR_LINK_GAME_VOICE_MESSAGE.getKey(), (OnMessageListener) this.LJIIIZ.getValue());
        }
        C0C8G c0c8gLJ = LJ();
        if (c0c8gLJ != null && (interfaceC313400CAdMw = c0c8gLJ.mw()) != null) {
            interfaceC313400CAdMw.LJIJJ(new C0CLA() { // from class: X.0PBS
                @Override // X.C0CA4
                public final /* synthetic */ void A2() {
                }

                @Override // X.C0CLA
                public final void A3(ILinkerMessageBridge msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                }

                @Override // X.C0CLA
                public final /* synthetic */ void B() {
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

                @Override // X.InterfaceC316050CKi
                public final void LLFII(long j, Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                }

                @Override // X.C0CLA
                public final void LLIIII(ILinkMicMessageBridge msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                }

                @Override // X.InterfaceC299950BiY
                public final /* synthetic */ void LLLLL(long j, OperateType operateType, BaseCheckException baseCheckException) {
                    C299920BiV.LIZ(operateType, baseCheckException);
                }

                @Override // X.InterfaceC299950BiY
                public final void LLLLLLLLL(long j, OperateType operationType) {
                    Intrinsics.checkNotNullParameter(operationType, "operationType");
                }

                @Override // X.C0CLA
                public final void LLLZIL(ILinkMicMessageBridge msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                }

                @Override // X.C0CLA
                public final void LLZLL(C0CLR error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                }

                @Override // X.InterfaceC316050CKi
                public final void LLZZ(long j, C12M5 response) {
                    Intrinsics.checkNotNullParameter(response, "response");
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

                @Override // X.InterfaceC316070CKk
                public final void Z1(long j, C12M5 response) {
                    Intrinsics.checkNotNullParameter(response, "response");
                }

                @Override // X.InterfaceC316070CKk
                public final void Z6(long j, Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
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
                public final void u(ILinkMicMessageBridge msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                }

                @Override // X.InterfaceC316280CLf
                public final /* synthetic */ void ue(Client client, int i, long j, Exception exc) {
                }

                @Override // X.C0CLA
                public final void LJJJJ() {
                    String str;
                    ALogger.i("GameRtcRoomController", "onEndSuccess");
                    GameRtcRoomController gameRtcRoomController = this.a;
                    gameRtcRoomController.getClass();
                    ALogger.i("GameRtcRoomController", "onLinkEnd");
                    if (gameRtcRoomController.LIZJ) {
                        if (C309430Bxq.LJJI()) {
                            str = "退出聊天室";
                        } else {
                            str = "嘉宾下麦";
                        }
                        gameRtcRoomController.LJIIIIZZ("onLinkEnd", str);
                    }
                }

                @Override // X.C0CLA
                public final void q9() {
                    String str;
                    ALogger.i("GameRtcRoomController", "onLinkServiceDetach");
                    GameRtcRoomController gameRtcRoomController = this.a;
                    gameRtcRoomController.getClass();
                    ALogger.i("GameRtcRoomController", "onLinkEnd");
                    if (gameRtcRoomController.LIZJ) {
                        if (C309430Bxq.LJJI()) {
                            str = "退出聊天室";
                        } else {
                            str = "嘉宾下麦";
                        }
                        gameRtcRoomController.LJIIIIZZ("onLinkEnd", str);
                    }
                }

                @Override // X.C0CLA
                public final void LLLLLLLZIL() {
                    String rtcExtInfo;
                    GameBarrageRtcInfo gameBarrageRtcInfo;
                    GameBarrageRtcInfo gameBarrageRtcInfo2;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onLinkSuccess, gameRtcExtInfo: ");
                    IMultiRtcInfoBridge iMultiRtcInfoBridge = C0C58.LJIIL().LJIILIIL;
                    if (iMultiRtcInfoBridge != null && (gameBarrageRtcInfo2 = iMultiRtcInfoBridge.getGameBarrageRtcInfo()) != null) {
                        rtcExtInfo = gameBarrageRtcInfo2.getRtcExtInfo();
                    } else {
                        rtcExtInfo = null;
                    }
                    sb.append(rtcExtInfo);
                    ALogger.i("GameRtcRoomController", StringBuilderCache.release(sb));
                    IMultiRtcInfoBridge iMultiRtcInfoBridge2 = C0C58.LJIIL().LJIILIIL;
                    if (iMultiRtcInfoBridge2 != null && (gameBarrageRtcInfo = iMultiRtcInfoBridge2.getGameBarrageRtcInfo()) != null) {
                        GameRtcRoomController gameRtcRoomController = this.a;
                        C641780Ozd c641780OzdLIZ = C642000Ozz.LIZ(gameBarrageRtcInfo.getRtcExtInfo());
                        if (c641780OzdLIZ != null) {
                            long linkerId = gameBarrageRtcInfo.getLinkerId();
                            gameRtcRoomController.getClass();
                            ALogger.i("GameRtcRoomController", "onLinkSuccess");
                            gameRtcRoomController.LJII(linkerId, c641780OzdLIZ, "onLinkSuccess");
                        }
                    }
                }
            }, true);
        }
    }

    public void LJIIL() {
        String str;
        ALogger.i("GameRtcRoomController", "onJoinGameRtcRoomSuccess");
        List<C0CI6> list = this.LJIIIIZZ;
        if (list != null) {
            LJIILL("onJoinGameRtcRoomSuccess", list);
        }
        long j = this.LJ;
        C0CHG.LIZJ = C0CHG.LJ();
        C0CHG.LIZLLL = C0CHG.LJFF();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("link_id", String.valueOf(j));
        linkedHashMap.put("game_id", C0CHG.LJ());
        linkedHashMap.put("game_name", C0CHG.LJFF());
        linkedHashMap.put("user_id", C307660Buz.LIZJ());
        if (C309430Bxq.LJIIL()) {
            str = "anchor";
        } else {
            str = "guest";
        }
        linkedHashMap.put("user_type", str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBarrageMatchGameStart: ");
        sb.append(linkedHashMap);
        ALogger.i("LinkMicGameLogUtil", StringBuilderCache.release(sb));
        MiddlewareLiveLogger.inst().sendLog("livesdk_barrage_match_game_start", linkedHashMap, IRoom.class, C274780Aj3.class);
    }

    @Override // X.C0PBU
    public void LIZ(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onIsXplayRunningChange: ");
        sb.append(z);
        ALogger.i("GameRtcRoomController", StringBuilderCache.release(sb));
        this.LIZIZ = z;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0PAc] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0P5g] */
    public GameRtcRoomController(C0C8C outerScopeProvider) {
        Intrinsics.checkNotNullParameter(outerScopeProvider, "outerScopeProvider");
        this.LIZ = outerScopeProvider;
        this.LJII = new HashSet<>();
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 183));
        this.LJIIJ = new IRTCRoomEventHandler() { // from class: X.0PAc
            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onLeaveRoom(RTCRoomStats rTCRoomStats) {
                super.onLeaveRoom(rTCRoomStats);
                ALogger.i("GameRtcRoomController", "onLeaveRoom");
                this.LIZ.LJIILIIL();
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onUserJoined(UserInfo userInfo) {
                String str;
                super.onUserJoined(userInfo);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onUserJoined, userInfo: ");
                if (userInfo != null) {
                    str = userInfo.uid;
                } else {
                    str = null;
                }
                sb.append(str);
                ALogger.i("GameRtcRoomController", StringBuilderCache.release(sb));
                this.LIZ.LJI();
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onUserLeave(String str, int i) {
                super.onUserLeave(str, i);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onUserLeave, rtcUserId: ");
                sb.append(str);
                sb.append(", reason: ");
                sb.append(i);
                ALogger.i("GameRtcRoomController", StringBuilderCache.release(sb));
                TypeIntrinsics.asMutableCollection(this.LIZ.LJII).remove(str);
                this.LIZ.LJI();
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onRoomStateChangedWithReason(String str, String str2, RoomState roomState, RoomStateChangeReason roomStateChangeReason) {
                C0CBI c0cbiLJLJLJ;
                Client client;
                super.onRoomStateChangedWithReason(str, str2, roomState, roomStateChangeReason);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onRoomStateChangedWithReason, roomId: ");
                sb.append(str);
                sb.append(", rtcUserId: ");
                sb.append(str2);
                sb.append(", state: ");
                sb.append(roomState);
                sb.append(", reason: ");
                sb.append(roomStateChangeReason);
                ALogger.i("GameRtcRoomController", StringBuilderCache.release(sb));
                if (roomState == RoomState.JOIN_SUCCESS && RoomStateChangeReason.JOIN_ROOM == roomStateChangeReason) {
                    ALogger.i("GameRtcRoomController", "joinGameRtcRoom success");
                    GameRtcRoomController gameRtcRoomController = this.LIZ;
                    gameRtcRoomController.LIZJ = true;
                    gameRtcRoomController.LIZLLL = str;
                    gameRtcRoomController.LJIIL();
                } else if (roomState == RoomState.JOIN_FAILED) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("joinGameRtcRoom failed, reason: ");
                    sb2.append(roomStateChangeReason);
                    ALogger.e("GameRtcRoomController", StringBuilderCache.release(sb2));
                    GameRtcRoomController gameRtcRoomController2 = this.LIZ;
                    gameRtcRoomController2.LIZJ = false;
                    gameRtcRoomController2.LIZLLL = null;
                    C0C8G c0c8gLJ = gameRtcRoomController2.LJ();
                    if (c0c8gLJ != null && (c0cbiLJLJLJ = c0c8gLJ.LJLJLJ()) != null && (client = c0cbiLJLJLJ.getClient()) != null) {
                        client.LLLILZJ(false);
                    }
                } else if (roomState == RoomState.LEFT) {
                    ALogger.i("GameRtcRoomController", "leaveGameRtcRoom success");
                    this.LIZ.LJIILIIL();
                }
                this.LIZ.LJI();
            }
        };
        this.LJIIJJI = new IRTCRoomEventHandlerEx() { // from class: X.0P5g
            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandlerEx
            public final void onStreamPublishSuccess(String str, StreamIndex streamIndex, boolean z) {
                super.onStreamPublishSuccess(str, streamIndex, z);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onStreamPublishSuccess, rtcUserId: ");
                sb.append(str);
                sb.append(", streamIndex: ");
                sb.append(streamIndex);
                sb.append(", isScreen: ");
                sb.append(z);
                ALogger.i("GameRtcRoomController", StringBuilderCache.release(sb));
                this.LIZ.LJI();
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandlerEx
            public final void onStreamStateChanged(StreamKey streamKey, int i, String str) {
                super.onStreamStateChanged(streamKey, i, str);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onStreamStateChanged, streamKey: ");
                sb.append(streamKey);
                sb.append(", state: ");
                sb.append(i);
                ALogger.i("GameRtcRoomController", StringBuilderCache.release(sb));
                this.LIZ.LJI();
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandlerEx
            public final void onUserPublishStream(RemoteStreamKey remoteStreamKey, boolean z, MediaStreamType mediaStreamType) {
                super.onUserPublishStream(remoteStreamKey, z, mediaStreamType);
                if (mediaStreamType != MediaStreamType.RTC_MEDIA_STREAM_TYPE_AUDIO) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onUserPublishStream, streamKey: ");
                sb.append(remoteStreamKey);
                sb.append(", isScreen: ");
                sb.append(z);
                sb.append(", type: ");
                sb.append(mediaStreamType);
                ALogger.i("GameRtcRoomController", StringBuilderCache.release(sb));
                if (remoteStreamKey != null) {
                    GameRtcRoomController gameRtcRoomController = this.LIZ;
                    String str = remoteStreamKey.userId;
                    gameRtcRoomController.getClass();
                    if (Intrinsics.areEqual(str, GameRtcRoomController.LIZLLL())) {
                        gameRtcRoomController.LJIIJ(remoteStreamKey.roomId, remoteStreamKey.userId, true);
                    }
                    gameRtcRoomController.LJI();
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandlerEx
            public final void onUserUnpublishStream(RemoteStreamKey remoteStreamKey, MediaStreamType mediaStreamType, StreamRemoveReason streamRemoveReason) {
                super.onUserUnpublishStream(remoteStreamKey, mediaStreamType, streamRemoveReason);
                if (mediaStreamType != MediaStreamType.RTC_MEDIA_STREAM_TYPE_AUDIO) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onUserUnpublishStream, streamKey: ");
                sb.append(remoteStreamKey);
                sb.append(", type: ");
                sb.append(mediaStreamType);
                sb.append(", reason: ");
                sb.append(streamRemoveReason);
                ALogger.i("GameRtcRoomController", StringBuilderCache.release(sb));
                if (remoteStreamKey != null) {
                    GameRtcRoomController gameRtcRoomController = this.LIZ;
                    String str = remoteStreamKey.userId;
                    gameRtcRoomController.getClass();
                    if (Intrinsics.areEqual(str, GameRtcRoomController.LIZLLL())) {
                        gameRtcRoomController.LJIIJ(remoteStreamKey.roomId, remoteStreamKey.userId, false);
                    }
                    gameRtcRoomController.LJI();
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandlerEx
            public final void onStreamSubscribed(int i, String str, StreamIndex streamIndex, SubscribeConfig subscribeConfig) {
                Boolean boolValueOf;
                super.onStreamSubscribed(i, str, streamIndex, subscribeConfig);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onStreamSubscribed, stateCode: ");
                sb.append(i);
                sb.append(", userId: ");
                sb.append(str);
                sb.append(", streamIndex: ");
                sb.append(streamIndex);
                sb.append(", subAudio: ");
                if (subscribeConfig != null) {
                    boolValueOf = Boolean.valueOf(subscribeConfig.subAudio);
                } else {
                    boolValueOf = null;
                }
                sb.append(boolValueOf);
                ALogger.i("GameRtcRoomController", StringBuilderCache.release(sb));
                this.LIZ.LJI();
            }
        };
    }

    public static String LJFF(String str) {
        String idString;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridgeS;
        String interactId;
        if (str == null) {
            return null;
        }
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (linkUserInfoCenter = iInteractService.getLinkUserInfoCenter()) != null && (iLinkPlayerInfoBridgeS = linkUserInfoCenter.S(str, null)) != null && (interactId = iLinkPlayerInfoBridgeS.getInteractId()) != null && interactId.length() > 0) {
            return interactId;
        }
        Map<Long, ? extends IRoomLinkerContentBridge> map = C0C58.LJIIL().LJIILJJIL;
        if (map != null) {
            Iterator<Map.Entry<Long, ? extends IRoomLinkerContentBridge>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                List<IAnchorLinkUserBridge> linkedUsers = it.next().getValue().getLinkedUsers();
                if (linkedUsers != null) {
                    for (IAnchorLinkUserBridge iAnchorLinkUserBridge : linkedUsers) {
                        IBaseUser user = iAnchorLinkUserBridge.getUser();
                        if (user != null) {
                            idString = user.getIdString();
                        } else {
                            idString = null;
                        }
                        if (Intrinsics.areEqual(idString, str)) {
                            return iAnchorLinkUserBridge.getInteractId();
                        }
                    }
                }
            }
        }
        return null;
    }

    public final void LJIILJJIL(AnchorLinkGameVoiceMessage anchorLinkGameVoiceMessage) {
        C0CBI c0cbiLJLJLJ;
        Client client;
        String strLIZLLL;
        Integer num;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReceivedGameVoiceMessage, message: ");
        sb.append(anchorLinkGameVoiceMessage);
        ALogger.i("GameRtcRoomController", StringBuilderCache.release(sb));
        C0C8G c0c8gLJ = LJ();
        if (c0c8gLJ != null && (c0cbiLJLJLJ = c0c8gLJ.LJLJLJ()) != null && (client = c0cbiLJLJLJ.getClient()) != null) {
            if (this.LIZJ) {
                HashMap map = new HashMap();
                List<C2422909Uq> list = anchorLinkGameVoiceMessage.c;
                if (list != null) {
                    for (C2422909Uq c2422909Uq : list) {
                        String strLJFF = LJFF(c2422909Uq.b);
                        if (strLJFF != null) {
                            map.put(strLJFF, Integer.valueOf(c2422909Uq.c));
                        }
                    }
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onReceivedGameVoiceMessage, update: ");
                sb2.append(map);
                ALogger.i("GameRtcRoomController", StringBuilderCache.release(sb2));
                client.LLJJIII(map);
                if (!C309430Bxq.LJJI() && (strLIZLLL = LIZLLL()) != null && (num = (Integer) map.get(strLIZLLL)) != null) {
                    client.setRemoteAudioPlaybackVolume(strLIZLLL, num.intValue());
                    return;
                }
                return;
            }
            return;
        }
        ALogger.w("GameRtcRoomController", "onReceivedGameVoiceMessage return, cause: client is null");
    }

    public final void LJIILL(String source, List mergeDataList) {
        boolean z;
        Intrinsics.checkNotNullParameter(mergeDataList, "mergeDataList");
        Intrinsics.checkNotNullParameter(source, "source");
        this.LJIIIIZZ = mergeDataList;
        if (this.LIZJ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateCrossRoomSilenceState, source: ");
            sb.append(source);
            ALogger.d("GameRtcRoomController", StringBuilderCache.release(sb));
            Iterator it = mergeDataList.iterator();
            while (it.hasNext()) {
                ILinkPlayerInfoBridge linkPlayerInfo = ((C0CI6) it.next()).LIZ;
                Intrinsics.checkNotNullParameter(linkPlayerInfo, "linkPlayerInfo");
                if (linkPlayerInfo.getRoomLinkSilenceStatus() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                String interactId = linkPlayerInfo.getInteractId();
                if (interactId != null) {
                    if (z) {
                        if (!this.LJII.contains(interactId)) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("checkAndDoMuteRemoteAVStream, interactId: ");
                            sb2.append(interactId);
                            sb2.append(", currentSilence: true, reason: ");
                            sb2.append(source);
                            ALogger.i("GameRtcRoomController", StringBuilderCache.release(sb2));
                            LJIIIZ(interactId, source, true);
                        }
                    } else if (this.LJII.contains(interactId)) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("checkAndDoMuteRemoteAVStream, interactId: ");
                        sb3.append(interactId);
                        sb3.append(", currentSilence: false, reason: ");
                        sb3.append(source);
                        ALogger.i("GameRtcRoomController", StringBuilderCache.release(sb3));
                        LJIIIZ(interactId, source, false);
                    }
                }
            }
        }
    }

    public final void LJIIIIZZ(String source, String endReason) {
        String str;
        C0CBI c0cbiLJLJLJ;
        C0CBI c0cbiLJLJLJ2;
        Client client;
        C0CBI c0cbiLJLJLJ3;
        Client client2;
        Intrinsics.checkNotNullParameter(source, "source");
        if (!this.LIZJ) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("leaveGameRtcRoom, source: ");
        sb.append(source);
        sb.append(", endReason: ");
        sb.append(endReason);
        ALogger.i("GameRtcRoomController", StringBuilderCache.release(sb));
        this.LIZJ = false;
        this.LIZLLL = null;
        this.LJII.clear();
        long j = this.LJ;
        Intrinsics.checkNotNullParameter(endReason, "endReason");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("link_id", String.valueOf(j));
        linkedHashMap.put("game_id", C0CHG.LJ());
        linkedHashMap.put("game_name", C0CHG.LJFF());
        linkedHashMap.put("user_id", C307660Buz.LIZJ());
        if (C309430Bxq.LJIIL()) {
            str = "anchor";
        } else {
            str = "guest";
        }
        linkedHashMap.put("user_type", str);
        linkedHashMap.put("end_reason", endReason);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onBarrageMatchGameEnd: ");
        sb2.append(linkedHashMap);
        ALogger.i("LinkMicGameLogUtil", StringBuilderCache.release(sb2));
        MiddlewareLiveLogger.inst().sendLog("livesdk_barrage_match_game_end", linkedHashMap, IRoom.class, C274780Aj3.class);
        C0C8G c0c8gLJ = LJ();
        if (c0c8gLJ != null && (c0cbiLJLJLJ = c0c8gLJ.LJLJLJ()) != null && c0cbiLJLJLJ.getClient() != null) {
            C0C8G c0c8gLJ2 = LJ();
            if (c0c8gLJ2 != null && (c0cbiLJLJLJ2 = c0c8gLJ2.LJLJLJ()) != null && (client = c0cbiLJLJLJ2.getClient()) != null && client.getRtcEngine() != null) {
                C0C8G c0c8gLJ3 = LJ();
                if (c0c8gLJ3 != null && (c0cbiLJLJLJ3 = c0c8gLJ3.LJLJLJ()) != null && (client2 = c0cbiLJLJLJ3.getClient()) != null) {
                    client2.LJLL();
                    client2.LLLILZJ(false);
                    client2.LJLLI(false);
                    if (!C309430Bxq.LJJI()) {
                        client2.setRemoteAudioPlaybackVolume(LIZLLL(), 100);
                    }
                }
                LJIILIIL();
                return;
            }
            ALogger.e("GameRtcRoomController", "leaveGameRtcRoom return, cause: Client#rtcEngine is null");
            return;
        }
        ALogger.e("GameRtcRoomController", "leaveGameRtcRoom return, cause: Client is null");
    }

    public final void LJIIIZ(String interactId, String reason, boolean z) {
        C0CBI c0cbiLJLJLJ;
        Client client;
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("muteGameRtcRoomRemoteAudioStream, interactId: ");
        sb.append(interactId);
        sb.append(", mute: ");
        sb.append(z);
        sb.append(", reason: ");
        sb.append(reason);
        ALogger.i("GameRtcRoomController", StringBuilderCache.release(sb));
        C0C8G c0c8gLJ = LJ();
        if (c0c8gLJ != null && (c0cbiLJLJLJ = c0c8gLJ.LJLJLJ()) != null && (client = c0cbiLJLJLJ.getClient()) != null) {
            if (z) {
                this.LJII.add(interactId);
            } else {
                this.LJII.remove(interactId);
            }
            client.LLJILJILJ(interactId, reason, z);
            return;
        }
        ALogger.w("GameRtcRoomController", "muteGameRtcRoomRemoteAudioStream return, cause: client is null");
    }

    public final void LJII(long j, C641780Ozd rtcExtInfo, String source) {
        C0CBI c0cbiLJLJLJ;
        C0CBI c0cbiLJLJLJ2;
        Client client;
        C0CBI c0cbiLJLJLJ3;
        C0C8G c0c8gLJ;
        C0CBI c0cbiLJLJLJ4;
        Client client2;
        C0C8G c0c8gLJ2;
        C0CBI c0cbiLJLJLJ5;
        C0CBI c0cbiLJLJLJ6;
        Client client3;
        Intrinsics.checkNotNullParameter(rtcExtInfo, "rtcExtInfo");
        Intrinsics.checkNotNullParameter(source, "source");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("joinGameRtcRoom, source: ");
        sb.append(source);
        sb.append(", linkerId: ");
        sb.append(j);
        sb.append(", rtcRoomId: ");
        sb.append(rtcExtInfo.LIZLLL);
        sb.append(", rtcUserId: ");
        sb.append(rtcExtInfo.LJFF);
        ALogger.i("GameRtcRoomController", StringBuilderCache.release(sb));
        C0C8G c0c8gLJ3 = LJ();
        if (c0c8gLJ3 != null && (c0cbiLJLJLJ = c0c8gLJ3.LJLJLJ()) != null && c0cbiLJLJLJ.getClient() != null) {
            C0C8G c0c8gLJ4 = LJ();
            if (c0c8gLJ4 != null && (c0cbiLJLJLJ2 = c0c8gLJ4.LJLJLJ()) != null && (client = c0cbiLJLJLJ2.getClient()) != null && client.getRtcEngine() != null) {
                C0C8G c0c8gLJ5 = LJ();
                if (c0c8gLJ5 != null && (c0cbiLJLJLJ3 = c0c8gLJ5.LJLJLJ()) != null && c0cbiLJLJLJ3.getClient() != null && (c0c8gLJ = LJ()) != null && (c0cbiLJLJLJ4 = c0c8gLJ.LJLJLJ()) != null && (client2 = c0cbiLJLJLJ4.getClient()) != null && client2.getRtcEngine() != null && (c0c8gLJ2 = LJ()) != null && (c0cbiLJLJLJ5 = c0c8gLJ2.LJLJLJ()) != null && c0cbiLJLJLJ5.isEngineOn()) {
                    if (this.LIZJ) {
                        if (Intrinsics.areEqual(this.LIZLLL, rtcExtInfo.LIZLLL)) {
                            ALogger.i("GameRtcRoomController", "joinGameRtcRoom return, cause: already join");
                            return;
                        }
                        LJIIIIZZ("joinGameRtcRoom", "加入新的主主连线");
                    }
                    C0C8G c0c8gLJ6 = LJ();
                    if (c0c8gLJ6 != null && (c0cbiLJLJLJ6 = c0c8gLJ6.LJLJLJ()) != null && (client3 = c0cbiLJLJLJ6.getClient()) != null) {
                        this.LJ = j;
                        this.LJII.clear();
                        client3.LLJJJIL(new RTCRoomConfig(RoomProfile.LIVE, false, false, true, false), rtcExtInfo, this.LJIIJ, this.LJIIJJI, Client.RtcBusinessType.GAME_BARRAGE_LINKER, true);
                        AudioContentTypeConfig audioContentTypeConfig = new AudioContentTypeConfig();
                        audioContentTypeConfig.hasMic = true;
                        audioContentTypeConfig.hasMediaPlayer = false;
                        audioContentTypeConfig.hasScreenAudio = false;
                        client3.LLILZLL(audioContentTypeConfig);
                        client3.LLLILZJ(true);
                        client3.LJLLI(true);
                        return;
                    }
                    return;
                }
                ALogger.e("GameRtcRoomController", "joinGameRtcRoom failed, cause: MultiLink#isLinkMicRtcEngineOn is false");
                return;
            }
            ALogger.e("GameRtcRoomController", "joinGameRtcRoom failed, cause: Client#rtcEngine is null");
            return;
        }
        ALogger.e("GameRtcRoomController", "joinGameRtcRoom failed, cause: Client is null");
    }
}
