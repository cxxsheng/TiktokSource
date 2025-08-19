package X;

import com.bytedance.android.live.api.IUserAttr;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rJR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1587820rJR {
    public static final boolean LIZ = C1587860rJV.LIZ.getValue().LIZ();

    @JvmStatic
    public static final boolean LIZJ() {
        InterfaceC1591810rPs roomDataContext;
        boolean z;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        IUserAttr userUserAttr;
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) != null) {
            boolean zAreEqual = Intrinsics.areEqual(roomDataContext.isAnchor(), Boolean.TRUE);
            IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
            if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null && (userUserAttr = iMiddlewareUserCenterUser.getUserUserAttr()) != null && userUserAttr.isAdmin()) {
                z = true;
            } else {
                z = false;
            }
            if (zAreEqual || z) {
                return false;
            }
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZ(InterfaceC1591810rPs interfaceC1591810rPs) {
        boolean z;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        IRoomAuthStatus roomAuthStatus;
        if (interfaceC1591810rPs != null && (room = interfaceC1591810rPs.getRoom()) != null && (value = room.getValue()) != null && (roomAuthStatus = value.getRoomAuthStatus()) != null && roomAuthStatus.isEnableShowLikeCount()) {
            z = true;
        } else {
            z = false;
        }
        if (LIZ && z) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZIZ(IBaseLiveMessage iBaseLiveMessage) {
        InterfaceC1591810rPs roomDataContext;
        boolean z;
        InterfaceC1588040rJn interfaceC1588040rJn;
        IRoom value;
        IRoomAuthStatus roomAuthStatus;
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService == null || (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) == null) {
            return false;
        }
        InterfaceC1162204Zt<IRoom> room = roomDataContext.getRoom();
        if (room != null && (value = room.getValue()) != null && (roomAuthStatus = value.getRoomAuthStatus()) != null && roomAuthStatus.isEnableAudienceOpPanel()) {
            z = true;
        } else {
            z = false;
        }
        boolean zAreEqual = Intrinsics.areEqual(roomDataContext.LJJJJZI(), Boolean.TRUE);
        if (!LIZ || !LIZJ() || !z || !zAreEqual || !(iBaseLiveMessage instanceof InterfaceC1588040rJn) || (interfaceC1588040rJn = (InterfaceC1588040rJn) iBaseLiveMessage) == null || !interfaceC1588040rJn.enablePanel()) {
            return false;
        }
        return true;
    }
}
