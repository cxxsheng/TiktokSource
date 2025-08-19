package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01ft, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C435001ft {
    public static Keva LIZ(String repoName) {
        Intrinsics.checkNotNullParameter(repoName, "repoName");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(repoName);
        sb.append('_');
        sb.append(AccountProxyService.userService().getCurUserId());
        Keva repo = Keva.getRepo(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        return repo;
    }
}
