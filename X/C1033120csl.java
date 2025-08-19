package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.account.AccountProxyService;

/* renamed from: X.0csl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1033120csl {
    public static final Keva LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("m_n_keva", 1);

    public static long LIZIZ() {
        if (ABManager.getInstance().getIntValue(true, "m_n_keva_time_type", 31744, 1) == 1) {
            return System.currentTimeMillis();
        }
        return NetworkUtils.getServerTimeMs();
    }

    public static String LIZ(String str) {
        String secUid = AccountProxyService.userService().getCurUser().getSecUid();
        if (secUid == null) {
            secUid = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(secUid);
        sb.append('_');
        sb.append(str);
        return StringBuilderCache.release(sb);
    }
}
