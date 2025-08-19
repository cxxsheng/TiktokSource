package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Q3, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01Q3 {

    @SerializedName("support_type")
    public Set<String> LIZ;

    @SerializedName("avoid_rule")
    public Map<String, ? extends Set<String>> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01Q3)) {
            return false;
        }
        C01Q3 c01q3 = (C01Q3) obj;
        return Intrinsics.areEqual(this.LIZ, c01q3.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01q3.LIZIZ);
    }

    public final int hashCode() {
        Set<String> set = this.LIZ;
        int iHashCode = (set == null ? 0 : set.hashCode()) * 31;
        Map<String, ? extends Set<String>> map = this.LIZIZ;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AvoidRuleConfig(supportType=");
        sb.append(this.LIZ);
        sb.append(", avoidRule=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, Set<String>> LIZ() {
        return this.LIZIZ;
    }

    public final Set<String> LIZIZ() {
        return this.LIZ;
    }

    public C01Q3() {
        this(null, null);
    }

    public C01Q3(Set<String> set, Map<String, ? extends Set<String>> map) {
        this.LIZ = set;
        this.LIZIZ = map;
    }
}
