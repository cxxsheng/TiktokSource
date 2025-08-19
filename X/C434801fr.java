package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.01fr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C434801fr {
    public static final /* synthetic */ int LIZ = 0;

    public static Keva LIZ(String repoName, boolean z) {
        Intrinsics.checkNotNullParameter(repoName, "repoName");
        if (StringsKt__StringsKt.isBlank(repoName)) {
            repoName = "notice_keva";
        }
        if (z && StringUtilsKt.isNonNullOrEmpty(AccountProxyService.userService().getCurUserId())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(repoName);
            sb.append('_');
            sb.append(AccountProxyService.userService().getCurUserId());
            repoName = StringBuilderCache.release(sb);
        }
        Keva repo = Keva.getRepo(repoName);
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        return repo;
    }
}
