package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0idM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1254210idM implements InterfaceC1253430ic6 {
    public static final C1254210idM LIZ = new C1254210idM();
    public static final Keva LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("route_monitor_keva_data_repo_for_sdk", 1);

    @Override // X.InterfaceC1253430ic6
    public final String read(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return LIZIZ.getString(key, null);
    }

    @Override // X.InterfaceC1253430ic6
    public final void remove(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        LIZIZ.erase(key);
    }

    @Override // X.InterfaceC1253430ic6
    public final void LIZ(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        LIZIZ.storeString(key, value);
    }
}
