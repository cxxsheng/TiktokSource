package X;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.HashMap;

/* renamed from: X.04SR, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04SR {
    public static HashMap<String, String> LIZ(DataCenter dataCenter) {
        String idStr;
        if (dataCenter == null) {
            return new HashMap<>();
        }
        Room room = (Room) dataCenter.get("data_room", (String) null);
        if (room == null) {
            return new HashMap<>();
        }
        HashMap<String, String> map = new HashMap<>();
        if (room.getOwner() == null) {
            idStr = "0";
        } else {
            idStr = room.getOwner().getIdStr();
        }
        map.put("anchor_id", String.valueOf(idStr));
        map.put("room_id", String.valueOf(room.getId()));
        map.put("enter_from_merge", "live_detail");
        map.put("enter_method", "anchor_recommend");
        map.put("action_type", "click");
        return map;
    }

    public static void LIZIZ(DataCenter dataCenter, String str, boolean z) {
        String str2;
        HashMap<String, String> mapLIZ = LIZ(dataCenter);
        mapLIZ.put("recommend_anchor_id", String.valueOf(str));
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        mapLIZ.put("is_live_on", str2);
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_recommend_show", mapLIZ, new C274780Aj3(), Room.class);
    }
}
