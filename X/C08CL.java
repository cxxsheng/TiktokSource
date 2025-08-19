package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08CL, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08CL {
    public static String LIZIZ = AccountProxyService.userService().getCurUserId();
    public static C08CL LIZJ;
    public final Keva LIZ;

    public C08CL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PartlySeeKeva");
        sb.append(LIZIZ);
        Keva repo = Keva.getRepo(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        this.LIZ = repo;
    }

    public static final C08CL LIZ() {
        if (LIZJ == null || !Intrinsics.areEqual(LIZIZ, AccountProxyService.userService().getCurUserId())) {
            synchronized (C08CL.class) {
                LIZIZ = AccountProxyService.userService().getCurUserId();
                LIZJ = new C08CL();
            }
        }
        C08CL c08cl = LIZJ;
        Intrinsics.checkNotNull(c08cl);
        return c08cl;
    }
}
