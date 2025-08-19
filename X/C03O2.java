package X;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03O2, reason: invalid class name */
/* loaded from: classes12.dex */
public abstract class C03O2 {
    public final String LIZ;
    public final List<C03O3> LIZIZ;

    public abstract Map<String, String> LIZIZ();

    public final Map<String, String> LIZ() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(LIZIZ());
        Iterator<C03O3> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ(linkedHashMap).length();
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C03O2(String scene, List<? extends C03O3> constraints) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(constraints, "constraints");
        this.LIZ = scene;
        this.LIZIZ = constraints;
    }

    public static void LIZJ(String key, String value, Map map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (value.length() > 0) {
            map.put(key, value);
        }
    }
}
