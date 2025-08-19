package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12q9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19920612q9 {
    public static String LIZIZ = AccountProxyService.userService().getCurUserId();
    public static C19920612q9 LIZJ;
    public final Keva LIZ;

    public C19920612q9() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PartSeeShareDialogKeva");
        sb.append(LIZIZ);
        Keva repo = Keva.getRepo(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        this.LIZ = repo;
    }
}
