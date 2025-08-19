package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09vA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2568109vA {

    @SerializedName("filter_rules")
    public final Map<String, C2054707uY> LIZ;

    @SerializedName("filter_config")
    public final Map<String, C2055307ue> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2568109vA)) {
            return false;
        }
        C2568109vA c2568109vA = (C2568109vA) obj;
        return Intrinsics.areEqual(this.LIZ, c2568109vA.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2568109vA.LIZIZ);
    }

    public final int hashCode() {
        Map<String, C2054707uY> map = this.LIZ;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Map<String, C2055307ue> map2 = this.LIZIZ;
        return iHashCode + (map2 != null ? map2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameCPSettingFilterConfig(filterRulesMap=");
        sb.append(this.LIZ);
        sb.append(", filterConfigMap=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, C2055307ue> LIZ() {
        return this.LIZIZ;
    }

    public final Map<String, C2054707uY> LIZIZ() {
        return this.LIZ;
    }

    public C2568109vA() {
        this(null, null);
    }

    public C2568109vA(Map<String, C2054707uY> map, Map<String, C2055307ue> map2) {
        this.LIZ = map;
        this.LIZIZ = map2;
    }
}
