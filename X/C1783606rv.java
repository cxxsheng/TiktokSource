package X;

import com.bytedance.android.live.api.IUserAttr;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.LiveRoomPermission;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06rv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1783606rv {
    public static C1783506ru LIZJ() {
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162704Zy<C1783506ru> interfaceC1162704ZyXb;
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService == null || (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) == null || (interfaceC1162704ZyXb = roomDataContext.xb()) == null) {
            return null;
        }
        return interfaceC1162704ZyXb.getValue();
    }

    public static boolean LIZ() {
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162704Zy<C1783506ru> interfaceC1162704ZyXb;
        C1783506ru value;
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) != null && (interfaceC1162704ZyXb = roomDataContext.xb()) != null && (value = interfaceC1162704ZyXb.getValue()) != null) {
            return value.al1().getValue().booleanValue();
        }
        return false;
    }

    public static boolean LIZIZ(LiveRoomPermission permission) {
        IRoomContextService iRoomContextService;
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162704Zy<C1783506ru> interfaceC1162704ZyXb;
        C1783506ru value;
        User user;
        IUserAttr userAttr;
        Intrinsics.checkNotNullParameter(permission, "permission");
        if (!LIZ() || (iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class)) == null || (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) == null || (interfaceC1162704ZyXb = roomDataContext.xb()) == null || (value = interfaceC1162704ZyXb.getValue()) == null || (user = roomDataContext.getUser()) == null || (userAttr = user.getUserAttr()) == null || !userAttr.isAdmin() || !value.Zk1().getValue().contains(permission)) {
            return false;
        }
        return true;
    }

    public static void LIZLLL(C1783506ru context, Map map) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (map == null) {
            ALogger.w("RoomPermissionContext", "set refine state, map is null");
        } else {
            context.al1().LIZLLL(Boolean.valueOf(Intrinsics.areEqual(map.get("admin_privilege_refine"), "2")));
        }
    }
}
