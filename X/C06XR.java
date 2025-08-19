package X;

import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.HashMap;

/* renamed from: X.06XR, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06XR {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(IRoom iRoom) {
        String idStr;
        String ownerUserIdString;
        HashMap map = new HashMap();
        map.put("event_belong", "live");
        map.put("event_type", "click");
        map.put("event_page", "live_detail");
        map.put("event_module", "top_tab");
        if (iRoom == null || (idStr = iRoom.getIdStr()) == null) {
            idStr = "";
        }
        map.put("room_id", idStr);
        if (iRoom != null) {
            ownerUserIdString = iRoom.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        map.put("anchor_id", String.valueOf(ownerUserIdString));
        MiddlewareLiveLogger.inst().sendLog("livesdk_audience_list_click_v2", map, new C274780Aj3());
    }
}
