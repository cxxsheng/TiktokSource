package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kr6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1339610kr6 {
    public static String LIZIZ = AccountProxyService.userService().getCurUserId();
    public static C1339610kr6 LIZJ;
    public final Keva LIZ;

    public C1339610kr6() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("quick_shoot_guide_");
        sb.append(LIZIZ);
        Keva repo = Keva.getRepo(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        this.LIZ = repo;
    }
}
