package X;

import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ngF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1448200ngF {
    public static final /* synthetic */ int LIZ = 0;

    public static Map LIZ() {
        Room currentRoom;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ILiveRoomService iLiveRoomService = (ILiveRoomService) ServiceManager.getService(IRoomService.class);
        if (iLiveRoomService != null && (currentRoom = iLiveRoomService.getCurrentRoom()) != null) {
            linkedHashMap.put("room_id", String.valueOf(currentRoom.getId()));
            linkedHashMap.put("anchor_id", currentRoom.getAnchorId());
            linkedHashMap.put("live_type", currentRoom.getStreamType().sceneName);
        }
        return linkedHashMap;
    }

    public static void LIZJ(int i, String clickType) {
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        Map<String, String> mapLIZ = LIZ();
        mapLIZ.put("selection_type", clickType);
        mapLIZ.put("is_multi_process", String.valueOf(i));
        C2359291HGy.LIZLLL().sendLog("livesdk_live_restart_popup_click", mapLIZ, C274780Aj3.class);
    }

    public static void LIZIZ(String pushReason, String businessScene, Map customParam) {
        Intrinsics.checkNotNullParameter(pushReason, "pushReason");
        Intrinsics.checkNotNullParameter(businessScene, "businessScene");
        Intrinsics.checkNotNullParameter(customParam, "customParam");
        Map<String, String> mapLIZ = LIZ();
        mapLIZ.put("push_reason", pushReason);
        mapLIZ.put("business_scene", businessScene);
        mapLIZ.putAll(customParam);
        C2359291HGy.LIZLLL().sendLog("livesdk_live_common_inner_push", mapLIZ, C274780Aj3.class);
    }
}
