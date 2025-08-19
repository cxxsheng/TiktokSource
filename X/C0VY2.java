package X;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0VY2, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VY2 {
    public static final Map<Class, InterfaceC799790VIw> LIZ = new ConcurrentHashMap();

    public static <T extends InterfaceC799790VIw> T LIZ(Class<T> cls) {
        return (T) ((ConcurrentHashMap) LIZ).get(cls);
    }
}
