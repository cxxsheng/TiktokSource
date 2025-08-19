package X;

import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B0b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C285300B0b {
    public final SharedPrefHelper LIZ;
    public final String LIZIZ;

    public C285300B0b() {
        String currentUserIdStr;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        SharedPrefHelper sharedPrefHelperLIZIZ = SharedPrefHelper.LIZIZ(C1621630sBy.LJI());
        Intrinsics.checkNotNullExpressionValue(sharedPrefHelperLIZIZ, "from(...)");
        this.LIZ = sharedPrefHelperLIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("opensearch:");
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
            currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr();
        } else {
            currentUserIdStr = null;
        }
        sb.append(currentUserIdStr);
        this.LIZIZ = StringBuilderCache.release(sb);
    }
}
