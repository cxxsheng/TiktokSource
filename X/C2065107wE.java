package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07wE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2065107wE {
    public static final Map<String, Pair<Integer, Boolean>> LIZ = new LinkedHashMap();

    @JvmStatic
    public static final boolean LIZ(int i, String str) {
        String str2;
        boolean z = false;
        if (i <= 10000 && i >= 0) {
            Map<String, Pair<Integer, Boolean>> map = LIZ;
            Pair pair = (Pair) ((LinkedHashMap) map).get(str);
            if (pair != null && ((Number) pair.getFirst()).intValue() == i) {
                return ((Boolean) pair.getSecond()).booleanValue();
            }
            C1GAW.LIZ.getClass();
            C1GAZ c1gaz = C1GAW.LIZJ;
            if (c1gaz != null && (str2 = c1gaz.LIZJ) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str2);
                sb.append(str);
                if (((StringBuilderCache.release(sb).hashCode() % 10000) + 10000) % 10000 < i) {
                    z = true;
                }
                Intrinsics.checkNotNull(str);
                map.put(str, new Pair<>(Integer.valueOf(i), Boolean.valueOf(z)));
            }
        }
        return z;
    }
}
