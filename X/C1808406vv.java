package X;

import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06vv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1808406vv {
    @JvmStatic
    public static final boolean LIZ() {
        String anchorId;
        IRoom value;
        IRoom value2;
        Integer value3 = C07HU.LIZIZ.getValue();
        String anchorAbValue = null;
        InterfaceC1162204Zt<IRoom> room = ((IRoomContextService) ServiceManager.LJIIJ(IRoomContextService.class)).getRoomDataContext(null, 0L).getRoom();
        if (room != null && (value2 = room.getValue()) != null) {
            anchorId = value2.getAnchorId();
        } else {
            anchorId = null;
        }
        if (Intrinsics.areEqual(anchorId, ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUser().getIdString())) {
            return true;
        }
        InterfaceC1162204Zt<IRoom> room2 = ((IRoomContextService) ServiceManager.LJIIJ(IRoomContextService.class)).getRoomDataContext(null, 0L).getRoom();
        if (room2 != null && (value = room2.getValue()) != null) {
            anchorAbValue = value.getAnchorAbValue("ecom_room_disable_gift");
        }
        if (!Intrinsics.areEqual(anchorAbValue, ProfileManager.VERSION) || (value3 != null && value3.intValue() == 0)) {
            return true;
        }
        return false;
    }
}
