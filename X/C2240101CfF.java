package X;

import java.util.HashMap;
import java.util.Map;

/* renamed from: X.1CfF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2240101CfF {
    public static Map<Class, InterfaceC2240111CfG<?>> LIZ;

    static {
        AbstractC2240091CfE.load();
    }

    public static <T> T LIZ(Class<T> cls) {
        InterfaceC2240111CfG interfaceC2240111CfG;
        Map<Class, InterfaceC2240111CfG<?>> map = LIZ;
        if (map != null && ((HashMap) map).containsKey(cls) && (interfaceC2240111CfG = (InterfaceC2240111CfG) ((HashMap) LIZ).get(cls)) != null) {
            return (T) interfaceC2240111CfG.LIZ();
        }
        return null;
    }
}
