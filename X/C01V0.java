package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01V0, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01V0 {
    /* JADX WARN: Multi-variable type inference failed */
    public static final ConcurrentHashMap<String, String> LIZ(HashMap<String, String> map) {
        ConcurrentHashMap<String, String> concurrentHashMap = new ConcurrentHashMap<>();
        Set<Map.Entry<String, String>> setEntrySet = map.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (entry.getKey() == null || entry.getValue() == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("cast error ");
                sb.append((String) entry.getKey());
                sb.append(' ');
                sb.append((String) entry.getValue());
                ALog.e("TrackSessionManager", StringBuilderCache.release(sb));
            }
            if (entry.getKey() != null) {
                if (entry.getValue() == null) {
                    concurrentHashMap.put(entry.getKey(), "");
                } else {
                    concurrentHashMap.put(entry.getKey(), entry.getValue());
                }
            }
        }
        return concurrentHashMap;
    }

    public static final void LIZIZ(Map map, ConcurrentHashMap concurrentHashMap) {
        for (Map.Entry entry : map.entrySet()) {
            if (entry.getKey() == null || entry.getValue() == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("put all error ");
                sb.append((String) entry.getKey());
                sb.append(' ');
                sb.append((String) entry.getValue());
                ALog.e("TrackSessionManager", StringBuilderCache.release(sb));
            }
            if (entry.getKey() != null) {
                if (entry.getValue() == null) {
                    concurrentHashMap.put(entry.getKey(), "");
                } else {
                    concurrentHashMap.put(entry.getKey(), entry.getValue());
                }
            }
        }
    }
}
