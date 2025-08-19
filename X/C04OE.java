package X;

import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.room.api.RoomLifecycleObserverAdapter;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdk.room.data.EnterExtra;
import com.bytedance.android.livesdk.room.data.RoomError;
import com.bytedance.android.livesdkapi.depend.model.live.PicoInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.04OE, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04OE extends RoomLifecycleObserverAdapter {
    @Override // com.bytedance.android.livesdk.room.api.RoomLifecycleObserverAdapter, com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final String businessTypeV2() {
        return "PicoVRRoom";
    }

    @Override // com.bytedance.android.livesdk.room.api.RoomLifecycleObserverAdapter, com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomExitV2(long j, String userId, boolean z, Room room, RoomError error, EndReason reason) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(reason, "reason");
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomEnterV2(Room room, EnterExtra enterExtra) {
        JSONObject jsonObj;
        PicoInfo picoInfo;
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(enterExtra, "enterExtra");
        ILivePlayerClient iLivePlayerClientCurPlayer = LivePlatformPlayerManager.curPlayer(room.getRoomId(), false);
        if (iLivePlayerClientCurPlayer != null) {
            Room room2 = (Room) ModelXCastToKt.toModel(room);
            if (room2 != null && (picoInfo = room2.picoInfo) != null) {
                jsonObj = picoInfo.toJsonObj();
            } else {
                jsonObj = null;
            }
            iLivePlayerClientCurPlayer.updateVRBgImage(jsonObj);
        }
    }
}
