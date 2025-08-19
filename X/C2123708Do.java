package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Do, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2123708Do {
    public static Keva LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(AccountProxyService.userService().getCurUser().getUid());
        sb.append('_');
        sb.append("UGBizTaskManagerHandler");
        Keva repo = Keva.getRepo(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        return repo;
    }
}
