package X;

import com.bytedance.android.livesdk.config.LIVE_ENABLE_SERVER_CONTROL_MESSAGE;
import com.bytedance.android.livesdk.config.LIVE_ENABLE_SERVER_CONTROL_MSEQ_USERS;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;

/* renamed from: X.0ada, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C946830ada {
    public static boolean LIZJ() {
        return LIVE_ENABLE_SERVER_CONTROL_MSEQ_USERS.INSTANCE.getValue().booleanValue();
    }

    public static boolean LIZIZ() {
        if (LIZJ() && LIVE_ENABLE_SERVER_CONTROL_MESSAGE.INSTANCE.getValue().booleanValue()) {
            return true;
        }
        return false;
    }

    public static String LIZ(IRoom iRoom) {
        Room room = (Room) iRoom;
        if (room != null && room.getViewStats() != null) {
            return room.getViewStats().getDisplayShort();
        }
        return null;
    }

    public static String LIZLLL(IRoom iRoom) {
        Room room = (Room) iRoom;
        if (room != null && room.getStats() != null) {
            return room.getStats().getTopRightStr();
        }
        return "0";
    }

    public static boolean LJ(IRoom iRoom) {
        Room room = (Room) iRoom;
        if (room == null) {
            return false;
        }
        if (room.getViewStats() == null) {
            return true;
        }
        return room.getViewStats().isHidden();
    }
}
