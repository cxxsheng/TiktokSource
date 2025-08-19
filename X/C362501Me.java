package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Me, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C362501Me {

    @SerializedName("data_source_map")
    public Map<String, ? extends Map<String, String>> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C362501Me) && Intrinsics.areEqual(this.LIZ, ((C362501Me) obj).LIZ);
    }

    public final int hashCode() {
        Map<String, ? extends Map<String, String>> map = this.LIZ;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TraceDataSourceConfig(dataSourceMap=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, Map<String, String>> LIZ() {
        return this.LIZ;
    }

    public C362501Me() {
        this(null);
    }

    public C362501Me(Map<String, ? extends Map<String, String>> map) {
        this.LIZ = map;
    }
}
