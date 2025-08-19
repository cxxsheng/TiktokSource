package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02ZP, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02ZP {
    public static final C02ZP LIZ = new C02ZP();

    public final synchronized Keva LIZ() {
        Keva repo;
        String strRelease = "com.ss.android.ugc.aweme.closefriends.widget.default";
        if (AccountProxyService.get().userService().isLogin()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("com.ss.android.ugc.aweme.closefriends.widget.");
            sb.append(AccountProxyService.get().userService().getCurUserId());
            strRelease = StringBuilderCache.release(sb);
        }
        repo = Keva.getRepo(strRelease);
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        return repo;
    }
}
