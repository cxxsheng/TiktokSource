package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.constants.LinkmicScene;
import com.bytedance.android.live.room.IMiddlewareRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.detail.BaseRoomFetcher;
import com.bytedance.android.livesdk.chatroom.room.LiveRoomCacheManager;
import com.bytedance.android.livesdk.config.MULTI_LINK_ROOM_CACHE_ENABLE;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdk.room.data.EnterExtra;
import com.bytedance.android.livesdk.room.data.RoomError;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LinkerDetail;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomLinkInfo;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZwI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C919990ZwI implements IRoomLifecycleObserver {
    public final AbstractC904960ZVj a;

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final String businessTypeV2() {
        return "RoomLinkObserver";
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
    public final void onRoomBackgroundV2() {
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomEnterV2(Room room, EnterExtra enterExtra) {
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(enterExtra, "enterExtra");
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomPreloadV2(Room room) {
        Intrinsics.checkNotNullParameter(room, "room");
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomPrepareV2() {
    }

    public C919990ZwI(AbstractC904960ZVj roomSession) {
        Intrinsics.checkNotNullParameter(roomSession, "roomSession");
        this.a = roomSession;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onOrientationChangeV2(int i) {
        BaseRoomFetcher baseRoomFetcherNewRoomFetcher$default;
        MiddlewareRoomContext middlewareRoomContextLIZ = C1141104Rq.LIZ(this.a);
        ((InterfaceC1162304Zu) middlewareRoomContextLIZ.P2.LIZ(middlewareRoomContextLIZ, MiddlewareRoomContext.z8[68])).setValue(Boolean.TRUE);
        AbstractC904960ZVj abstractC904960ZVj = this.a;
        LiveMode liveMode = abstractC904960ZVj.LJIILLIIL;
        if (liveMode != LiveMode.THIRD_PARTY && liveMode != LiveMode.SCREEN_RECORD) {
            return;
        }
        BaseRoomFetcher.FetchListener fetchListener = new BaseRoomFetcher.FetchListener() { // from class: X.0ZwJ
            @Override // com.bytedance.android.livesdk.chatroom.detail.BaseRoomFetcher.FetchListener
            public final void LIZ(IRoom room) {
                RoomLinkInfo linkMicInfo;
                Intrinsics.checkNotNullParameter(room, "room");
                Room roomLJI = this.LIZ.a.LJI();
                if (roomLJI != null) {
                    roomLJI.linkMap = room.getLinkMap();
                    roomLJI.setWithLinkMic(room.isWithLinkMic());
                    Room room2 = (Room) ModelXCastToKt.toModel(room);
                    if (room2 != null) {
                        linkMicInfo = room2.getLinkMicInfo();
                    } else {
                        linkMicInfo = null;
                    }
                    roomLJI.setLinkMicInfo(linkMicInfo);
                    roomLJI.linkerDetail = (LinkerDetail) ModelXCastToKt.toModel(room.getLinkerDetail());
                }
                MiddlewareRoomContext middlewareRoomContextLIZ2 = C1141104Rq.LIZ(this.LIZ.a);
                ((InterfaceC1162304Zu) middlewareRoomContextLIZ2.P2.LIZ(middlewareRoomContextLIZ2, MiddlewareRoomContext.z8[68])).setValue(Boolean.FALSE);
                DataCenter dataCenter = this.LIZ.a.LJI;
                if (dataCenter != null) {
                    dataCenter.lambda$put$1("data_interact_update_room", room);
                }
            }

            @Override // com.bytedance.android.livesdk.chatroom.detail.BaseRoomFetcher.FetchListener
            public final void onFetchFailed(int i2, String errMsg, String str) {
                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fetchRoomStateForInteract, fetch fail:errorCode=");
                sb.append(i2);
                sb.append(",errMsg=");
                sb.append(errMsg);
                sb.append(", logID=");
                sb.append(str);
                ALogger.e("RoomLinkObserver", StringBuilderCache.release(sb));
            }
        };
        IRoomModuleService iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
        if (iRoomModuleService != null) {
            baseRoomFetcherNewRoomFetcher$default = IRoomModuleService.DefaultImpls.newRoomFetcher$default(iRoomModuleService, 2, fetchListener, this.a.LJIIL, null, 8, null);
        } else {
            baseRoomFetcherNewRoomFetcher$default = null;
        }
        abstractC904960ZVj.LJJII = baseRoomFetcherNewRoomFetcher$default;
        BaseRoomFetcher baseRoomFetcher = this.a.LJJII;
        if (baseRoomFetcher == null) {
            return;
        }
        baseRoomFetcher.start();
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomExitV2(long j, String userId, boolean z, Room room, RoomError error, EndReason reason) {
        boolean z2;
        boolean z3;
        LinkerDetail linkerDetail;
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (!MULTI_LINK_ROOM_CACHE_ENABLE.INSTANCE.getValue().booleanValue()) {
            boolean zContainMultiLinkScene = LinkmicScene.containMultiLinkScene(room);
            boolean z4 = false;
            if (room != null && (linkerDetail = room.linkerDetail) != null && linkerDetail.uiLayout != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentUiLayout() != 0) {
                z4 = true;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("check need remove room from RoomCacheManager, room_id: ");
            sb.append(j);
            sb.append(", user_id: ");
            sb.append(userId);
            sb.append(", reason = ");
            sb.append(reason);
            sb.append(", room: ");
            sb.append(room);
            sb.append(",\n [");
            sb.append(zContainMultiLinkScene);
            sb.append(", ");
            sb.append(z2);
            sb.append(", ");
            sb.append(z3);
            sb.append(", ");
            sb.append(z4);
            sb.append(']');
            C0Q4F.LJ("RoomLinkObserver", StringBuilderCache.release(sb));
            if ((zContainMultiLinkScene || z2 || z3 || z4) && room != null) {
                long id = room.getId();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("remove room from RoomCacheManager, room_id: ");
                sb2.append(id);
                C0Q4F.LJ("RoomLinkObserver", StringBuilderCache.release(sb2));
                ((LiveRoomCacheManager) ((IMiddlewareRoomService) ServiceManager.LJIIJ(IMiddlewareRoomService.class)).roomCacheManager()).LIZLLL(id);
                ((IRoomModuleService) ServiceManager.LJIIJ(IRoomModuleService.class)).getPreEnterRoomManager().removeSplitEnterData(id);
            }
        }
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null) {
            iInteractService.exitRoom();
        }
    }
}
