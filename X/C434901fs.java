package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01fs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C434901fs {
    public static final /* synthetic */ int LIZ = 0;

    public static Keva LIZ(String repoName) {
        Intrinsics.checkNotNullParameter(repoName, "repoName");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(repoName);
        sb.append('_');
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (curUserId == null) {
            curUserId = "";
        }
        sb.append(curUserId);
        Keva repo = Keva.getRepo(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        return repo;
    }
}
