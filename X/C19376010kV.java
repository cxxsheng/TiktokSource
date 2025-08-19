package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10kV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19376010kV {
    public static String LIZIZ = AccountProxyService.userService().getCurUserId();
    public static C19376010kV LIZJ;
    public final Keva LIZ;

    public C19376010kV() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareBackFlowHintKeva");
        sb.append(LIZIZ);
        Keva repo = Keva.getRepo(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        this.LIZ = repo;
    }
}
