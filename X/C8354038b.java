package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.038b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8354038b {
    public static final Keva LIZ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("productComment");
        sb.append(AccountProxyService.userService().getCurUserId());
        Keva repo = Keva.getRepo(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        LIZ = repo;
    }
}
