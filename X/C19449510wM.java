package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10wM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19449510wM {
    public static String LIZIZ = AccountProxyService.userService().getCurUserId();
    public static C19449510wM LIZJ;
    public final Keva LIZ;

    public C19449510wM() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("follow_postscript");
        sb.append(LIZIZ);
        Keva repo = Keva.getRepo(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        this.LIZ = repo;
    }
}
