package X;

import com.bytedance.apm.logging.Logger;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12qB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19920812qB {
    public static String LIZIZ = AccountProxyService.userService().getCurUserId();
    public static C19920812qB LIZJ;
    public final Keva LIZ;

    public final boolean LIZ() {
        if (this.LIZ.getInt("HINT_SHOW_TIMES", 0) >= 1) {
            return false;
        }
        return true;
    }

    public final void LIZIZ() {
        Keva keva = this.LIZ;
        keva.storeInt("HINT_SHOW_TIMES", keva.getInt("HINT_SHOW_TIMES", 0) + 1);
    }

    public C19920812qB() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CloseFriendsGuideKeva");
        sb.append(LIZIZ);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("VersionCode = ");
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        sb2.append(appContextManager.getVersionCode());
        Logger.d(StringBuilderCache.release(sb2), new String[0]);
        sb.append(appContextManager.getVersionName());
        Keva repo = Keva.getRepo(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        this.LIZ = repo;
    }
}
