package X;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tvu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1688550tvu {
    public static final HashMap<String, C1688560tvv> LIZ = new HashMap<>();
    public static final Map<String, Integer> LIZIZ = new LinkedHashMap();

    public static C1688560tvv LIZ(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        HashMap<String, C1688560tvv> map = LIZ;
        if (map.get(type) == null) {
            map.put(type, new C1688560tvv());
        }
        C1688560tvv c1688560tvv = map.get(type);
        Intrinsics.checkNotNull(c1688560tvv);
        return c1688560tvv;
    }
}
