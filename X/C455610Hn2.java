package X;

import java.util.HashMap;

/* renamed from: X.0Hn2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C455610Hn2 {
    public static HashMap<String, HashMap<Object, ? extends InterfaceC455030Hm6>> LIZ = new HashMap<>();

    static {
        LIZIZ(InterfaceC455670Hn8.class, InterfaceC455670Hn8.LJIILL);
        LIZIZ(InterfaceExecutorC455650Hn6.class, InterfaceExecutorC455650Hn6.LJIILJJIL);
    }

    public static <T extends InterfaceC455030Hm6> T LIZ(Class<T> cls) {
        synchronized (LIZ) {
            HashMap<String, HashMap<Object, ? extends InterfaceC455030Hm6>> map = LIZ;
            if (map != null) {
                HashMap<Object, ? extends InterfaceC455030Hm6> map2 = map.get(cls.getName());
                if (map2 == null) {
                    return null;
                }
                return (T) map2.get("DEFAULT_KEY");
            }
            return null;
        }
    }

    /* JADX WARN: Incorrect types in method signature: <T::LX/0Hm6;K:TT;>(Ljava/lang/Class<TT;>;TK;)V */
    public static void LIZIZ(Class cls, InterfaceC455030Hm6 interfaceC455030Hm6) {
        synchronized (LIZ) {
            if (LIZ == null) {
                LIZ = new HashMap<>();
            }
            String name = cls.getName();
            HashMap<Object, ? extends InterfaceC455030Hm6> map = LIZ.get(name);
            if (map == null) {
                map = new HashMap<>();
                LIZ.put(name, map);
            }
            map.put("DEFAULT_KEY", interfaceC455030Hm6);
        }
    }
}
