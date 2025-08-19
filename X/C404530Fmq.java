package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fmq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C404530Fmq {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("sqr_has_landing_enable")
    public final Map<String, Boolean> LIZIZ;

    @SerializedName("schema_params")
    public final Map<String, List<String>> LIZJ;

    @SerializedName("scene_common_params")
    public final List<String> LIZLLL;

    @SerializedName("scene_unique_params")
    public final Map<String, List<String>> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C404530Fmq)) {
            return false;
        }
        C404530Fmq c404530Fmq = (C404530Fmq) obj;
        return this.LIZ == c404530Fmq.LIZ && Intrinsics.areEqual(this.LIZIZ, c404530Fmq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c404530Fmq.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c404530Fmq.LIZLLL) && Intrinsics.areEqual(this.LJ, c404530Fmq.LJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Map<String, Boolean> map = this.LIZIZ;
        int iHashCode = (i + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, List<String>> map2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (map2 == null ? 0 : map2.hashCode())) * 31;
        List<String> list = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Map<String, List<String>> map3 = this.LJ;
        return iHashCode3 + (map3 != null ? map3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SeclinkRequestBizInjectSettings(enable=");
        sb.append(this.LIZ);
        sb.append(", sqr_has_landing_enable=");
        sb.append(this.LIZIZ);
        sb.append(", schema_params=");
        sb.append(this.LIZJ);
        sb.append(", scene_common_params=");
        sb.append(this.LIZLLL);
        sb.append(", scene_unique_params=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZLLL;
    }

    public final Map<String, List<String>> LIZJ() {
        return this.LJ;
    }

    public final Map<String, List<String>> LIZLLL() {
        return this.LIZJ;
    }

    public final Map<String, Boolean> LJ() {
        return this.LIZIZ;
    }

    public C404530Fmq() {
        this(false, MapsKt__MapsKt.emptyMap(), null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C404530Fmq(boolean z, Map<String, Boolean> map, Map<String, ? extends List<String>> map2, List<String> list, Map<String, ? extends List<String>> map3) {
        this.LIZ = z;
        this.LIZIZ = map;
        this.LIZJ = map2;
        this.LIZLLL = list;
        this.LJ = map3;
    }
}
