package X;

import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04SI, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04SI {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(boolean z, boolean z2) {
        InterfaceC1162204Zt<Room> room;
        Room value;
        Object obj;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
            String ownerUserIdString = value.getOwnerUserIdString();
            Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
            String strValueOf = String.valueOf(value.getRoomId());
            StringBuilder sb = StringBuilderCache.get();
            sb.append(value.getOwnerUserIdString());
            sb.append('_');
            sb.append(value.getCreateTime());
            String strRelease = StringBuilderCache.release(sb);
            ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
            HashMap map = new HashMap();
            map.put("anchor_id", ownerUserIdString);
            map.put("room_id", strValueOf);
            map.put("enter_method", "live_room_head");
            map.put("appointment_id", strRelease);
            String str = "0";
            if (z) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            map.put("is_able_click", obj);
            if (z2) {
                str = ProfileManager.VERSION;
            }
            map.put("is_anchor", str);
            if (filter.getMap().containsKey("enter_from_merge")) {
                String str2 = filter.getMap().get("enter_from_merge");
                if (str2 == null) {
                    str2 = "";
                }
                map.put("enter_from_merge", str2);
            }
            C2359291HGy.LIZLLL().sendLog("livesdk_live_announce_card_show", map, new Object[0]);
        }
    }
}
