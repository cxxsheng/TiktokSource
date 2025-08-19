package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uk0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C784970Uk0 {
    public static final Keva LIZ;

    static {
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("color_ring_localize", 1);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        LIZ = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
    }

    public static long LIZ() {
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recent_read_");
        sb.append(AccountProxyService.userService().getCurUserId());
        return keva.getLong(StringBuilderCache.release(sb), 0L);
    }

    public static void LIZIZ(long j) {
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recent_read_");
        sb.append(AccountProxyService.userService().getCurUserId());
        keva.storeLong(StringBuilderCache.release(sb), j);
    }
}
