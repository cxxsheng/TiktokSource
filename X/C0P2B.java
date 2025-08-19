package X;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0P2B, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P2B {
    public static void LIZ(InterfaceC642470P1u service, String str) {
        C0P2N c0p2nLIZ;
        C0P35 c0p35LIZJ;
        C0P2N c0p2n;
        Intrinsics.checkNotNullParameter(service, "service");
        if (str != null) {
            String str2 = null;
            if (!StringsKt__StringsKt.isBlank(str)) {
                C0P35 c0p35LIZJ2 = service.LIZJ();
                if (c0p35LIZJ2 != null && (c0p2n = (C0P2N) c0p35LIZJ2.LIZIZ("TYPE_LIVE_RTC_EXT_INFO", Reflection.getOrCreateKotlinClass(C0P2N.class))) != null) {
                    str2 = c0p2n.LIZ;
                }
                if (!Intrinsics.areEqual(str2, str) && (c0p2nLIZ = C642400P1n.LIZ(str)) != null && (c0p35LIZJ = service.LIZJ()) != null) {
                    c0p35LIZJ.LIZ(c0p2nLIZ, "TYPE_LIVE_RTC_EXT_INFO");
                }
            }
        }
    }
}
