package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("opt_external_service_ab")
/* renamed from: X.0W6s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C822110W6s {
    public static boolean LIZ;

    public static void LIZ() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("opt_external_service_repo", 1).storeBoolean("opt_key", ABManager.getInstance().getBooleanValue(true, "opt_external_service_ab", 31744, false));
    }
}
