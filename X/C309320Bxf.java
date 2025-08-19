package X;

import com.bytedance.android.live.api.IUserAttr;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.LiveRoomPermission;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0Bxf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C309320Bxf {
    @JvmStatic
    public static final boolean LIZ(boolean z) {
        IMiddlewareUserService iMiddlewareUserService;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        IUserAttr userUserAttr;
        if (z || ((iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)) != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null && (userUserAttr = iMiddlewareUserCenterUser.getUserUserAttr()) != null && userUserAttr.isAdmin())) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZIZ(boolean z) {
        IMiddlewareUserService iMiddlewareUserService;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        IUserAttr userUserAttr;
        if (z || ((iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)) != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null && (userUserAttr = iMiddlewareUserCenterUser.getUserUserAttr()) != null && userUserAttr.isAdmin() && userUserAttr.getAdminPrivileges().contains(Integer.valueOf(LiveRoomPermission.LJJ.LIZ)))) {
            return true;
        }
        return false;
    }
}
