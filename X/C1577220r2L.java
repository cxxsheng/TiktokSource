package X;

import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r2L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1577220r2L extends C1577000r1z {
    public static final C1577220r2L LIZ = new C1577220r2L();

    public static String LIZJ(String str) {
        String currentUserIdStr;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null) {
            currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr();
        } else {
            currentUserIdStr = null;
        }
        if (Intrinsics.areEqual(currentUserIdStr, str)) {
            return "oneself";
        }
        return "others";
    }
}
