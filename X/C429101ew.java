package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: X.01ew, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C429101ew {
    public static final Set<String> LIZ = new LinkedHashSet();

    public static String LIZ(String str) {
        String curUserId;
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        if (iAccountUserServiceUserService == null || (curUserId = iAccountUserServiceUserService.getCurUserId()) == null) {
            curUserId = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(curUserId);
        sb.append('-');
        sb.append(str);
        return StringBuilderCache.release(sb);
    }
}
