package X;

import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;

/* renamed from: X.10Lg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19272510Lg {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ() {
        IAccountService iAccountServiceLIZLLL = AccountService.LIZLLL();
        if (iAccountServiceLIZLLL != null) {
            return iAccountServiceLIZLLL.userService().getCurUserId();
        }
        return null;
    }
}
