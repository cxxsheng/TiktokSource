package X;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ppt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1531060ppt {
    public volatile String LIZ;
    public final ConcurrentHashMap<String, String> LIZIZ;
    public String LIZJ;

    public abstract void LIZ();

    public final String toString() {
        String str = this.LIZ;
        if (str != null) {
            return str;
        }
        StringBuilder sb = new StringBuilder(this.LIZJ);
        Map sortedMap = MapsKt__MapsJVMKt.toSortedMap(this.LIZIZ);
        if (sortedMap == null) {
            sortedMap = MapsKt__MapsKt.emptyMap();
        }
        for (Map.Entry entry : sortedMap.entrySet()) {
            sb.append((String) entry.getKey());
            sb.append((String) entry.getValue());
        }
        String it = sb.toString();
        this.LIZ = it;
        Intrinsics.checkExpressionValueIsNotNull(it, "it");
        return it;
    }

    public AbstractC1531060ppt(String str, Map map) {
        this.LIZJ = str;
        this.LIZIZ = new ConcurrentHashMap<>(map);
    }
}
