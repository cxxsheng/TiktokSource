package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Y1, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01Y1 {

    @SerializedName("poi_preload_type_pitaya")
    public final Map<String, List<String>> LIZ;

    @SerializedName("poi_preload_type_smart")
    public final Map<String, List<String>> LIZIZ;

    @SerializedName("poi_preload_type_smart_plus")
    public final Map<String, List<String>> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01Y1)) {
            return false;
        }
        C01Y1 c01y1 = (C01Y1) obj;
        return Intrinsics.areEqual(this.LIZ, c01y1.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01y1.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c01y1.LIZJ);
    }

    public final int hashCode() {
        Map<String, List<String>> map = this.LIZ;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Map<String, List<String>> map2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, List<String>> map3 = this.LIZJ;
        return iHashCode2 + (map3 != null ? map3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreloadNewConfig(pitayaConfig=");
        sb.append(this.LIZ);
        sb.append(", smartConfig=");
        sb.append(this.LIZIZ);
        sb.append(", smartConfigPlus=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, List<String>> LIZ() {
        return this.LIZ;
    }

    public final Map<String, List<String>> LIZIZ() {
        return this.LIZIZ;
    }

    public final Map<String, List<String>> LIZJ() {
        return this.LIZJ;
    }

    public C01Y1() {
        this(MapsKt__MapsKt.emptyMap(), MapsKt__MapsKt.emptyMap(), MapsKt__MapsKt.emptyMap());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C01Y1(Map<String, ? extends List<String>> map, Map<String, ? extends List<String>> map2, Map<String, ? extends List<String>> map3) {
        this.LIZ = map;
        this.LIZIZ = map2;
        this.LIZJ = map3;
    }
}
