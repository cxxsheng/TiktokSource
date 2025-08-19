package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ceR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1024240ceR {
    public static Keva LIZ(String str, boolean z) {
        if (str == null) {
            C1675600tb1.LJIILJJIL(null, "FeedAlienCardControlViewModel init pageRepo but eventType is null", "homepage_hot");
        }
        String strRelease = "profiled_card";
        if (!Intrinsics.areEqual(str, "homepage_hot")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("profiled_card");
            sb.append('_');
            sb.append(str);
            strRelease = StringBuilderCache.release(sb);
        }
        if (z) {
            Set<String> set = C1675600tb1.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("FeedAlienCardControlViewModel init pageRepo: ");
            sb2.append(strRelease);
            C1675600tb1.LJIILJJIL(null, StringBuilderCache.release(sb2), "homepage_hot");
        }
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(strRelease, 0);
        Intrinsics.checkNotNull(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo);
        return kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
    }
}
