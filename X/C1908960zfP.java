package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zfP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1908960zfP {
    public final boolean LIZ;
    public Map<String, Object> LIZIZ;

    public C1908960zfP() {
        this.LIZ = true;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1908960zfP(Object obj) {
        String name;
        if (obj != null) {
            name = obj.getClass().getName();
        } else {
            name = null;
        }
        this(obj, name, true);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1908960zfP(boolean z, Object obj) {
        String name;
        if (obj != null) {
            name = obj.getClass().getName();
        } else {
            name = null;
        }
        this(obj, name, z);
    }

    public static Object LIZ(C1908960zfP c1908960zfP, Class clazz) {
        Object obj;
        c1908960zfP.getClass();
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        String name = clazz.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        Map<String, Object> map = c1908960zfP.LIZIZ;
        if (map == null || (obj = ((LinkedHashMap) map).get(name)) == null) {
            return null;
        }
        return obj;
    }

    public C1908960zfP(Object obj, String str, boolean z) {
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
