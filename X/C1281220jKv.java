package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import java.security.SecureRandom;

/* renamed from: X.0jKv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1281220jKv {
    public static final Keva LIZ;

    static {
        int i = 1;
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("dtrait_ab_sp", 1);
        LIZ = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
        if (kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getInt("dtrait_lite_enable", -1) == -1) {
            if (new SecureRandom().nextInt(1000) >= 1000 * 0.5f) {
                i = 0;
            }
            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeInt("dtrait_lite_enable", i);
        }
    }
}
