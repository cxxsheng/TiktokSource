package X;

import com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdk.room.data.EnterExtra;
import com.bytedance.android.livesdk.room.data.RoomError;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.logsdk.format.Spm;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zvx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C919780Zvx implements IRoomLifecycleObserver {
    public final String a;

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final String businessTypeV2() {
        return "RoomTaskALogger";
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

    public static boolean LIZ() {
        Boolean ENABLE_ROOM_LOG = C919790Zvy.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(ENABLE_ROOM_LOG, "ENABLE_ROOM_LOG");
        return ENABLE_ROOM_LOG.booleanValue();
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomPreloadV2(Room room) {
        Intrinsics.checkNotNullParameter(room, "room");
    }

    public C919780Zvx(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.a = sessionId;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomEnterV2(Room room, EnterExtra enterExtra) {
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(enterExtra, "enterExtra");
        if (!LIZ()) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("room_id", Long.valueOf(room.getId()));
        long id = room.getId();
        Spm.Companion.getClass();
        Spm spmLIZ = C1614140rzt.LIZ("a100.b8000");
        spmLIZ.businessId(this.a);
        spmLIZ.args(linkedHashMap);
        spmLIZ.addArg("state", "enter");
        spmLIZ.addArg("room_id", Long.valueOf(id));
        C928320a9j.LIZ(spmLIZ, "room_enter");
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomExitV2(long j, String userId, boolean z, Room room, RoomError error, EndReason reason) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (!LIZ()) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("room_id", Long.valueOf(j));
        linkedHashMap.put("notification", Boolean.valueOf(z));
        linkedHashMap.put("error_msg", error.LIZJ);
        int i = error.LIZIZ;
        Spm.Companion.getClass();
        Spm spmLIZ = C1614140rzt.LIZ("a100.b8000");
        spmLIZ.businessId(this.a);
        spmLIZ.result(i);
        spmLIZ.args(linkedHashMap);
        spmLIZ.addArg("state", "exit");
        spmLIZ.addArg("room_id", Long.valueOf(j));
        C928320a9j.LIZ(spmLIZ, "room_enter");
    }
}
