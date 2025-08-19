package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01fB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C430601fB {
    public static final C430601fB LIZ = new C430601fB();

    public static Keva LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mix_fans_notice_add_friends_");
        sb.append(AccountProxyService.userService().getCurUserId());
        Keva repo = Keva.getRepo(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        return repo;
    }
}
