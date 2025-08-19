package X;

import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import kotlin.jvm.JvmStatic;

/* renamed from: X.04Or, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1133404Or {
    @JvmStatic
    public static boolean LIZ(Room room) {
        RoomContext roomContextLIZLLL;
        InterfaceC1162204Zt<Room> room2;
        Room value;
        if (room == null || ((roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3)) != null && (room2 = roomContextLIZLLL.getRoom()) != null && (value = room2.getValue()) != null && room.getId() == value.getRoomId())) {
            return false;
        }
        return true;
    }
}
