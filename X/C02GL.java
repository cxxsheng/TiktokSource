package X;

import android.text.TextUtils;
import android.util.Pair;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.02GL, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02GL {
    public static final LinkedHashMap<String, Pair<Long, Long>> LIZ = new LinkedHashMap<>(10, 0.75f, true);
    public static final LinkedHashMap<String, Boolean> LIZIZ = new LinkedHashMap<>(10, 0.75f, true);

    public static boolean LIZ(String str) {
        Long lValueOf;
        Object obj;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jLongValue = 0;
        if (TextUtils.isEmpty(str)) {
            lValueOf = 0L;
        } else {
            LinkedHashMap<String, Pair<Long, Long>> linkedHashMap = LIZ;
            synchronized (linkedHashMap) {
                Pair<Long, Long> pair = linkedHashMap.get(str);
                if (pair != null && (obj = pair.second) != null) {
                    jLongValue = ((Long) obj).longValue();
                }
                lValueOf = Long.valueOf(jLongValue);
            }
        }
        if (jCurrentTimeMillis - lValueOf.longValue() > Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
            return false;
        }
        return true;
    }

    public static Long LIZJ(String str, boolean z) {
        Object obj;
        Long lValueOf = null;
        if (str == null) {
            return null;
        }
        if (z && !LIZ(str)) {
            return -1L;
        }
        LinkedHashMap<String, Pair<Long, Long>> linkedHashMap = LIZ;
        synchronized (linkedHashMap) {
            Pair<Long, Long> pair = linkedHashMap.get(str);
            if (pair != null && (obj = pair.first) != null) {
                lValueOf = Long.valueOf(((Long) obj).longValue());
            }
        }
        return lValueOf;
    }

    public static void LIZIZ(long j, String str, boolean z) {
        if (!TextUtils.isEmpty(str)) {
            long jCurrentTimeMillis = 0;
            if (j > 0) {
                LinkedHashMap<String, Pair<Long, Long>> linkedHashMap = LIZ;
                synchronized (linkedHashMap) {
                    Long lValueOf = Long.valueOf(j);
                    if (z) {
                        jCurrentTimeMillis = System.currentTimeMillis();
                    }
                    linkedHashMap.put(str, new Pair<>(lValueOf, Long.valueOf(jCurrentTimeMillis)));
                    linkedHashMap.get(str);
                    if (linkedHashMap.size() > 10) {
                        Iterator<Map.Entry<String, Pair<Long, Long>>> it = linkedHashMap.entrySet().iterator();
                        it.next();
                        it.remove();
                    }
                }
            }
        }
    }
}
