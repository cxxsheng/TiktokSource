package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenABHelper;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import kotlin.Lazy;

/* renamed from: X.0r0k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1576230r0k {
    public static int LIZ() {
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162204Zt<IRoom> room;
        Lazy lazy = PublicScreenABHelper.LIZ;
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        IRoom value = null;
        if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) != null && (room = roomDataContext.getRoom()) != null) {
            value = room.getValue();
        }
        if (PublicScreenABHelper.LIZIZ(value)) {
            return C1621630sBy.LIZJ(18.0f);
        }
        return C1621630sBy.LIZJ(15.0f);
    }
}
