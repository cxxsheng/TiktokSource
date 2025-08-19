package X;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0ArE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C279850ArE {
    public static final Boolean LIZ = new SettingKey<Boolean>() { // from class: X.082P
        {
            Boolean bool = Boolean.FALSE;
        }
    }.getValue();
    public static final Boolean LIZIZ = new SettingKey<Boolean>() { // from class: X.0829
        {
            Boolean bool = Boolean.TRUE;
        }
    }.getValue();

    @JvmStatic
    public static final boolean LIZ() {
        InterfaceC1162204Zt<Room> room;
        Room value;
        RoomAuthStatus roomAuthStatus;
        MiddlewareRoomContext.y8.getClass();
        MiddlewareRoomContext middlewareRoomContextLIZ = C04YF.LIZ(0L, null);
        if (middlewareRoomContextLIZ != null && (room = middlewareRoomContextLIZ.getRoom()) != null && (value = room.getValue()) != null && (roomAuthStatus = value.getRoomAuthStatus()) != null && roomAuthStatus.isEnablePinHighlight() && LIZ.booleanValue()) {
            return true;
        }
        return false;
    }
}
