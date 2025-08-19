package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.playlet.uimodule.utils.JsbGsonMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Yq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C649702Yq {
    public static final Map LIZIZ(JsbGsonMap jsbGsonMap) {
        Intrinsics.checkNotNullParameter(jsbGsonMap, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<T> it = jsbGsonMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (entry.getValue() != null) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                Intrinsics.checkNotNull(value);
                linkedHashMap.put(key, value);
            }
        }
        return linkedHashMap;
    }

    public static final String LIZ(int i, String uniqueId, String seriesId) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(seriesId, "seriesId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(uniqueId);
        sb.append('-');
        sb.append(seriesId);
        sb.append('-');
        sb.append(i);
        return StringBuilderCache.release(sb);
    }
}
