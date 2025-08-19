package X;

import android.text.format.DateUtils;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fWX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1134660fWX {
    public static boolean LIZ() {
        return !DateUtils.isToday(LIZJ().getLong("change_pandent_when_ad", 0L));
    }

    public static boolean LIZIZ() {
        return !DateUtils.isToday(LIZJ().getLong("change_pandent_when_iaa", 0L));
    }

    public static Keva LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playlet_incentive_range_");
        sb.append(AccountProxyService.userService().getCurUserId());
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(StringBuilderCache.release(sb), 1);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        return kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
    }
}
