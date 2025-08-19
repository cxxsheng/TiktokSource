package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Upd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C788460Upd {
    public final String LIZ;
    public final double LIZIZ;
    public final Map<String, Pair<Integer, Double>> LIZJ;
    public final Map<String, Object> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C788460Upd)) {
            return false;
        }
        C788460Upd c788460Upd = (C788460Upd) obj;
        return Intrinsics.areEqual(this.LIZ, c788460Upd.LIZ) && Double.compare(this.LIZIZ, c788460Upd.LIZIZ) == 0 && Intrinsics.areEqual(this.LIZJ, c788460Upd.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c788460Upd.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        long jDoubleToLongBits = Double.doubleToLongBits(this.LIZIZ);
        int i = (iHashCode + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31;
        Map<String, Pair<Integer, Double>> map = this.LIZJ;
        int iHashCode2 = (i + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, Object> map2 = this.LIZLLL;
        return iHashCode2 + (map2 != null ? map2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SceneSwitchInput(currentSceneId=");
        sb.append(this.LIZ);
        sb.append(", avgDuration=");
        sb.append(this.LIZIZ);
        sb.append(", transitions=");
        sb.append(this.LIZJ);
        sb.append(", extraParams=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C788460Upd(String currentSceneId, double d, Map map) {
        Intrinsics.checkNotNullParameter(currentSceneId, "currentSceneId");
        this.LIZ = currentSceneId;
        this.LIZIZ = d;
        this.LIZJ = map;
        this.LIZLLL = null;
    }
}
