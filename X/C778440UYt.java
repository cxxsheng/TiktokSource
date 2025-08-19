package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UYt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C778440UYt {
    public static final String LIZ = AccountProxyService.get().userService().getCurUserId();
    public static Keva LIZIZ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("light_interactive_repo_name");
        sb.append(AccountProxyService.get().userService().getCurUserId());
        LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(StringBuilderCache.release(sb), 1);
    }

    public static void LIZ() {
        if (!Intrinsics.areEqual(LIZ, AccountProxyService.get().userService().getCurUserId())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("light_interactive_repo_name");
            sb.append(AccountProxyService.get().userService().getCurUserId());
            LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(StringBuilderCache.release(sb), 1);
        }
    }

    public static boolean LIZIZ(String str) {
        if (str == null) {
            return false;
        }
        LIZ();
        if (LIZIZ.getInt(str, 0) != 1) {
            return false;
        }
        return true;
    }
}
