package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GEV, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GEV {
    public final String LIZ;
    public final String LIZIZ;
    public final Map<String, Object> LIZJ;
    public final Map<String, Object> LIZLLL;
    public final String LJ;

    public C1GEV() {
        this(null, null, null, null, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1GEV)) {
            return false;
        }
        C1GEV c1gev = (C1GEV) obj;
        return Intrinsics.areEqual(this.LIZ, c1gev.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1gev.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1gev.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1gev.LIZLLL) && Intrinsics.areEqual(this.LJ, c1gev.LJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Map<String, Object> map = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, Object> map2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (map2 == null ? 0 : map2.hashCode())) * 31;
        String str2 = this.LJ;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CubeTimingInfo(key=");
        sb.append(this.LIZ);
        sb.append(", url=");
        sb.append(this.LIZIZ);
        sb.append(", metrics=");
        sb.append(this.LIZJ);
        sb.append(", category=");
        sb.append(this.LIZLLL);
        sb.append(", enterFrom=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1GEV(String str, Map map, String str2, Map map2, int i) {
        String key;
        if ((i & 1) != 0) {
            key = "cube_instance_timeline";
        } else {
            key = null;
        }
        str = (i & 2) != 0 ? null : str;
        map = (i & 4) != 0 ? null : map;
        map2 = (i & 8) != 0 ? null : map2;
        str2 = (i & 16) != 0 ? null : str2;
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ = key;
        this.LIZIZ = str;
        this.LIZJ = map;
        this.LIZLLL = map2;
        this.LJ = str2;
    }
}
