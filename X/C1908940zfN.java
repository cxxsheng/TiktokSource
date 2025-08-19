package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zfN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1908940zfN {
    public final boolean LIZ;
    public Map<String, Object> LIZIZ;

    public C1908940zfN() {
        this.LIZ = true;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1908940zfN(Object obj) {
        String name;
        if (obj != null) {
            name = obj.getClass().getName();
        } else {
            name = null;
        }
        this(obj, name, true);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1908940zfN(boolean z, Object obj) {
        String name;
        if (obj != null) {
            name = obj.getClass().getName();
        } else {
            name = null;
        }
        this(obj, name, z);
    }

    public static Object LIZ(C1908940zfN c1908940zfN, Class clazz) {
        Object obj;
        c1908940zfN.getClass();
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        String name = clazz.getName();
        Intrinsics.checkNotNullExpressionValue(name, "clazz.name");
        Map<String, Object> map = c1908940zfN.LIZIZ;
        if (map == null || (obj = ((LinkedHashMap) map).get(name)) == null) {
            return null;
        }
        return obj;
    }

    public C1908940zfN(Object obj, String str, boolean z) {
        this();
        this.LIZ = z;
        if (str != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            this.LIZIZ = linkedHashMap;
            Intrinsics.checkNotNull(linkedHashMap);
            linkedHashMap.put(str, obj);
        }
    }
}
