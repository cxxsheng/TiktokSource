package X;

import Y.AConsumerS91S0100000_3;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.api.interactgame.IGameDataService;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.platformplayer.utils.RoomBaseSessionExtKt;
import com.bytedance.android.live.room.IRoomManager;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.chatroom.api.GameConfigApi;
import com.bytedance.android.livesdk.chatroom.detail.IEnterRoomController;
import com.bytedance.android.livesdk.chatroom.room.business.interact.IRoomEnterDegradeHelper;
import com.bytedance.android.livesdk.chatroom.room.preload.ILiveSplitEnterRoomUtils;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.stats.ToolbarLoadTimeStatsVM;
import com.bytedance.android.livesdk.config.LIVE_CURRENT_STREAMER_ROOM;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdk.room.data.EnterExtra;
import com.bytedance.android.livesdk.room.data.RoomError;
import com.bytedance.android.livesdk.room.utils.RoomEnterInfoExtKt;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.live.LiveRoomState;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.ShortTermIndicatorConfig;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.livesdkapi.message.TextPieceTextImage;
import com.bytedance.android.livesdkapi.room.core.IRoomLogService;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.service.IHotRoomManager;
import com.bytedance.android.logsdk.collect.data.ITrackData;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0ZwK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C920010ZwK implements IRoomLifecycleObserver, ITrackData {
    public final AbstractC904960ZVj a;
    public CompositeDisposable b;
    public Room c;

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final String businessTypeV2() {
        return "RoomInteractionObserver";
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver, com.bytedance.android.logsdk.collect.data.IEnvData
    public final Map<String, Object> getEnvData() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver, com.bytedance.android.logsdk.collect.data.ITrackData
    public final Map<String, Object> getPropertyParams() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.b9000.a2001";
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver, com.bytedance.android.logsdk.collect.data.ITrackData
    public final boolean isIgnored() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onOrientationChangeV2(int i) {
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomBackgroundV2() {
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomPrepareV2() {
    }

    static {
        C1549405vF.LIZ = new InterfaceC1549605vH() { // from class: X.06fz
            @Override // X.InterfaceC1549605vH
            public final TextPieceTextImage LIZ() {
                return new TextPieceTextImage();
            }
        };
    }

    public final void LIZ() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "RoomInteractionObserver_hideInteraction");
        QmiHandler.removeMessages2(transmitHandler, 28);
        this.a.LJ.LJIIIZ.setValue(Boolean.TRUE);
        IRoomLogService iRoomLogService = this.a.LIZJ;
        if (iRoomLogService != null) {
            iRoomLogService.logCore(this, "lifecycle hide interact", 1, null, null);
        }
    }

    public C920010ZwK(AbstractC904960ZVj roomSession) {
        Intrinsics.checkNotNullParameter(roomSession, "roomSession");
        this.a = roomSession;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomPreloadV2(Room room) {
        Object model;
        ILiveSplitEnterRoomUtils liveSplitEnterRoomUtils;
        DataCenter dataCenter;
        Intrinsics.checkNotNullParameter(room, "room");
        ToolbarLoadTimeStatsVM.Companion.LIZIZ(C1141104Rq.LIZ(this.a)).Oz0("onRoomPreloadV2");
        this.c = room;
        AbstractC904960ZVj abstractC904960ZVj = this.a;
        if (abstractC904960ZVj.LIZIZ() == LiveRoomState.PREPARING) {
            if (abstractC904960ZVj.LJJZ != null && (dataCenter = abstractC904960ZVj.LJI) != null) {
                dataCenter.lambda$put$1("data_live_room_enter_source", RoomEnterInfoExtKt.makeEnterRoomSource(abstractC904960ZVj.LJFF));
            }
            abstractC904960ZVj.LJIIJJI(LiveRoomState.PREPARING_WITH_PRE_SHOW);
            MutableLiveData mutableLiveData = abstractC904960ZVj.LJ.LJII;
            IRoomModuleService iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
            if (iRoomModuleService == null || (liveSplitEnterRoomUtils = iRoomModuleService.getLiveSplitEnterRoomUtils()) == null || !liveSplitEnterRoomUtils.enableSplitEnterRoom() || (model = ModelXCastToKt.toModel(this.c)) == null) {
                model = abstractC904960ZVj.LJJZ;
            }
            mutableLiveData.setValue(model);
        }
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomEnterV2(Room room, EnterExtra enterExtra) {
        boolean z;
        boolean z2;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJJIIJ;
        C0AOU c0aou;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtIsPlayingGame;
        long j;
        int i;
        C919820Zw1 c919820Zw1;
        ShortTermIndicatorConfig shortTermIndicatorConfig;
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(enterExtra, "enterExtra");
        ToolbarLoadTimeStatsVM.Companion.LIZIZ(C1141104Rq.LIZ(this.a)).Oz0("room_enter_end");
        this.b = new CompositeDisposable();
        Room room2 = (Room) ModelXCastToKt.toModel(room);
        if (room2 != null && (shortTermIndicatorConfig = room2.getShortTermIndicatorConfig()) != null) {
            C1141104Rq.LIZ(this.a).Om1().LIZ(new ALambdaS906S0100000_22(shortTermIndicatorConfig, 174));
        }
        Room roomLJI = this.a.LJI();
        Object result = null;
        if (roomLJI == null) {
            LiveTraceLogger liveTraceLoggerInst = LiveTraceLogger.inst();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start interaction room null ");
            sb.append(this.a.LJIIL);
            String strRelease = StringBuilderCache.release(sb);
            liveTraceLoggerInst.getClass();
            AbstractC212611182c.LIZLLL("ttlive_room", strRelease);
        } else if (this.a.LIZIZ() == LiveRoomState.PREPARED) {
            this.a.LJIIJJI(LiveRoomState.LIVE_STARTED);
            AbstractC904960ZVj abstractC904960ZVj = this.a;
            boolean z3 = false;
            abstractC904960ZVj.LJIIIIZZ = false;
            C1141104Rq.LIZ(abstractC904960ZVj).Sl1().LIZ(new ALambdaS887S0100000_3(this, 406));
            DataCenter dataCenter = this.a.LJI;
            if (dataCenter != null) {
                dataCenter.lambda$put$1("data_self_digg_count", 0);
                dataCenter.lambda$put$1("data_self_send_chat_count", 0);
            }
            IGameDataService iGameDataService = (IGameDataService) ServiceManager.getService(IGameDataService.class);
            if (iGameDataService != null && (interfaceC1162204ZtIsPlayingGame = iGameDataService.isPlayingGame()) != null) {
                C0AOU c0aou2 = roomLJI.gameExtraInfo;
                if (c0aou2 != null) {
                    j = c0aou2.LIZJ;
                    i = c0aou2.LJFF;
                } else {
                    j = 0;
                    i = 0;
                }
                interfaceC1162204ZtIsPlayingGame.setValue(Boolean.valueOf(C1546205uj.LIZ(i, j)));
            }
            if (LiveFlavorUtils.isDouyinOrHuoshan && (c0aou = roomLJI.gameExtraInfo) != null && c0aou.LIZIZ == 10000 && c0aou.LIZJ > 0) {
                LiveClient liveClient = LiveClient.get();
                Intrinsics.checkNotNullExpressionValue(liveClient, "get(...)");
                GameConfigApi gameConfigApi = (GameConfigApi) liveClient.getService(GameConfigApi.class);
                long id = roomLJI.getId();
                C0AOU c0aou3 = roomLJI.gameExtraInfo;
                Observable<C12M5<C2478509gi>> observableFetchGameConfigExtra = gameConfigApi.fetchGameConfigExtra(id, c0aou3.LIZJ, c0aou3.LIZ);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                Disposable disposableSubscribe = observableFetchGameConfigExtra.compose(new C945080aal()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS889S0100000_5(this, 98), 210), new AConsumerS91S0100000_3((Function1) AFLambdaS369S0000000_15.get$arr$(119), 210));
                CompositeDisposable compositeDisposable = this.b;
                if (compositeDisposable != null) {
                    compositeDisposable.add(disposableSubscribe);
                }
            }
            ((ILiveRoomService) ServiceManager.LJIIJ(ILiveRoomService.class)).setCurrentRoom(roomLJI);
            if (ServiceManager.getService(IHotRoomManager.class) != null) {
                ((IHotRoomManager) ServiceManager.LJIIJ(IHotRoomManager.class)).onEnterPlay();
            }
            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService != null && iInteractService.getInteractFloatWindowService() != null && C0CBW.LIZLLL()) {
                z = true;
            } else {
                z = false;
            }
            IInteractService iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService2 != null && iInteractService2.getInteractFloatWindowService() != null && (interfaceC1162204ZtLJJIIJ = C309360Bxj.LJFF().LJJIIJ()) != null && interfaceC1162204ZtLJJIIJ.getValue().booleanValue()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z) {
                if (!z2) {
                    C0C58.LJIIL().LJIILJJIL();
                    C0C7H.LJIIJ().LJIILLIIL();
                }
            } else {
                DataCenter dataCenter2 = this.a.LJI;
                if (dataCenter2 != null) {
                    dataCenter2.lambda$put$1("cmd_interact_state_change", new C304610Bq4(3));
                }
            }
            AbstractC904960ZVj abstractC904960ZVj2 = this.a;
            abstractC904960ZVj2.LJ.LJIIIIZZ.setValue(abstractC904960ZVj2.LJI());
            IRoomModuleService iRoomModuleService = (IRoomModuleService) ServiceManager.LJIIJ(IRoomModuleService.class);
            AbstractC904960ZVj abstractC904960ZVj3 = this.a;
            IRoomEnterDegradeHelper iRoomEnterDegradeHelperNewRoomEnterDegradeHelper = iRoomModuleService.newRoomEnterDegradeHelper(abstractC904960ZVj3.LJI, abstractC904960ZVj3.LJIIL);
            if (iRoomEnterDegradeHelperNewRoomEnterDegradeHelper != null) {
                iRoomEnterDegradeHelperNewRoomEnterDegradeHelper.trigger();
            }
            IRoomLogService iRoomLogService = this.a.LIZJ;
            if (iRoomLogService != null) {
                iRoomLogService.logCore(this, "lifecycle start interact", 1, null, null);
            }
            if (roomLJI.getMosaicStatus() != 0) {
                C1481430oXq c1481430oXq = new C1481430oXq();
                c1481430oXq.b = 2;
                MessageType messageType = MessageType.REMIND;
                c1481430oXq.setMessageMethod(messageType.getWsMethod());
                CommonMessageData commonMessageData = new CommonMessageData();
                c1481430oXq.setMessageMethod(messageType.getWsMethod());
                c1481430oXq.baseMessage = commonMessageData;
                String mosaicTip = roomLJI.getMosaicTip();
                if (mosaicTip == null || StringsKt__StringsKt.isBlank(mosaicTip)) {
                    mosaicTip = C1621630sBy.LJJIII(R.string.__res_0x7f11a349);
                }
                c1481430oXq.a = mosaicTip;
                if (c1481430oXq.b == 2) {
                    z3 = true;
                }
                AbstractC904960ZVj abstractC904960ZVj4 = this.a;
                if (z3 != abstractC904960ZVj4.LJIIIZ) {
                    abstractC904960ZVj4.LJIIIZ = z3;
                    abstractC904960ZVj4.LJ.LJIIZILJ.setValue(Boolean.valueOf(z3));
                    AbstractC904960ZVj abstractC904960ZVj5 = this.a;
                    if (abstractC904960ZVj5.LJIIIZ) {
                        String content = c1481430oXq.a;
                        Intrinsics.checkNotNullExpressionValue(content, "content");
                        ILivePlayerClient playerClient = RoomBaseSessionExtKt.getPlayerClient(this.a);
                        if (playerClient != null) {
                            playerClient.mute("RoomInteractionObserver.enterIllegalState");
                        }
                    } else {
                        ILivePlayerClient playerClient2 = RoomBaseSessionExtKt.getPlayerClient(abstractC904960ZVj5);
                        if (playerClient2 != null) {
                            playerClient2.unmute("RoomInteractionObserver.exitIllegalState");
                        }
                    }
                }
            }
        }
        IEnterRoomController iEnterRoomController = this.a.LJIIZILJ;
        if (iEnterRoomController != null) {
            result = iEnterRoomController.getResult();
        }
        if ((result instanceof C919820Zw1) && (c919820Zw1 = (C919820Zw1) result) != null) {
            this.a.LJ.LJIIJ.setValue(c919820Zw1.LIZIZ);
        }
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomExitV2(long j, String userId, boolean z, Room room, RoomError error, EndReason reason) {
        IRoomManager roomManager;
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.a.LJIILL(reason);
        if (this.a.LIZIZ() == LiveRoomState.PREPARING_WITH_PRE_SHOW) {
            LIZ();
            this.a.LJIIJJI(LiveRoomState.PREPARING);
        } else if (C279740Ar3.LIZ(this.a.LIZIZ(), LiveRoomState.LIVE_FINISHED, LiveRoomState.INITIALIZED)) {
            LIZ();
            if (ServiceManager.getService(IHotRoomManager.class) != null) {
                ((IHotRoomManager) ServiceManager.LJIIJ(IHotRoomManager.class)).onExitPlay();
            }
            if (LIVE_CURRENT_STREAMER_ROOM.INSTANCE.getValue().booleanValue()) {
                Room streamerRoom = ((ILiveRoomService) ServiceManager.LJIIJ(ILiveRoomService.class)).getStreamerRoom();
                Room currentRoom = ((ILiveRoomService) ServiceManager.LJIIJ(ILiveRoomService.class)).getCurrentRoom();
                if (streamerRoom == null || !Intrinsics.areEqual(currentRoom, streamerRoom)) {
                    ((ILiveRoomService) ServiceManager.LJIIJ(ILiveRoomService.class)).setCurrentRoom(null);
                }
            } else {
                ((ILiveRoomService) ServiceManager.LJIIJ(ILiveRoomService.class)).setCurrentRoom(null);
            }
            boolean z2 = reason instanceof EndReason.LIVE_END;
            IRoomModuleService iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
            if (iRoomModuleService != null && (roomManager = iRoomModuleService.getRoomManager()) != null) {
                AbstractC904960ZVj abstractC904960ZVj = this.a;
                roomManager.leaveRoom(null, abstractC904960ZVj.LJIIL, abstractC904960ZVj.LJI, z2);
            }
            AbstractC904960ZVj abstractC904960ZVj2 = this.a;
            abstractC904960ZVj2.LJIIIIZZ = false;
            abstractC904960ZVj2.LJIIIZ = false;
        }
        IRoomModuleService iRoomModuleService2 = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
        if (iRoomModuleService2 != null) {
            iRoomModuleService2.getLiveRoomBackendUtils().LIZ();
        }
        CompositeDisposable compositeDisposable = this.b;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
    }
}
