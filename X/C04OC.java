package X;

import com.bytedance.android.livesdk.floatview.VideoFloatWindowManager;
import com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdk.room.data.EnterExtra;
import com.bytedance.android.livesdk.room.data.RoomError;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04OC, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04OC implements IRoomLifecycleObserver {
    public final boolean a;

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final String businessTypeV2() {
        return "live_float_window";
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

    public C04OC() {
        boolean zBooleanValue;
        Boolean value = C04OD.LIZ.getValue();
        if (value != null) {
            zBooleanValue = value.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.a = zBooleanValue;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomPreloadV2(Room room) {
        Intrinsics.checkNotNullParameter(room, "room");
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomEnterV2(Room room, EnterExtra enterExtra) {
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(enterExtra, "enterExtra");
        if (!this.a) {
            return;
        }
        C2388441IVb c2388441IVb = VideoFloatWindowManager.f;
        C04OK.LIZ().b = room;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomExitV2(long j, String userId, boolean z, Room room, RoomError error, EndReason reason) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (!this.a) {
            return;
        }
        C2388441IVb c2388441IVb = VideoFloatWindowManager.f;
        Room room2 = C04OK.LIZ().b;
        if (room2 != null && (lValueOf = Long.valueOf(room2.getId())) != null && lValueOf.longValue() == j) {
            C04OK.LIZ().b = null;
        }
    }
}
