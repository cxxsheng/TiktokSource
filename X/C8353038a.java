package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.038a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8353038a {
    public static String LIZ = AccountProxyService.userService().getCurUserId();
    public static Keva LIZIZ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unfollowed_familiar_follow_guide_");
        sb.append(LIZ);
        Keva repo = Keva.getRepo(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        LIZIZ = repo;
    }
}
