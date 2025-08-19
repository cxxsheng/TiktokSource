package X;

import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jci, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1292250jci {
    public long LIZ;
    public long LIZIZ;
    public final HashMap<String, Long> LIZJ = new HashMap<>();
    public final HashMap<String, Long> LIZLLL = new HashMap<>();
    public final HashMap<String, Long> LJ = new HashMap<>();
    public final HashMap<String, Long> LJFF = new HashMap<>();
    public final HashMap<String, Long> LJI = new HashMap<>();

    public static long LIZ(long j, Long l) {
        if (l != null) {
            l.longValue();
            return j + l.longValue();
        }
        return j;
    }

    public static void LIZIZ(HashMap plus, HashMap map) {
        Intrinsics.checkNotNullParameter(plus, "$this$plus");
        for (Map.Entry entry : map.entrySet()) {
            plus.put(entry.getKey(), Long.valueOf(LIZ(((Number) entry.getValue()).longValue(), (Long) plus.get(entry.getKey()))));
        }
    }
}
