package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01PH, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01PH {
    public final Map<String, String> LIZ;

    public C01PH() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C01PH) && Intrinsics.areEqual(this.LIZ, ((C01PH) obj).LIZ);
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
        sb.append("EstimateScoreFeatureConfig(configMap=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01PH(Object obj) {
        this.LIZ = MapsKt__MapsKt.emptyMap();
    }
}
