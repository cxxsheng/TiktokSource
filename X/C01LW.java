package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01LW, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01LW {

    @SerializedName("abtest_kv_map")
    public final Map<String, String> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C01LW) && Intrinsics.areEqual(this.LIZ, ((C01LW) obj).LIZ);
    }

    public final int hashCode() {
        Map<String, String> map = this.LIZ;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreciseExposureResponse(abValues=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, String> LIZ() {
        return this.LIZ;
    }

    public C01LW() {
        this(null);
    }

    public C01LW(Map<String, String> map) {
        this.LIZ = map;
    }
}
