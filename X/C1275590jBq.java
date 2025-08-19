package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;

@ABKey("resource_monitor_experiment")
/* renamed from: X.0jBq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1275590jBq {
    public static final int LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_cold_boot", 1).getInt("key_resource_monitor_enable_flag", 0);
    public static int LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_cold_boot", 1).getInt("key_resource_monitor_is_sampling", -1);

    public static boolean LIZIZ() {
        if ((LIZ & 1) != 0 && LIZ()) {
            return true;
        }
        return false;
    }

    public static boolean LIZ() {
        if (LIZIZ == -1) {
            Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_cold_boot", 1);
            if (RangesKt___RangesKt.random(new IntRange(0, 999), Random.Default) < RangesKt___RangesKt.coerceAtLeast((LIZ & 261888) >>> 8, 0)) {
                LIZIZ = 1;
                kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeInt("key_resource_monitor_is_sampling", 1);
            } else {
                LIZIZ = 0;
                kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeInt("key_resource_monitor_is_sampling", 0);
            }
        }
        if (LIZIZ != 1) {
            return false;
        }
        return true;
    }
}
