package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.01fu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C435101fu {
    public static final /* synthetic */ int LIZ = 0;

    public static Keva LIZ(String repoName, boolean z) {
        Intrinsics.checkNotNullParameter(repoName, "repoName");
        if (StringsKt__StringsKt.isBlank(repoName)) {
            repoName = "familiar_keva_v1";
        }
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (curUserId == null) {
            curUserId = "";
        }
        if (z && (!StringsKt__StringsKt.isBlank(curUserId))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(repoName);
            sb.append('_');
            sb.append(curUserId);
            repoName = StringBuilderCache.release(sb);
        }
        Keva repo = Keva.getRepo(repoName);
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        return repo;
    }
}
