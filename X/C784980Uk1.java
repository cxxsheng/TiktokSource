package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uk1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C784980Uk1 {
    public final String LIZ;

    public final Keva LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("feed_swipe_guide_keva_");
        sb.append(this.LIZ);
        sb.append('_');
        sb.append(AccountProxyService.userService().getCurUserId());
        Keva repo = Keva.getRepo(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        return repo;
    }

    public C784980Uk1(String mTag) {
        Intrinsics.checkNotNullParameter(mTag, "mTag");
        this.LIZ = mTag;
    }
}
