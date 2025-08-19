package X;

import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yp6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1876530yp6 {
    public static InterfaceC1876540yp7 LIZ;
    public static InterfaceC1757270vik LIZIZ;

    @JvmStatic
    public static final void LIZIZ(String eventName, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        InterfaceC1757270vik interfaceC1757270vik = LIZIZ;
        if (interfaceC1757270vik != null) {
            interfaceC1757270vik.onEventV3(eventName, map);
        }
    }

    @JvmStatic
    public static final void LIZ(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        InterfaceC1876540yp7 interfaceC1876540yp7 = LIZ;
        if (interfaceC1876540yp7 != null) {
            if (str == null) {
                str = "";
            }
            interfaceC1876540yp7.d(tag, str);
        }
    }
}
