package X;

import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;

/* renamed from: X.0xBY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1813570xBY {
    public static final Long LIZ(ServerRoom serverRoom) {
        if (serverRoom == null) {
            return null;
        }
        return serverRoom.getOtherImUid(XrUserManager.LIZJ());
    }

    public static final String LIZIZ(ServerRoom serverRoom) {
        if (serverRoom == null) {
            return null;
        }
        return serverRoom.getOtherSecImUid(XrUserManager.LIZJ());
    }

    public static final boolean LIZJ(ServerRoom serverRoom) {
        if (serverRoom != null) {
            Long fromImUid = serverRoom.getFromImUid();
            long jLIZJ = XrUserManager.LIZJ();
            if (fromImUid != null && fromImUid.longValue() == jLIZJ) {
                return true;
            }
            return false;
        }
        return false;
    }
}
