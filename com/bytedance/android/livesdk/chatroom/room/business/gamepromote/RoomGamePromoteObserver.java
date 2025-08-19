package com.bytedance.android.livesdk.chatroom.room.business.gamepromote;

import X.C04MP;
import X.C04YG;
import X.C0AZV;
import X.C2359291HGy;
import X.C308870Bww;
import X.C308880Bwx;
import X.C929890aCG;
import android.os.SystemClock;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostGameCP;
import com.bytedance.android.livehostapi.business.IMiddlewareHostGameCP;
import com.bytedance.android.livehostapi.business.depend.gamecp.IGameCpLiveService;
import com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_GAME_PROMOTE_PRELOAD_ENDBALED;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdk.room.data.RoomError;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomGameData;
import com.bytedance.android.livesdkapi.depend.model.live.RoomGameDataChannelConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class RoomGamePromoteObserver implements IRoomLifecycleObserver {
    public final RoomSession a;
    public final CompositeDisposable b;
    public CompositeDisposable c;
    public long d;

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final String businessTypeV2() {
        return "RoomGamePromoteObserver";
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
    public final void onRoomPrepareV2() {
    }

    public RoomGamePromoteObserver(RoomSession roomSession) {
        Intrinsics.checkNotNullParameter(roomSession, "roomSession");
        this.a = roomSession;
        this.b = new CompositeDisposable();
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onOrientationChangeV2(int i) {
        IGameCpLiveService gameCpLiveService;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.a.LJI, 0L, 2);
        if (roomContextLIZLLL != null) {
            roomContextLIZLLL.M5 = true;
            System.currentTimeMillis();
        }
        DataCenter dataCenter = this.a.LJI;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_has_orientation_change", Boolean.TRUE);
        }
        IMiddlewareHostGameCP iMiddlewareHostGameCP = (IMiddlewareHostGameCP) ServiceManager.getService(IHostGameCP.class);
        if (iMiddlewareHostGameCP != null && (gameCpLiveService = iMiddlewareHostGameCP.getGameCpLiveService()) != null) {
            gameCpLiveService.onOrientationChange(i);
        }
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomPreloadV2(Room room) {
        String strLIZ;
        ILiveLogFilter filter;
        Map<String, String> map;
        Intrinsics.checkNotNullParameter(room, "room");
        String dygamePromoteInstanceId = room.getDygamePromoteInstanceId();
        if (dygamePromoteInstanceId != null && (filter = C2359291HGy.LIZLLL().getFilter(C308880Bwx.class)) != null && (filter instanceof C308870Bww) && (map = filter.getMap()) != null) {
            map.put("promote_instance_id", dygamePromoteInstanceId);
        }
        Boolean value = LiveConfigSettingKeysCollection$LIVE_GAME_PROMOTE_PRELOAD_ENDBALED.INSTANCE.getValue();
        DataCenter dataCenter = this.a.LJI;
        if (dataCenter != null) {
            strLIZ = DataCenterExtensionsKt.LIZ(null, dataCenter);
        } else {
            strLIZ = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRoomPreloadV2  roomID=");
        sb.append(room.getId());
        sb.append(",isGameRoom=");
        sb.append(room.isGameCPRoom());
        sb.append(",onLine=");
        sb.append(value);
        sb.append(",uniqueKey=");
        sb.append(strLIZ);
        ALogger.i("game-promote-backend", StringBuilderCache.release(sb));
        if (value.booleanValue()) {
            C04YG c04yg = RoomContext.R9;
            long id = room.getId();
            c04yg.getClass();
            RoomContext roomContextLIZ = C04YG.LIZ(id, null);
            if (roomContextLIZ != null && roomContextLIZ.k7) {
                ALogger.i("game-promote-backend", "preload has execute,return ");
                return;
            }
            if (!C929890aCG.LIZ.getValue().LIZ()) {
                if (C0AZV.LIZIZ(room)) {
                    LIZ(room, strLIZ);
                }
            } else if (C0AZV.LIZ(room)) {
                LIZ(room, strLIZ);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("preloadIntroduceCard: isGameCpRoom-->");
            sb2.append(C0AZV.LIZ(room));
            sb2.append(" isIntroducing-->");
            sb2.append(C0AZV.LIZIZ(room));
            ALogger.i("CardLoadOpt", StringBuilderCache.release(sb2));
        }
    }

    public static void LIZ(Room room, String str) {
        RoomGameDataChannelConfig roomGameDataChannelConfig;
        IGameCpLiveService gameCpLiveService;
        String gameId;
        RoomGameData roomGameData = room.roomGameData;
        if (roomGameData != null) {
            roomGameDataChannelConfig = roomGameData.getRoomGameDataChannelConfig();
        } else {
            roomGameDataChannelConfig = null;
        }
        C04YG c04yg = RoomContext.R9;
        long id = room.getId();
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(id, null);
        if (roomContextLIZ != null) {
            roomContextLIZ.k7 = true;
        }
        IMiddlewareHostGameCP iMiddlewareHostGameCP = (IMiddlewareHostGameCP) ServiceManager.getService(IHostGameCP.class);
        if (iMiddlewareHostGameCP != null && (gameCpLiveService = iMiddlewareHostGameCP.getGameCpLiveService()) != null) {
            String strValueOf = String.valueOf(room.getRoomId());
            String anchorId = room.getAnchorId();
            Intrinsics.checkNotNullExpressionValue(anchorId, "getAnchorId(...)");
            String str2 = "";
            if (roomGameDataChannelConfig == null || (gameId = roomGameDataChannelConfig.getGameId()) == null) {
                gameId = "";
            }
            if (str != null) {
                str2 = str;
            }
            gameCpLiveService.roomEnterGameCpForPreload(strValueOf, anchorId, "preload", gameId, str2);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRoomPreloadV2 ");
        sb.append(ServiceManager.getService(IHostGameCP.class));
        sb.append(' ');
        ALogger.e("game-promote-backend", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Removed duplicated region for block: B:149:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0148  */
    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onRoomEnterV2(com.bytedance.android.livesdkapi.depend.model.live.Room r28, com.bytedance.android.livesdk.room.data.EnterExtra r29) {
        /*
            Method dump skipped, instructions count: 848
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.room.business.gamepromote.RoomGamePromoteObserver.onRoomEnterV2(com.bytedance.android.livesdkapi.depend.model.live.Room, com.bytedance.android.livesdk.room.data.EnterExtra):void");
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomExitV2(long j, String userId, boolean z, Room room, RoomError error, EndReason reason) {
        RoomGameData roomGameData;
        RoomGameDataChannelConfig roomGameDataChannelConfig;
        String gameId;
        String fusionTagId;
        Object obj;
        String strLIZ;
        String str;
        Map<String, String> map;
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(reason, "reason");
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C308880Bwx.class);
        String idString = null;
        String str2 = "";
        if (filter != null && (filter instanceof C308870Bww) && (map = filter.getMap()) != null) {
            map.put("promote_instance_id", "");
        }
        RoomSession roomSession = this.a;
        IHostGameCP iHostGameCP = (IHostGameCP) ServiceManager.getService(IHostGameCP.class);
        if (iHostGameCP != null) {
            DataCenter dataCenter = roomSession.LJI;
            if (dataCenter == null || (strLIZ = DataCenterExtensionsKt.LIZ(Long.valueOf(j), dataCenter)) == null) {
                strLIZ = "";
            }
            DataCenter dataCenter2 = roomSession.LJI;
            if (dataCenter2 != null && DataCenterMiddlewareExKt.isInPreview(dataCenter2)) {
                str = "PREVIEW";
            } else {
                str = "DEFAULT";
            }
            iHostGameCP.LLLZZIL(j, strLIZ, str);
        }
        this.b.dispose();
        CompositeDisposable compositeDisposable = this.c;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        Room room2 = (Room) ModelXCastToKt.toModel(room);
        C04MP roomLogger = this.a.LJJJJJ().getRoomLogger();
        long jLongValue = 0;
        if (roomLogger.LIZ() > 0 && SystemClock.uptimeMillis() - this.d >= 1000) {
            this.d = SystemClock.uptimeMillis();
            if (room2 != null && (roomGameData = room2.roomGameData) != null && (roomGameDataChannelConfig = roomGameData.getRoomGameDataChannelConfig()) != null && (gameId = roomGameDataChannelConfig.getGameId()) != null && gameId.length() != 0 && (fusionTagId = roomGameDataChannelConfig.getFusionTagId()) != null && fusionTagId.length() != 0) {
                HashMap map2 = new HashMap();
                String gameId2 = roomGameDataChannelConfig.getGameId();
                if (gameId2 == null) {
                    gameId2 = "";
                }
                map2.put("game_id", gameId2);
                String creativeId = LiveAdLog.inst().getCreativeId();
                String strValueOf = "0";
                if (creativeId == null || creativeId.length() <= 0 || creativeId.length() <= 0) {
                    obj = "0";
                } else {
                    obj = ProfileManager.VERSION;
                }
                map2.put("is_ads", obj);
                IUser iUserAuthor = room2.author();
                if (iUserAuthor != null) {
                    idString = iUserAuthor.getIdString();
                }
                map2.put("host_id", String.valueOf(idString));
                map2.put("content_id", String.valueOf(room2.getId()));
                map2.put(Scene.SCENE_SERVICE, "0");
                String requestId = room2.getRequestId();
                if (requestId != null) {
                    str2 = requestId;
                }
                map2.put("req_id", str2);
                map2.put("watch_type", "watch_live");
                try {
                    strValueOf = String.valueOf(roomLogger.getDuration() / 1000);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ch.r.bu.gam27.roo9", "dcha2molin", "java/lang/Exception", ProfileManager.VERSION);
                }
                map2.put("duration", strValueOf);
                Long liveStayLimit = roomGameDataChannelConfig.getLiveStayLimit();
                if (liveStayLimit != null) {
                    jLongValue = liveStayLimit.longValue();
                }
                map2.put("watch_limit", String.valueOf(jLongValue));
                IHostGameCP iHostGameCP2 = (IHostGameCP) ServiceManager.getService(IHostGameCP.class);
                if (iHostGameCP2 != null) {
                    iHostGameCP2.LLLLLILLIL("douyin_game_content_consume_watch_monitor", map2);
                }
            }
        }
        IHostGameCP iHostGameCP3 = (IHostGameCP) ServiceManager.getService(IHostGameCP.class);
        if (iHostGameCP3 != null) {
            iHostGameCP3.clearLivePromoteIconShowStatus();
        }
    }
}
