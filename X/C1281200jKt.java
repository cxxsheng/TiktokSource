package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import java.security.SecureRandom;

/* renamed from: X.0jKt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1281200jKt {
    public static final Keva LIZ;
    public static int LIZIZ;
    public static final int LIZJ;

    static {
        int i = 1;
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("applog_try_wait_did_ab_sp", 1);
        LIZ = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
        LIZIZ = -1;
        int i2 = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getInt("applog_try_wait_did_enable_opt", -1);
        LIZIZ = i2;
        if (i2 == -1) {
            if (new SecureRandom().nextInt(1000) >= 1000 * 0.5f) {
                i = 0;
            }
            LIZIZ = i;
            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeInt("applog_try_wait_did_enable_opt", i);
        }
        LIZJ = LIZIZ;
    }
}
