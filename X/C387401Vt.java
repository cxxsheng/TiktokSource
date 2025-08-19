package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Vt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C387401Vt {

    @SerializedName("hit_record")
    public Map<String, List<Long>> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C387401Vt) && Intrinsics.areEqual(this.LIZ, ((C387401Vt) obj).LIZ);
    }

    public final int hashCode() {
        Map<String, List<Long>> map = this.LIZ;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StrategyFrequencyInfo(hitRecord=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, List<Long>> LIZ() {
        return this.LIZ;
    }

    public C387401Vt() {
        this(new LinkedHashMap());
    }

    public final void LIZIZ(Map<String, List<Long>> map) {
        this.LIZ = map;
    }

    public C387401Vt(Map<String, List<Long>> map) {
        this.LIZ = map;
    }
}
