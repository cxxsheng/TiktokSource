package X;

import com.bytedance.grecorder.base.log.RecorderLog;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0wQZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1784440wQZ {
    public static final Map<String, Long> LIZ = new ConcurrentHashMap();
    public static final Map<String, Long> LIZIZ = new ConcurrentHashMap();
    public static final Map<String, Long> LIZJ = new ConcurrentHashMap();

    public static void LIZIZ(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((ConcurrentHashMap) LIZ).put(str, Long.valueOf(jCurrentTimeMillis));
    }

    public static long LIZ(String str) {
        Long l = (Long) ((ConcurrentHashMap) LIZIZ).remove(str);
        Long l2 = (Long) ((ConcurrentHashMap) LIZJ).remove(str);
        if (l != null && l2 != null) {
            long jLongValue = l.longValue() / l2.longValue();
            if (RecorderLog.LIZJ()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Session [");
                sb.append(str);
                sb.append("] : Average cost ");
                sb.append(jLongValue);
                sb.append(" ms for ");
                sb.append(l2);
                sb.append(" count.");
                RecorderLog.LIZ("TimeCostLogTool", StringBuilderCache.release(sb));
            }
            return jLongValue;
        }
        if (RecorderLog.LIZJ()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("error, not find ");
            sb2.append(str);
            RecorderLog.LIZ("TimeCostLogTool", StringBuilderCache.release(sb2));
            return 0L;
        }
        return 0L;
    }

    public static long LIZJ(String str) {
        Map<String, Long> map = LIZ;
        long jCurrentTimeMillis = 0;
        if (!((ConcurrentHashMap) map).containsKey(str)) {
            if (RecorderLog.LIZJ()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("error, not find ");
                sb.append(str);
                RecorderLog.LIZ("TimeCostLogTool", StringBuilderCache.release(sb));
            }
            return 0L;
        }
        Long l = (Long) ((ConcurrentHashMap) map).remove(str);
        if (l != null) {
            jCurrentTimeMillis = System.currentTimeMillis() - l.longValue();
        }
        if (RecorderLog.LIZJ()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#Session [");
            sb2.append(str);
            sb2.append("] : ");
            sb2.append(jCurrentTimeMillis);
            sb2.append(" ms");
            RecorderLog.LIZ("TimeCostLogTool", StringBuilderCache.release(sb2));
        }
        return jCurrentTimeMillis;
    }

    public static void LIZLLL(String str) {
        long jCurrentTimeMillis;
        long jLongValue;
        Map<String, Long> map = LIZ;
        if (!((ConcurrentHashMap) map).containsKey(str)) {
            if (RecorderLog.LIZJ()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("error, not find ");
                sb.append(str);
                RecorderLog.LIZ("TimeCostLogTool", StringBuilderCache.release(sb));
                return;
            }
            return;
        }
        Long l = (Long) ((ConcurrentHashMap) map).remove(str);
        if (l != null) {
            jCurrentTimeMillis = System.currentTimeMillis() - l.longValue();
        } else {
            jCurrentTimeMillis = 0;
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZIZ;
        Long l2 = (Long) concurrentHashMap.get(str);
        if (l2 == null) {
            jLongValue = jCurrentTimeMillis;
        } else {
            jLongValue = l2.longValue() + jCurrentTimeMillis;
        }
        concurrentHashMap.put(str, Long.valueOf(jLongValue));
        ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) LIZJ;
        Long l3 = (Long) concurrentHashMap2.get(str);
        long jLongValue2 = 1;
        if (l3 != null) {
            jLongValue2 = 1 + l3.longValue();
        }
        concurrentHashMap2.put(str, Long.valueOf(jLongValue2));
        if (RecorderLog.LIZJ()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#End of once. Session [");
            sb2.append(str);
            sb2.append("]: ");
            sb2.append(jCurrentTimeMillis);
            sb2.append(" ms");
            RecorderLog.LIZ("TimeCostLogTool", StringBuilderCache.release(sb2));
        }
    }
}
