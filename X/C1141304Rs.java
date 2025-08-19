package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04Rs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1141304Rs {
    public static final /* synthetic */ int LIZ = 0;

    public static Map LIZ() {
        String str;
        String str2;
        Room currentRoomFromRoomContext;
        String idString;
        String idStr;
        String requestId;
        User owner;
        Map<String, String> map;
        Map<String, String> map2;
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        String str3 = "";
        if (filter == null || (map2 = filter.getMap()) == null || (str = map2.get("enter_from_merge")) == null) {
            str = "";
        }
        if (filter == null || (map = filter.getMap()) == null || (str2 = map.get("enter_method")) == null) {
            str2 = "";
        }
        ILiveRoomService iLiveRoomService = (ILiveRoomService) ServiceManager.getService(IRoomService.class);
        if (iLiveRoomService != null) {
            currentRoomFromRoomContext = iLiveRoomService.getCurrentRoomFromRoomContext();
        } else {
            currentRoomFromRoomContext = null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (currentRoomFromRoomContext == null || (owner = currentRoomFromRoomContext.getOwner()) == null || (idString = owner.getIdString()) == null) {
            idString = "";
        }
        linkedHashMap.put("anchor_id", idString);
        if (currentRoomFromRoomContext == null || (idStr = currentRoomFromRoomContext.getIdStr()) == null) {
            idStr = "";
        }
        linkedHashMap.put("room_id", idStr);
        linkedHashMap.put("enter_from_merge", str);
        linkedHashMap.put("enter_method", str2);
        linkedHashMap.put("action_type", "click");
        if (currentRoomFromRoomContext != null && (requestId = currentRoomFromRoomContext.getRequestId()) != null) {
            str3 = requestId;
        }
        linkedHashMap.put("request_id", str3);
        return linkedHashMap;
    }

    public static void LIZIZ(String beforeNama, String afterName) {
        Intrinsics.checkNotNullParameter(beforeNama, "beforeNama");
        Intrinsics.checkNotNullParameter(afterName, "afterName");
        Map<String, String> mapLIZ = LIZ();
        mapLIZ.put("tab_name_before", beforeNama);
        mapLIZ.put("tab_name_after", afterName);
        C2359291HGy.LIZLLL().sendLog("livesdk_drawer_tab_change", mapLIZ, new Object[0]);
    }
}
