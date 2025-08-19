package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;

/* renamed from: X.0jBr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1275600jBr {
    public static Boolean LIZ;
    public static int LIZIZ;
    public static Keva LIZJ;

    public static Keva LIZ() {
        if (LIZJ == null) {
            LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("net_protector_config_keva_file", 1);
        }
        return LIZJ;
    }

    public static void LIZIZ(int i, boolean z) {
        if (LIZ() != null) {
            LIZ().storeBoolean("net_protector_enabled", z);
            LIZ().storeInt("sample_rate", i);
        }
    }
}
