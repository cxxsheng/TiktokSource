package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserAttr;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.066Z, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C066Z {
    /* JADX WARN: Multi-variable type inference failed */
    public static String LIZJ() {
        int iBooleanValue;
        Object secUid;
        String str;
        InterfaceC1162204Zt<Room> room;
        Room value;
        User owner;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1702306eoIsAnchor = roomContextLIZLLL.isAnchor()) != null) {
            iBooleanValue = interfaceC1702306eoIsAnchor.getValue().booleanValue();
        } else {
            iBooleanValue = 0;
        }
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL2 == null || (room = roomContextLIZLLL2.getRoom()) == null || (value = room.getValue()) == null || (owner = value.getOwner()) == null || (secUid = owner.getSecUid()) == null) {
            secUid = 0;
        }
        if (LiveFlavorUtils.isDouyin) {
            str = "https://webcast.amemv.com/falcon/webcast_douyin/page/anchor_center_pages/teleprompter_info/index.html?hide_nav_bar=1&hide_status_bar=0&status_bar_color=white&enter_from=room";
        } else {
            str = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("&is_anchor=");
        sb.append(iBooleanValue);
        sb.append("&sec_anchor_id=");
        sb.append(secUid);
        return StringBuilderCache.release(sb);
    }

    public static void LIZ(User user) {
        boolean z;
        boolean z2;
        List<Integer> list;
        Intrinsics.checkNotNullParameter(user, "user");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        Map<String, String> mapLIZIZ = LIZIZ(user);
        UserAttr userAttr = user.getUserAttr();
        if (userAttr != null && (list = userAttr.adminPrivileges) != null && (list.contains(3) || list.contains(2))) {
            z = true;
        } else {
            z = false;
        }
        mapLIZIZ.put("is_prompter", C279740Ar3.LIZIZ(z));
        UserAttr userAttr2 = user.getUserAttr();
        if (userAttr2 != null && userAttr2.isAdmin()) {
            z2 = true;
        } else {
            z2 = false;
        }
        mapLIZIZ.put("is_admin", C279740Ar3.LIZIZ(z2));
        iLiveLoggerLIZLLL.sendLogAsync("livesdk_is_prompter_enter_room", mapLIZIZ, Room.class, C274780Aj3.class);
    }

    public static Map LIZIZ(User user) {
        String idString;
        String str;
        List<Integer> list;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL == null) {
            return new LinkedHashMap();
        }
        String ownerUserIdString = roomContextLIZLLL.getRoom().getValue().getOwnerUserIdString();
        Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("anchor_id", ownerUserIdString);
        String idStr = roomContextLIZLLL.getRoom().getValue().getIdStr();
        if (idStr == null) {
            idStr = "";
        }
        pairArr[1] = TuplesKt.to("room_id", idStr);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (user != null && (idString = user.getIdString()) != null && !Intrinsics.areEqual(ownerUserIdString, idString)) {
            UserAttr userAttr = user.getUserAttr();
            if (userAttr != null && (list = userAttr.adminPrivileges) != null && list.contains(3)) {
                str = "manager";
            } else {
                str = "audience";
            }
            mapMutableMapOf.put("prompter_type", str);
            mapMutableMapOf.put("user_id", idString);
            mapMutableMapOf.put("to_user_id", idString);
        }
        return mapMutableMapOf;
    }
}
