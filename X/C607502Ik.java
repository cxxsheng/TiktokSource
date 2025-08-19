package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Ik, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C607502Ik {
    public static final ConcurrentHashMap<String, InterfaceC1241000iI3> LIZ = new ConcurrentHashMap<>();

    public static InterfaceC1241000iI3 LIZ() {
        ConcurrentHashMap<String, InterfaceC1241000iI3> concurrentHashMap = LIZ;
        InterfaceC1241000iI3 interfaceC1241000iI3 = concurrentHashMap.get("gecko_deeplink");
        if (interfaceC1241000iI3 == null) {
            Keva keva = Keva.getRepo("gecko_deeplink");
            Intrinsics.checkExpressionValueIsNotNull(keva, "keva");
            C607602Il c607602Il = new C607602Il(keva);
            concurrentHashMap.put("gecko_deeplink", c607602Il);
            return c607602Il;
        }
        return interfaceC1241000iI3;
    }

    public static InterfaceC1241000iI3 LIZIZ(int i, String str) {
        ConcurrentHashMap<String, InterfaceC1241000iI3> concurrentHashMap = LIZ;
        InterfaceC1241000iI3 interfaceC1241000iI3 = concurrentHashMap.get(str);
        if (interfaceC1241000iI3 == null) {
            Keva keva = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(str, i);
            Intrinsics.checkExpressionValueIsNotNull(keva, "keva");
            C607602Il c607602Il = new C607602Il(keva);
            concurrentHashMap.put(str, c607602Il);
            return c607602Il;
        }
        return interfaceC1241000iI3;
    }
}
