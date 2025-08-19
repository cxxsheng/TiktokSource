package X;

import com.bytedance.android.live.ai.api.IAiService;
import com.bytedance.android.live.ai.api.IRoomLifecycleObserverAdapter;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdk.room.data.EnterExtra;
import com.bytedance.android.livesdk.room.data.RoomError;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZdR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C908300ZdR implements IRoomLifecycleObserver {
    public List<IRoomLifecycleObserverAdapter> a;

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final String businessTypeV2() {
        return "RoomAiObserver";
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
    public final void onRoomPrepareV2() {
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomBackgroundV2() {
        List<IRoomLifecycleObserverAdapter> list = this.a;
        if (list != null) {
            for (IRoomLifecycleObserverAdapter iRoomLifecycleObserverAdapter : list) {
                if (iRoomLifecycleObserverAdapter != null) {
                    iRoomLifecycleObserverAdapter.onRoomBackground();
                }
            }
        }
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomPreloadV2(Room room) {
        Intrinsics.checkNotNullParameter(room, "room");
    }

    public C908300ZdR(RoomSession session) {
        List<IRoomLifecycleObserverAdapter> roomLifecycleObserverList;
        Intrinsics.checkNotNullParameter(session, "session");
        IAiService iAiService = (IAiService) ServiceManager.getService(IAiService.class);
        if (iAiService != null) {
            roomLifecycleObserverList = iAiService.getRoomLifecycleObserverList();
        } else {
            roomLifecycleObserverList = null;
        }
        this.a = roomLifecycleObserverList;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomEnterV2(Room room, EnterExtra enterExtra) {
        IAiService iAiService;
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(enterExtra, "enterExtra");
        if (LiveFlavorUtils.isDouyin && C908210ZdI.LIZ.getValue().LJII() && (iAiService = (IAiService) ServiceManager.getService(IAiService.class)) != null) {
            iAiService.triggerSRPredict();
        }
        List<IRoomLifecycleObserverAdapter> list = this.a;
        if (list != null) {
            for (IRoomLifecycleObserverAdapter iRoomLifecycleObserverAdapter : list) {
                if (iRoomLifecycleObserverAdapter != null) {
                    iRoomLifecycleObserverAdapter.LJL(room);
                }
            }
        }
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomExitV2(long j, String userId, boolean z, Room room, RoomError error, EndReason reason) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(reason, "reason");
        List<IRoomLifecycleObserverAdapter> list = this.a;
        if (list != null) {
            for (IRoomLifecycleObserverAdapter iRoomLifecycleObserverAdapter : list) {
                if (iRoomLifecycleObserverAdapter != null) {
                    iRoomLifecycleObserverAdapter.onRoomExit(j, userId);
                }
            }
        }
    }
}
