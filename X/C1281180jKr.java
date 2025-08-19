package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import java.security.SecureRandom;

/* renamed from: X.0jKr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1281180jKr {
    public static final Keva LIZ;
    public static int LIZIZ;
    public static final int LIZJ;

    static {
        int i = 1;
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("applog_device_register_ab_sp", 1);
        LIZ = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync;
        LIZIZ = -1;
        int i2 = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync.getInt("applog_device_register_enable_lite_opt", -1);
        LIZIZ = i2;
        if (i2 == -1) {
            if (new SecureRandom().nextInt(1000) >= 1000 * 0.5f) {
                i = 0;
            }
            LIZIZ = i;
            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync.storeInt("applog_device_register_enable_lite_opt", i);
        }
        LIZJ = LIZIZ;
    }
}
