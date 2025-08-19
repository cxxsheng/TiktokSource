package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("reparo_use_host_abi_helper")
/* renamed from: X.0Htl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C459780Htl {
    public static volatile boolean LIZ;

    public static int LIZ(int i) {
        if (i == -1) {
            return -1;
        }
        if (i != 32) {
            return i != 64 ? 0 : 2;
        }
        return 1;
    }

    public static void LIZIZ() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("reparo_use_host_abi_helper", 1).storeBoolean("use_host_abi", ABManager.getInstance().getBooleanValue(true, "reparo_use_host_abi_helper", 31744, false));
    }
}
