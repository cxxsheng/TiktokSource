package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zVe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1902910zVe {

    @SerializedName("preload")
    public final Map<String, List<C1522600pcF<C1870560yfT>>> LIZ;

    @SerializedName("preload_json")
    public final Map<String, Map<String, C1522600pcF<C1870560yfT>>> LIZIZ;

    @SerializedName("global_preload_config")
    public final C1902960zVj LIZJ;

    @SerializedName("global_preload_config_v2")
    public final Map<String, Map<String, C1522600pcF<C1902950zVi>>> LIZLLL;

    @SerializedName("global_preload_max_alive_time")
    public final long LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1902910zVe)) {
            return false;
        }
        C1902910zVe c1902910zVe = (C1902910zVe) obj;
        return Intrinsics.areEqual(this.LIZ, c1902910zVe.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1902910zVe.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1902910zVe.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1902910zVe.LIZLLL) && this.LJ == c1902910zVe.LJ;
    }

    public final int hashCode() {
        Map<String, List<C1522600pcF<C1870560yfT>>> map = this.LIZ;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Map<String, Map<String, C1522600pcF<C1870560yfT>>> map2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (map2 == null ? 0 : map2.hashCode())) * 31;
        C1902960zVj c1902960zVj = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c1902960zVj == null ? 0 : c1902960zVj.hashCode())) * 31;
        Map<String, Map<String, C1522600pcF<C1902950zVi>>> map3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (map3 != null ? map3.hashCode() : 0)) * 31;
        long j = this.LJ;
        return iHashCode4 + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Tempo2Config(preload=");
        sb.append(this.LIZ);
        sb.append(", preloadJson=");
        sb.append(this.LIZIZ);
        sb.append(", globalPreloadConfig=");
        sb.append(this.LIZJ);
        sb.append(", globalPreloadConfigV2=");
        sb.append(this.LIZLLL);
        sb.append(", globalPreloadMaxAliveTime=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1902960zVj LIZ() {
        return this.LIZJ;
    }

    public final Map<String, Map<String, C1522600pcF<C1902950zVi>>> LIZIZ() {
        return this.LIZLLL;
    }

    public final long LIZJ() {
        return this.LJ;
    }

    public final Map<String, List<C1522600pcF<C1870560yfT>>> LIZLLL() {
        return this.LIZ;
    }

    public final Map<String, Map<String, C1522600pcF<C1870560yfT>>> LJ() {
        return this.LIZIZ;
    }

    public C1902910zVe() {
        this(null, null, null, null, -1L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1902910zVe(Map<String, ? extends List<C1522600pcF<C1870560yfT>>> map, Map<String, ? extends Map<String, C1522600pcF<C1870560yfT>>> map2, C1902960zVj c1902960zVj, Map<String, ? extends Map<String, C1522600pcF<C1902950zVi>>> map3, long j) {
        this.LIZ = map;
        this.LIZIZ = map2;
        this.LIZJ = c1902960zVj;
        this.LIZLLL = map3;
        this.LJ = j;
    }
}
