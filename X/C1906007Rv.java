package X;

import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Rv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1906007Rv {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZJ(boolean z) {
        return z ? "on" : "off";
    }

    public static String LIZ() {
        InterfaceC1162204Zt<Room> room;
        Room value;
        String idStr;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL == null || (room = roomContextLIZLLL.getRoom()) == null || (value = room.getValue()) == null || (idStr = value.getIdStr()) == null) {
            return "0";
        }
        return idStr;
    }

    public static void LIZIZ(String triggerType) {
        Intrinsics.checkNotNullParameter(triggerType, "triggerType");
        HashMap map = new HashMap();
        map.put("room_id", LIZ());
        map.put("trigger_type", triggerType);
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_voice_recognition_fail", map, new Object[0]);
    }
}
