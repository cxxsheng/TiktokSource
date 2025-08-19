package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03AK, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03AK {
    public static final C03AK LIZ = new C03AK();

    public final synchronized Keva LIZ() {
        Keva repo;
        String strRelease = "com.ss.android.ugc.aweme.closefriends.moment.default";
        if (AccountProxyService.get().userService().isLogin()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("com.ss.android.ugc.aweme.closefriends.moment.");
            sb.append(AccountProxyService.get().userService().getCurUserId());
            strRelease = StringBuilderCache.release(sb);
        }
        repo = Keva.getRepo(strRelease);
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        return repo;
    }
}
