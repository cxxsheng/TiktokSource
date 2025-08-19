package X;

import com.bytedance.ug.sdk.deeplink.interfaces.IExecutor;
import java.util.HashMap;

/* renamed from: X.0Hn3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C455620Hn3 {
    public static final HashMap<String, HashMap<Object, ?>> LIZ = new HashMap<>();

    static {
        LIZIZ(IExecutor.class, IExecutor.DEFAULT);
    }

    public static <T> T LIZ(Class<T> cls) {
        HashMap<String, HashMap<Object, ?>> map = LIZ;
        synchronized (map) {
            HashMap<Object, ?> map2 = map.get(cls.getName());
            if (map2 != null) {
                return (T) map2.get("DEFAULT_KEY");
            }
            return null;
        }
    }

    public static <T, K extends T> void LIZIZ(Class<T> cls, K k) {
        if (cls != null && k != null) {
            HashMap<String, HashMap<Object, ?>> map = LIZ;
            synchronized (map) {
                String name = cls.getName();
                HashMap<Object, ?> map2 = map.get(name);
                if (map2 == null) {
                    map2 = new HashMap<>();
                    map.put(name, map2);
                }
                map2.put("DEFAULT_KEY", k);
            }
        }
    }
}
