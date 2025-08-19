package X;

import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.interactivity.api.commentcontrol.utils.CommentControlSwitchHelper;
import com.bytedance.android.livesdk.interactivity.api.publicscreenpanel.enums.PanelItemSymbol;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BVZ, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BVZ {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(boolean z, long j, Map extra) {
        Object obj;
        String idStr;
        InterfaceC1162204Zt<Room> room;
        Room value;
        InterfaceC1162204Zt<Room> room2;
        Room value2;
        Intrinsics.checkNotNullParameter(extra, "extra");
        HashMap map = new HashMap();
        map.putAll(extra);
        map.put("item_id", String.valueOf(j));
        String str = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("is_anchor", obj);
        if (j == PanelItemSymbol.COMMENT_CONTROL_MODE.getId()) {
            C04YG c04yg = RoomContext.R9;
            String ownerUserIdString = null;
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
            if (roomContextLIZLLL != null && (room2 = roomContextLIZLLL.getRoom()) != null && (value2 = room2.getValue()) != null) {
                idStr = value2.getIdStr();
            } else {
                idStr = null;
            }
            map.put("anchor_id", idStr);
            RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
            if (roomContextLIZLLL2 != null && (room = roomContextLIZLLL2.getRoom()) != null && (value = room.getValue()) != null) {
                ownerUserIdString = value.getOwnerUserIdString();
            }
            map.put("room_id", ownerUserIdString);
            long jLIZJ = CommentControlSwitchHelper.LIZJ();
            if (jLIZJ == 0 || jLIZJ != 1) {
                str = "0";
            }
            map.put("item_style", str);
        }
        C2359291HGy.LIZLLL().sendLog("live_public_screen_action_sheet_item_click", map, Room.class);
    }
}
