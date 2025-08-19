package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JeH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C501140JeH {
    public final Map<String, Object> LIZ = new LinkedHashMap();

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CollectorConfig{properties=");
        sb.append(this.LIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final Object LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return ((LinkedHashMap) this.LIZ).get(key);
    }
}
