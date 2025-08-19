package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jp5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1299920jp5 {
    public static final C1299920jp5 LIZ = new C1299920jp5();
    public static final Map<Class<? extends InterfaceC1298600jmx>, InterfaceC1298600jmx> LIZIZ = new LinkedHashMap();

    static {
        new LinkedHashMap();
    }

    public final synchronized <T extends InterfaceC1298600jmx> T LIZ(Class<T> serviceClass) {
        T t2;
        Intrinsics.checkNotNullParameter(serviceClass, "serviceClass");
        Object obj = ((LinkedHashMap) LIZIZ).get(serviceClass);
        if (obj instanceof InterfaceC1298600jmx) {
            t2 = (T) obj;
        } else {
            t2 = null;
        }
        return t2;
    }
}
