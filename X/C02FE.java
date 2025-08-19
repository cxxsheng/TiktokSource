package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02FE, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02FE {
    public static final Keva LIZ;
    public static final Keva LIZIZ;

    static {
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("repo_long_video_eid_v3", 0);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync, "getRepoSync(...)");
        LIZ = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync;
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("repo_long_video_aid_v3", 0);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync2, "getRepoSync(...)");
        LIZIZ = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync2;
    }

    public static void LIZ(Keva keva) {
        int iCount = keva.count();
        if (iCount < 300) {
            return;
        }
        int i = iCount - 300;
        Map<String, ?> all = keva.getAll();
        Intrinsics.checkNotNull(all);
        int i2 = 0;
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            entry.getValue();
            keva.erase(key);
            i2++;
            if (i2 > i) {
                return;
            }
        }
    }
}
