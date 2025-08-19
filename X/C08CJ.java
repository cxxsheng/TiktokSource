package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;

/* renamed from: X.08CJ, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08CJ {
    public static final Keva LIZ = Keva.getRepo("other_homepage_pv_repo");

    public static int LIZ(String str) {
        String curUserId;
        if (str == null) {
            return 1;
        }
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        if (iAccountUserServiceUserService == null || (curUserId = iAccountUserServiceUserService.getCurUserId()) == null) {
            curUserId = "";
        }
        sb.append(curUserId);
        sb.append(str);
        return keva.getInt(StringBuilderCache.release(sb), 1);
    }
}
