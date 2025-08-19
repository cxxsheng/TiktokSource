package X;

import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05As, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1351905As {
    public static final SharedPrefHelper LIZ;

    static {
        SharedPrefHelper sharedPrefHelperLIZIZ = SharedPrefHelper.LIZIZ(C1621630sBy.LJI());
        Intrinsics.checkNotNullExpressionValue(sharedPrefHelperLIZIZ, "from(...)");
        LIZ = sharedPrefHelperLIZIZ;
    }

    public static String LIZ() {
        Object currentUserIdStr;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KtvRoom");
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService == null || (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) == null || (currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr()) == null) {
            currentUserIdStr = 0L;
        }
        sb.append(currentUserIdStr);
        return StringBuilderCache.release(sb);
    }
}
