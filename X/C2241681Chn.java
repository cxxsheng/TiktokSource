package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Chn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2241681Chn {
    public static final Keva LIZ;

    static {
        Keva repo = Keva.getRepo("interactive_data");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        LIZ = repo;
    }

    public static String LIZ() {
        String strLIZLLL;
        String curUserId = AccountProxyService.userService().getCurUserId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mute_notify_floater");
        sb.append(curUserId);
        C2241701Chp.LIZ.getClass();
        C2241691Cho c2241691Cho = C2241701Chp.LIZIZ;
        if (c2241691Cho == null || (strLIZLLL = c2241691Cho.LIZLLL()) == null) {
            strLIZLLL = "";
        }
        sb.append(strLIZLLL);
        return StringBuilderCache.release(sb);
    }
}
