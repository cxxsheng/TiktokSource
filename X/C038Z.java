package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.038Z, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C038Z {
    public static final /* synthetic */ int LIZ = 0;

    public static Keva LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("keva_comment_theme_follow_optimize");
        sb.append(AccountProxyService.userService().getCurUserId());
        Keva repo = Keva.getRepo(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        return repo;
    }
}
