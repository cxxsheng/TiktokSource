package X;

import com.bytedance.android.live.api.IUserAttr;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.LiveRoomPermission;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BtO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C306670BtO {
    public static final boolean LIZ = !C0BST.LIZ;

    public static boolean LIZ() {
        String anchorAbValue;
        IRoom value;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            anchorAbValue = value.getAnchorAbValue("live_linkmic_battle_optimize");
        } else {
            anchorAbValue = null;
        }
        return Intrinsics.areEqual(anchorAbValue, ProfileManager.VERSION);
    }

    public static boolean LIZIZ() {
        IMiddlewareUserService iMiddlewareUserService;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        IUserAttr userUserAttr;
        List<Integer> adminPrivileges;
        IMiddlewareUserCenter iMiddlewareUserCenterUser2;
        IUserAttr userUserAttr2;
        List<Integer> adminPrivileges2;
        boolean zIsAdmin = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isAdmin();
        IMiddlewareUserService iMiddlewareUserService2 = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (((iMiddlewareUserService2 != null && (iMiddlewareUserCenterUser2 = iMiddlewareUserService2.user()) != null && (userUserAttr2 = iMiddlewareUserCenterUser2.getUserUserAttr()) != null && (adminPrivileges2 = userUserAttr2.getAdminPrivileges()) != null && adminPrivileges2.contains(Integer.valueOf(LiveRoomPermission.LJIJJ.LIZ))) || ((iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)) != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null && (userUserAttr = iMiddlewareUserCenterUser.getUserUserAttr()) != null && (adminPrivileges = userUserAttr.getAdminPrivileges()) != null && adminPrivileges.contains(Integer.valueOf(LiveRoomPermission.LJIIZILJ.LIZ)))) && zIsAdmin) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ(List list) {
        boolean zBooleanValue;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        IUserAttr userUserAttr;
        boolean zIsAdmin = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isAdmin();
        Boolean boolIsAnchor = C309360Bxj.LJIIJ().isAnchor();
        if (boolIsAnchor != null) {
            zBooleanValue = boolIsAnchor.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (list == null) {
            IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
            if (iMiddlewareUserService == null || (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) == null || (userUserAttr = iMiddlewareUserCenterUser.getUserUserAttr()) == null) {
                return false;
            }
            list = userUserAttr.getAdminPrivileges();
        }
        if (list == null) {
            return false;
        }
        if (!list.contains(Integer.valueOf(LiveRoomPermission.LJIJJ.LIZ)) && !list.contains(Integer.valueOf(LiveRoomPermission.LJIIZILJ.LIZ))) {
            return false;
        }
        if (!zIsAdmin && !zBooleanValue) {
            return false;
        }
        return true;
    }
}
