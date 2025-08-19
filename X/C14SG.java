package X;

import com.bytedance.ies.fluent2.builder.LogConfig;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14SG, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14SG {
    public LogConfig<?> LIZ;
    public final Map<Integer, Map<String, Object>> LIZIZ;
    public final Map<Integer, List<Long>> LIZJ;
    public final Map<Integer, List<Long>> LIZLLL;

    public C14SG() {
        Intrinsics.checkNotNullParameter(null, "monitor");
        this.LIZIZ = new LinkedHashMap();
        this.LIZJ = new LinkedHashMap();
        this.LIZLLL = new LinkedHashMap();
    }

    public static void LIZ(String str, String str2, String str3, List list, Map map) {
        int i = 0;
        if (list != null && !list.isEmpty()) {
            int size = list.size();
            long j = 0;
            long j2 = 0;
            if (size > 0) {
                while (true) {
                    int i2 = i + 1;
                    long jLongValue = ((Number) list.get(i)).longValue();
                    if (jLongValue > j) {
                        j = jLongValue;
                    }
                    j2 += jLongValue;
                    if (i2 >= size) {
                        break;
                    } else {
                        i = i2;
                    }
                }
                long j3 = j;
                j = j2;
                j2 = j3;
            }
            map.put(str, Integer.valueOf(size));
            map.put(str2, Long.valueOf(j / size));
            map.put(str3, Long.valueOf(j2));
            list.clear();
            return;
        }
        map.put(str, 0);
        map.put(str2, 0);
        map.put(str3, 0);
    }
}
