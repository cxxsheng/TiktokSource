package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.common.cache.CacheBuilder;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMSetReadStateSettings;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Jkn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C505180Jkn {
    public static final ConcurrentMap<Long, Integer> LIZ;

    static {
        CacheBuilder<Object, Object> cacheBuilderNewBuilder = CacheBuilder.newBuilder();
        cacheBuilderNewBuilder.maximumSize(IMSetReadStateSettings.LIZ().LJ());
        LIZ = cacheBuilderNewBuilder.build().asMap();
    }

    public static void LIZJ() {
        IMLog.i("reset all");
        ConcurrentMap<Long, Integer> msgRetryCountMap = LIZ;
        Intrinsics.checkNotNullExpressionValue(msgRetryCountMap, "msgRetryCountMap");
        Iterator<Map.Entry<Long, Integer>> it = msgRetryCountMap.entrySet().iterator();
        while (it.hasNext()) {
            Long key = it.next().getKey();
            Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
            LIZLLL(key.longValue());
        }
    }

    public static void LIZLLL(long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reset retry count ");
        sb.append(j);
        IMLog.i(StringBuilderCache.release(sb));
        ConcurrentMap<Long, Integer> msgRetryCountMap = LIZ;
        Intrinsics.checkNotNullExpressionValue(msgRetryCountMap, "msgRetryCountMap");
        msgRetryCountMap.put(Long.valueOf(j), Integer.valueOf(IMSetReadStateSettings.LIZ().LIZ()));
    }

    public static boolean LIZ(long j) {
        Integer num;
        ConcurrentMap<Long, Integer> concurrentMap = LIZ;
        if (!concurrentMap.containsKey(Long.valueOf(j))) {
            LIZLLL(j);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(j);
        sb.append(' ');
        sb.append(concurrentMap);
        sb.append('}');
        IMLog.LIZ(StringBuilderCache.release(sb));
        if (!concurrentMap.containsKey(Long.valueOf(j)) || (num = concurrentMap.get(Long.valueOf(j))) == null || num.intValue() <= 0) {
            return false;
        }
        return true;
    }

    public static void LIZIZ(long j) {
        int iIntValue;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("msgId ");
        sb.append(j);
        IMLog.i(StringBuilderCache.release(sb));
        ConcurrentMap<Long, Integer> concurrentMap = LIZ;
        if (!concurrentMap.containsKey(Long.valueOf(j))) {
            LIZLLL(j);
        }
        Integer num = concurrentMap.get(Long.valueOf(j));
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("count ");
        sb2.append(iIntValue);
        IMLog.i(StringBuilderCache.release(sb2));
        if (iIntValue != 0) {
            concurrentMap.put(Long.valueOf(j), Integer.valueOf(iIntValue - 1));
        }
    }
}
