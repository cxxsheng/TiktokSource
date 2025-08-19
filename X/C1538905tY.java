package X;

import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.utils.LiveRoomEventParamUtils;
import kotlin.jvm.JvmStatic;

/* renamed from: X.05tY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1538905tY {
    @JvmStatic
    public static final void LIZ(C20675715oe c20675715oe) {
        String currentUserIdStr;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        c20675715oe.LJLL = LiveRoomEventParamUtils.getLiveRoomActionType();
        c20675715oe.LJLJLJ = LiveRoomEventParamUtils.getLiveRoomEnterFromMerge();
        c20675715oe.LJLJLLL = LiveRoomEventParamUtils.getLiveRoomEnterMethod();
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
            currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr();
        } else {
            currentUserIdStr = null;
        }
        c20675715oe.LJLLI = currentUserIdStr;
    }
}
