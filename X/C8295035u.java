package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.035u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8295035u {
    public static final Keva LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("keva_ecom_search_skin_cache_key", 1);

    public static String LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        String curUserId = AccountProxyService.userService().getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
        sb.append(curUserId);
        sb.append('_');
        sb.append(str);
        return StringBuilderCache.release(sb);
    }
}
