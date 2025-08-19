package X;

import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.Room;
import java.util.HashMap;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0PIR, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PIR {
    public static final void LIZ(String str, String str2, HashMap<String, String> map) {
        String string;
        map.put("game_id", str2);
        Room roomLIZJ = HostProxy.getHostService().getLiveService().LIZJ();
        if (roomLIZJ != null) {
            Long roomId = roomLIZJ.getRoomId();
            if (roomId != null && (string = roomId.toString()) != null && (!StringsKt__StringsKt.isBlank(string))) {
                map.put("room_id", string);
            }
            String ownerUserId = roomLIZJ.getOwnerUserId();
            if (ownerUserId != null && (!StringsKt__StringsKt.isBlank(ownerUserId))) {
                map.put("promoter_id", ownerUserId);
            }
        }
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        GamecpTracker.LJJII(str, map);
    }
}
