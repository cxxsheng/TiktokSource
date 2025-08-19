package X;

import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdk.room.data.EnterExtra;
import com.bytedance.android.livesdk.room.data.RoomError;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.landscape.LandscapeScene;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.roomchannel.PreviewLandScapeUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04NX, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04NX implements IRoomLifecycleObserver {
    public final RoomSession a;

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
    public final String businessTypeV2() {
        return IRoomLifecycleObserver.DefaultImpls.businessTypeV2(this);
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomPreloadV2(Room room) {
        Intrinsics.checkNotNullParameter(room, "room");
    }

    public C04NX(RoomSession roomSession) {
        Intrinsics.checkNotNullParameter(roomSession, "roomSession");
        this.a = roomSession;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomEnterV2(Room room, EnterExtra enterExtra) {
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(enterExtra, "enterExtra");
        IRoomLifecycleObserver.DefaultImpls.LIZ(room, enterExtra);
        final Room room2 = this.a.LJLLLLLL;
        if (room2 != null) {
            Runnable runnable = new Runnable() { // from class: X.04NW
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    PreviewLandScapeUtils previewLandScapeUtils = PreviewLandScapeUtils.INSTANCE;
                    if (previewLandScapeUtils.isPreviewLandScapeEnter()) {
                        previewLandScapeUtils.setPreviewLandScapeEnter(false);
                        C281180AtN.LJ(new Pair(Long.valueOf(room2.getRoomId()), LandscapeScene.ROTATE));
                        C2359291HGy.LJII = ProfileManager.VERSION;
                        MiddlewareLiveLogger.LJ = ProfileManager.VERSION;
                        RxBus.LIZJ().LIZ(new C1139804Rd(2, 4));
                        HashMap map = new HashMap();
                        map.put("room_id", String.valueOf(room2.getRoomId()));
                        map.put("type", "portrait_to_landscape");
                        LiveTraceLogger liveTraceLoggerInst = LiveTraceLogger.inst();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("click previewLandScapebutton to change to landscape, room id is ");
                        sb.append(room2.getRoomId());
                        String strRelease = StringBuilderCache.release(sb);
                        liveTraceLoggerInst.getClass();
                        AbstractC212611182c.LIZ("ttlive_orientation_change", strRelease);
                    }
                }
            };
            Long value = new SSettingKey<Long>() { // from class: X.04NZ
            }.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            MainThreadPostUtils.LIZJ(runnable, value.longValue());
        }
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomExitV2(long j, String str, boolean z, Room room, RoomError roomError, EndReason endReason) {
        IRoomLifecycleObserver.DefaultImpls.onRoomExitV2(this, j, str, z, room, roomError, endReason);
    }
}
