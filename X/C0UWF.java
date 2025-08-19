package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UWF, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UWF {

    @SerializedName("yellow_point_source_type")
    public String LIZ;

    @SerializedName("optimize_strategy_hit_info")
    public Map<String, Integer> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UWF)) {
            return false;
        }
        C0UWF c0uwf = (C0UWF) obj;
        return Intrinsics.areEqual(this.LIZ, c0uwf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0uwf.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map<String, Integer> map = this.LIZIZ;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("YellowPointReqOptimizeInfo(yellowPointSourceType=");
        sb.append(this.LIZ);
        sb.append(", optimizeStrategyHitInfo=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C0UWF() {
        this("all", new HashMap());
    }

    public final void LIZIZ(Map<String, Integer> map) {
        this.LIZIZ = map;
    }

    public final void LIZJ(String str) {
        this.LIZ = str;
    }

    public C0UWF(String str, Map<String, Integer> map) {
        this.LIZ = str;
        this.LIZIZ = map;
    }
}
