package X;

import com.ss.android.ug.bus.IUgBusService;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0HKM, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HKM {
    public static final Map<Class, IUgBusService> LIZ = new ConcurrentHashMap();

    public static <T extends IUgBusService> T LIZ(Class<T> cls) {
        return (T) ((ConcurrentHashMap) LIZ).get(cls);
    }

    public static <T extends IUgBusService> void LIZIZ(Class<T> cls, IUgBusService iUgBusService) {
        if (iUgBusService != null) {
            ((ConcurrentHashMap) LIZ).put(cls, iUgBusService);
        }
    }
}
