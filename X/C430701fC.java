package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01fC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C430701fC {
    public static final C430701fC LIZ = new C430701fC();

    public static Keva LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("feed_guide_fill_profile_flow_");
        sb.append(AccountProxyService.userService().getCurUserId());
        Keva repo = Keva.getRepo(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        return repo;
    }
}
