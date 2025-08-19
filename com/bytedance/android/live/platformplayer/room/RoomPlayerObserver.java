package com.bytedance.android.live.platformplayer.room;

import X.AbstractC904960ZVj;
import android.view.View;
import android.view.ViewParent;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.platformplayer.extrarender.PlayerExtraRenderObserver;
import com.bytedance.android.live.platformplayer.service.ILivePlatformPlayerService;
import com.bytedance.android.live.platformplayer.service.IStreamAutoAdapterService;
import com.bytedance.android.live.platformplayer.utils.RoomBaseSessionExtKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.room.api.IRoomEngine;
import com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdk.room.data.EnterExtra;
import com.bytedance.android.livesdk.room.data.RoomError;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.resolution.IResolutionService;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.view.IRenderView;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class RoomPlayerObserver implements IRoomLifecycleObserver {
    public final IRoomEngine a;
    public final AbstractC904960ZVj b;
    public final Lazy c;

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final String businessTypeV2() {
        return "RoomPlayerObserver";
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
        ILivePlayerClient playerClient = RoomBaseSessionExtKt.getPlayerClient(this.b);
        if (playerClient != null) {
            playerClient.unmute("RoomPlayerObserver.onRoomPreloadV2");
        }
    }

    public RoomPlayerObserver(IRoomEngine roomEngine, AbstractC904960ZVj roomSession) {
        Intrinsics.checkNotNullParameter(roomEngine, "roomEngine");
        Intrinsics.checkNotNullParameter(roomSession, "roomSession");
        this.a = roomEngine;
        this.b = roomSession;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 290));
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomEnterV2(Room room, EnterExtra enterExtra) {
        ViewParent viewParentLJIILLIIL;
        IStreamAutoAdapterService iStreamAutoAdapterServiceStreamAutoAdapterService;
        IRenderView renderView;
        View selfView;
        IResolutionService iResolutionService;
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(enterExtra, "enterExtra");
        AbstractC904960ZVj abstractC904960ZVj = this.b;
        if (!abstractC904960ZVj.LJJJJ) {
            this.a.startPullStreamV2("room_enter", false);
            ILivePlayerClient playerClient = RoomBaseSessionExtKt.getPlayerClient(abstractC904960ZVj);
            if (playerClient != null) {
                playerClient.unmute("RoomPlayerObserver.onRoomEnterV2");
            }
        }
        if (LivePlatformPlayerManager.getPlayerConfig().getFixResolutionInit() && (iResolutionService = (IResolutionService) ServiceManager.getService(IResolutionService.class)) != null) {
            iResolutionService.initRoomResolutionSetting(abstractC904960ZVj.LJI);
        }
        IResolutionService iResolutionService2 = (IResolutionService) ServiceManager.getService(IResolutionService.class);
        if (iResolutionService2 != null) {
            iResolutionService2.onRoomEnter(abstractC904960ZVj.LIZ, abstractC904960ZVj.LJ(), abstractC904960ZVj.LJIIL, abstractC904960ZVj.LJI);
        }
        if (room.isCompoundScene() && room.getCompoundSceneType() == 2) {
            ((PlayerExtraRenderObserver) this.c.getValue()).LIZ();
        }
        ILivePlayerClient playerClient2 = RoomBaseSessionExtKt.getPlayerClient(abstractC904960ZVj);
        LivePlayerView livePlayerView = null;
        if (playerClient2 != null && (renderView = playerClient2.getRenderView()) != null && (selfView = renderView.getSelfView()) != null) {
            viewParentLJIILLIIL = UtilityKotlinExtentionsKt.LJIILLIIL(selfView);
        } else {
            viewParentLJIILLIIL = null;
        }
        if (viewParentLJIILLIIL instanceof LivePlayerView) {
            livePlayerView = (LivePlayerView) viewParentLJIILLIIL;
        }
        ILivePlatformPlayerService iLivePlatformPlayerService = (ILivePlatformPlayerService) ServiceManager.getService(ILivePlatformPlayerService.class);
        if (iLivePlatformPlayerService != null && (iStreamAutoAdapterServiceStreamAutoAdapterService = iLivePlatformPlayerService.streamAutoAdapterService()) != null) {
            iStreamAutoAdapterServiceStreamAutoAdapterService.onRoomEnter(abstractC904960ZVj.LJI, livePlayerView);
        }
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomExitV2(long j, String userId, boolean z, Room room, RoomError error, EndReason reason) {
        IStreamAutoAdapterService iStreamAutoAdapterServiceStreamAutoAdapterService;
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(reason, "reason");
        ILivePlatformPlayerService iLivePlatformPlayerService = (ILivePlatformPlayerService) ServiceManager.getService(ILivePlatformPlayerService.class);
        if (iLivePlatformPlayerService != null && (iStreamAutoAdapterServiceStreamAutoAdapterService = iLivePlatformPlayerService.streamAutoAdapterService()) != null) {
            iStreamAutoAdapterServiceStreamAutoAdapterService.l1(j, this.b.LJI);
        }
        IResolutionService iResolutionService = (IResolutionService) ServiceManager.getService(IResolutionService.class);
        if (iResolutionService != null) {
            iResolutionService.clearAutoModeFlag();
        }
        if (room != null && room.isCompoundScene() && room.getCompoundSceneType() == 2) {
            ((PlayerExtraRenderObserver) this.c.getValue()).LIZIZ();
        }
        IResolutionService iResolutionService2 = (IResolutionService) ServiceManager.getService(IResolutionService.class);
        if (iResolutionService2 != null) {
            iResolutionService2.onRoomExit(j);
        }
    }
}
