package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dcY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1061510dcY {
    public static final C1061520dcZ LIZIZ = new C1061520dcZ();
    public static String LIZJ = AccountProxyService.userService().getCurUserId();
    public static C1061510dcY LIZLLL;
    public final Keva LIZ;

    public C1061510dcY() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("comment_");
        sb.append(LIZJ);
        Keva repo = Keva.getRepo(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        this.LIZ = repo;
    }
}
