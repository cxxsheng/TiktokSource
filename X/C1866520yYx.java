package X;

import android.os.Debug;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yYx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1866520yYx {
    public static void LIZ(Function1 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (C1A13.LIZ().LIZ()) {
            if (new SecureRandom().nextFloat() > C1A13.LIZ().LIZIZ()) {
                block.invoke(null);
            }
            Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int[] iArrLIZLLL = C1A13.LIZ().LIZLLL();
            if (iArrLIZLLL == null) {
                iArrLIZLLL = new int[0];
            }
            for (int i : iArrLIZLLL) {
                linkedHashMap.put(Integer.valueOf(i), Long.valueOf(PlatformAbility.LIZIZ.getPerfOpt().LJJIIJZLJL(i, memoryInfo)));
            }
            block.invoke(linkedHashMap);
            return;
        }
        block.invoke(null);
    }

    public static void LIZIZ(Map reportParams, Map map) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(reportParams, "reportParams");
        if (!C1A13.LIZ().LIZ() || map == null) {
            return;
        }
        Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
        Map<String, String> mapLIZJ = C1A13.LIZ().LIZJ();
        if (mapLIZJ == null) {
            mapLIZJ = new HashMap<>();
        }
        for (String str : mapLIZJ.keySet()) {
            int i = Integer.parseInt(str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("memory_type_");
            Map<String, String> mapLIZJ2 = C1A13.LIZ().LIZJ();
            if (mapLIZJ2 == null) {
                mapLIZJ2 = new HashMap<>();
            }
            sb.append(mapLIZJ2.get(str));
            String strRelease = StringBuilderCache.release(sb);
            long jLJJIIJZLJL = PlatformAbility.LIZIZ.getPerfOpt().LJJIIJZLJL(i, memoryInfo);
            Long l = (Long) map.get(Integer.valueOf(i));
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            ((HashMap) reportParams).put(strRelease, String.valueOf(jLJJIIJZLJL - jLongValue));
        }
    }
}
