package X;

import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VgG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C808130VgG {
    public static final /* synthetic */ int LIZ = 0;

    public static IAccountUserService LIZ() {
        IAccountService iAccountServiceLIZLLL = AccountService.LIZLLL();
        Intrinsics.checkNotNullExpressionValue(iAccountServiceLIZLLL, "getService(...)");
        IAccountUserService iAccountUserServiceUserService = iAccountServiceLIZLLL.userService();
        Intrinsics.checkNotNullExpressionValue(iAccountUserServiceUserService, "userService(...)");
        return iAccountUserServiceUserService;
    }
}
