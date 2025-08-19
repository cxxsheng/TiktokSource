package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdkapi.arch.CommonRoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17x1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21237217x1 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Room room, C2479009gn c2479009gn, C2518909nE c2518909nE, String schema) {
        String idString;
        Long lValueOf;
        Integer numValueOf;
        Long lValueOf2;
        Integer numValueOf2;
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(schema, "schema");
        String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        User owner = room.getOwner();
        String str = "";
        if (owner == null || (idString = owner.getIdString()) == null) {
            idString = "";
        }
        linkedHashMap.put("anchor_id", idString);
        linkedHashMap.put("room_id", room.getIdStr());
        linkedHashMap.put("live_app_id", String.valueOf(((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).appId()));
        Long lValueOf3 = null;
        if (c2479009gn != null) {
            lValueOf = Long.valueOf(c2479009gn.LIZJ);
        } else {
            lValueOf = null;
        }
        linkedHashMap.put("game_id", String.valueOf(lValueOf));
        if (c2479009gn != null) {
            numValueOf = Integer.valueOf(c2479009gn.LIZLLL);
        } else {
            numValueOf = null;
        }
        linkedHashMap.put("play_kind", String.valueOf(numValueOf));
        if (c2479009gn != null) {
            lValueOf2 = Long.valueOf(c2479009gn.LIZ);
        } else {
            lValueOf2 = null;
        }
        linkedHashMap.put("switch_id", String.valueOf(lValueOf2));
        if (c2518909nE != null) {
            lValueOf3 = Long.valueOf(c2518909nE.LIZ);
        }
        linkedHashMap.put("invite_id", String.valueOf(lValueOf3));
        currentUserIdStr.toString();
        linkedHashMap.put("user_id", currentUserIdStr);
        linkedHashMap.put("schema", schema);
        if (c2518909nE != null && (numValueOf2 = Integer.valueOf(c2518909nE.LIZJ)) != null) {
            if (numValueOf2.intValue() == 1) {
                str = ProfileManager.VERSION;
            } else if (numValueOf2.intValue() == 3) {
                str = "2";
            } else if (numValueOf2.intValue() == 2) {
                str = "3";
            }
        }
        linkedHashMap.put("process_type", str);
        linkedHashMap.put("event_type", "g_app_game");
        iLiveLoggerLIZLLL.sendLog("livesdk_appgame_game_activation", linkedHashMap, new Object[0]);
    }

    public static void LIZIZ(int i, int i2, long j, long j2, long j3, boolean z) {
        Room value;
        Long lValueOf;
        String str;
        User owner;
        InterfaceC1162204Zt<Room> room;
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(RoomContext.class);
        String idString = null;
        if (!(c1627510sLSLJFF instanceof RoomContext)) {
            c1627510sLSLJFF = null;
        }
        CommonRoomContext commonRoomContext = (CommonRoomContext) c1627510sLSLJFF;
        if (commonRoomContext != null && (room = commonRoomContext.getRoom()) != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (value != null) {
            lValueOf = Long.valueOf(value.getId());
        } else {
            lValueOf = null;
        }
        linkedHashMap.put("room_id", String.valueOf(lValueOf));
        linkedHashMap.put("live_app_id", String.valueOf(((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).appId()));
        linkedHashMap.put("game_id", String.valueOf(j));
        linkedHashMap.put("play_kind", String.valueOf(i));
        if (value != null && (owner = value.getOwner()) != null) {
            idString = owner.getIdString();
        }
        linkedHashMap.put("anchor_id", String.valueOf(idString));
        linkedHashMap.put("switch_id", String.valueOf(j2));
        linkedHashMap.put("invite_id", String.valueOf(j3));
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "2";
        }
        linkedHashMap.put("action", str);
        linkedHashMap.put("event_type", "g_app_game");
        linkedHashMap.put("process_type", String.valueOf(i2));
        iLiveLoggerLIZLLL.sendLog("livesdk_appgame_invitation_start", linkedHashMap, new Object[0]);
    }
}
