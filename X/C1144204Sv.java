package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer;
import com.bytedance.android.live.platformplayer.utils.RoomBaseSessionExtKt;
import com.bytedance.android.live.room.IMiddlewareRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.chatroom.detail.ILivePingController;
import com.bytedance.android.livesdk.config.AUDIENCE_PING_INTERVAL;
import com.bytedance.android.livesdk.config.LIVE_ENABLE_STOP_PLAYER_AFTER_LOSS_AUDIO_FOCUS;
import com.bytedance.android.livesdk.room.api.IRoomEngine;
import com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdk.room.data.EnterExtra;
import com.bytedance.android.livesdk.room.data.RoomError;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomBasisData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04Sv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1144204Sv implements IRoomLifecycleObserver {
    public final AbstractC904960ZVj a;
    public final IRoomEngine b;
    public ILivePingController c;

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final String businessTypeV2() {
        return "RoomPingObserver";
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
        return null;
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

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomPreloadV2(Room room) {
        Intrinsics.checkNotNullParameter(room, "room");
    }

    public C1144204Sv(IRoomEngine roomEngine, AbstractC904960ZVj roomSession) {
        Intrinsics.checkNotNullParameter(roomSession, "roomSession");
        Intrinsics.checkNotNullParameter(roomEngine, "roomEngine");
        this.a = roomSession;
        this.b = roomEngine;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomEnterV2(Room room, EnterExtra enterExtra) {
        long jIntValue;
        Long nextPing;
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(enterExtra, "enterExtra");
        Room roomLJI = this.a.LJI();
        if (roomLJI != null) {
            IRoomModuleService iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
            ILivePingController iLivePingController = null;
            if (iRoomModuleService != null) {
                long id = roomLJI.getId();
                long streamId = roomLJI.getStreamId();
                String labels = roomLJI.getLabels();
                ILivePingController.PingListener pingListener = new ILivePingController.PingListener() { // from class: X.04Rr
                    @Override // com.bytedance.android.livesdk.chatroom.detail.ILivePingController.PingListener
                    public final void onIllegal(long j, long j2) {
                    }

                    @Override // com.bytedance.android.livesdk.chatroom.detail.ILivePingController.PingListener
                    public final void onRoomFinished() {
                        this.LIZ.b.endRoomV2(new EndReason.LIVE_END(true), "key_live_end_source", "sourcePingFinished");
                    }

                    @Override // com.bytedance.android.livesdk.chatroom.detail.ILivePingController.PingListener
                    public final void onUserNotInRoom() {
                        C1144204Sv c1144204Sv = this.LIZ;
                        c1144204Sv.getClass();
                        if (C1423605ax.LIZIZ().isLogin() && c1144204Sv.a.LJIIL != 0) {
                            c1144204Sv.b.enterRoomV2();
                        }
                    }

                    @Override // com.bytedance.android.livesdk.chatroom.detail.ILivePingController.PingListener
                    public final boolean onPingCheck() {
                        boolean zAreEqual;
                        Fragment fragmentInvoke;
                        ILivePlayerClient playerClient;
                        IMessageManager iMessageManager;
                        IRoomEventHub eventHub;
                        MutableLiveData<Boolean> playing;
                        ILivePlayerClient playerClient2 = RoomBaseSessionExtKt.getPlayerClient(this.LIZ.a);
                        if (playerClient2 != null && (eventHub = playerClient2.getEventHub()) != null && (playing = eventHub.getPlaying()) != null) {
                            zAreEqual = Intrinsics.areEqual(playing.getValue(), Boolean.FALSE);
                        } else {
                            zAreEqual = false;
                        }
                        if (!zAreEqual && LIVE_ENABLE_STOP_PLAYER_AFTER_LOSS_AUDIO_FOCUS.INSTANCE.getValue().booleanValue() && RoomBaseSessionExtKt.getPlayerClient(this.LIZ.a) != null && (fragmentInvoke = this.LIZ.a.LJJIJL.invoke()) != null && !fragmentInvoke.isResumed() && !((IMiddlewareRoomService) ServiceManager.LJIIJ(IMiddlewareRoomService.class)).isOnNeedMuteAudioFullPage() && ((playerClient = RoomBaseSessionExtKt.getPlayerClient(this.LIZ.a)) == null || playerClient.getAudioLostFocusTime() != -1)) {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            ILivePlayerClient playerClient3 = RoomBaseSessionExtKt.getPlayerClient(this.LIZ.a);
                            Intrinsics.checkNotNull(playerClient3);
                            if (jCurrentTimeMillis - playerClient3.getAudioLostFocusTime() > ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                                DataCenter dataCenter = this.LIZ.a.LJI;
                                if (dataCenter != null && (iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null)) != null) {
                                    iMessageManager.stopMessage(false);
                                }
                                AbstractC904960ZVj abstractC904960ZVj = this.LIZ.a;
                                ILivePlatformPlayer.DefaultImpls.resetPlayer$default(LivePlatformPlayerManager.curRoomPlayer(abstractC904960ZVj.LJIIL, abstractC904960ZVj.LJJLIIIIJ), false, false, null, 6, null);
                                this.LIZ.a.LJJJI = true;
                                return false;
                            }
                        }
                        return true;
                    }

                    @Override // com.bytedance.android.livesdk.chatroom.detail.ILivePingController.PingListener
                    public final void onPingError(int i) {
                        if (30004 == i) {
                            this.LIZ.b.endRoomV2(EndReason.PING_KICK_OUT.INSTANCE);
                            return;
                        }
                        IRoomEngine iRoomEngine = this.LIZ.b;
                        EndReason.LIVE_END live_end = new EndReason.LIVE_END(true);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("sourcePingExcept30004_");
                        sb.append(i);
                        iRoomEngine.endRoomV2(live_end, "key_live_end_source", StringBuilderCache.release(sb));
                    }
                };
                DataCenter dataCenter = this.a.LJI;
                IRoomBasisData basisRoomData = roomLJI.getBasisRoomData();
                if (basisRoomData != null && (nextPing = basisRoomData.getNextPing()) != null) {
                    jIntValue = nextPing.longValue();
                } else {
                    jIntValue = AUDIENCE_PING_INTERVAL.INSTANCE.getValue().intValue();
                }
                ILivePingController iLivePingControllerNewLivePingController = iRoomModuleService.newLivePingController(id, streamId, labels, false, pingListener, dataCenter, jIntValue);
                if (iLivePingControllerNewLivePingController != null) {
                    iLivePingControllerNewLivePingController.start();
                    iLivePingController = iLivePingControllerNewLivePingController;
                }
            }
            this.c = iLivePingController;
        }
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomExitV2(long j, String userId, boolean z, Room room, RoomError error, EndReason reason) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(reason, "reason");
        ILivePingController iLivePingController = this.c;
        if (iLivePingController != null) {
            iLivePingController.stop();
        }
        this.c = null;
    }
}
