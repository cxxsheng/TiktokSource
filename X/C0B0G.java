package X;

import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0B0G, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B0G {
    public static final LiveTracingMonitor.EventModule LIZ = LiveTracingMonitor.EventModule.GAME_PROMOTE;

    public static void LIZ(int i, JSONObject jSONObject) {
        LIZIZ(i, null, jSONObject, LiveTracingMonitor.EventType.BUSSINESS_API_CALL);
    }

    public static void LIZIZ(int i, JSONObject jSONObject, JSONObject jSONObject2, LiveTracingMonitor.EventType eventType) throws JSONException {
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        String currentUserIdStr;
        InterfaceC1162204Zt<Room> room;
        Room value;
        String ownerUserIdString;
        InterfaceC1162204Zt<Room> room2;
        Room value2;
        String string;
        JSONObject jSONObject3 = jSONObject2;
        JSONObject jSONObject4 = jSONObject;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (jSONObject4 == null) {
            jSONObject4 = new JSONObject();
        }
        JSONObject jSONObject5 = new JSONObject();
        if (jSONObject3 == null) {
            jSONObject3 = new JSONObject();
        }
        BaseMonitor.LJIIL(jSONObject4, "status", i);
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL != null && (room2 = roomContextLIZLLL.getRoom()) != null && (value2 = room2.getValue()) != null && (string = Long.valueOf(value2.getRoomId()).toString()) != null && (!StringsKt__StringsKt.isBlank(string))) {
            BaseMonitor.LJIILJJIL(jSONObject3, "room_id", string);
        }
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL2 != null && (room = roomContextLIZLLL2.getRoom()) != null && (value = room.getValue()) != null && (ownerUserIdString = value.getOwnerUserIdString()) != null && (!StringsKt__StringsKt.isBlank(ownerUserIdString))) {
            BaseMonitor.LJIILJJIL(jSONObject3, "anchor_id", ownerUserIdString);
        }
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null && (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) != null && (!StringsKt__StringsKt.isBlank(currentUserIdStr))) {
            BaseMonitor.LJIILJJIL(jSONObject3, "user_id", currentUserIdStr);
        }
        LiveTracingMonitor.LIZLLL("ttlive_cooperation_partner_track", LIZ, eventType, jSONObject4, jSONObject5, jSONObject3);
    }
}
