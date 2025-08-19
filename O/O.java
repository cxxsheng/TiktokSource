package O;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* loaded from: classes3.dex */
public final /* synthetic */ class O {
    public static final ConcurrentMap instances = new ConcurrentHashMap();

    public static String C(Object obj, Object obj2) {
        return C(obj, obj2);
    }

    public static String C(Object obj, Object obj2, Object obj3) {
        return C(obj, obj2, obj3);
    }

    public static String C(Object obj, Object obj2, Object obj3, Object obj4) {
        return C(obj, obj2, obj3, obj4);
    }

    public static String C(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return C(obj, obj2, obj3, obj4, obj5);
    }

    public static String C(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        return C(obj, obj2, obj3, obj4, obj5, obj6);
    }

    public static String C(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        return C(obj, obj2, obj3, obj4, obj5, obj6, obj7);
    }

    public static String C(Object... objArr) {
        StringBuilder sb = new StringBuilder();
        for (Object obj : objArr) {
            sb.append(obj);
        }
        return sb.toString();
    }

    public static Object init(Class cls) {
        Object obj = instances.get(cls);
        if (obj != null) {
            return obj;
        }
        try {
            Object objCast = cls.cast(cls.getDeclaredConstructors()[0].newInstance(new Object[0]));
            instances.put(cls, objCast);
            return objCast;
        } catch (Throwable th) {
            th.printStackTrace();
            throw new RuntimeException(th.getMessage(), th.getCause());
        }
    }
}
