package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("cold_boot_opt_yxp_v1")
/* renamed from: X.0VMc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C800630VMc {
    public static final C800630VMc LIZ = new C800630VMc();
    public static final int LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("cold_boot_opt_repo", 1).getInt("opt_value_key", 0);

    public static void LIZ() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("cold_boot_opt_repo", 1).storeInt("opt_value_key", ABManager.getInstance().getIntValue(true, "cold_boot_opt_yxp_v1", 31744, 0));
    }
}
