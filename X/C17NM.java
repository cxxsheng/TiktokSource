package X;

import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17NM, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17NM {
    public final Uri LIZ;
    public final Map<String, Object> LIZIZ;
    public final C17NN LIZJ;
    public final boolean LIZLLL;
    public double LJ;

    public C17NM() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17NM)) {
            return false;
        }
        C17NM c17nm = (C17NM) obj;
        return Intrinsics.areEqual(this.LIZ, c17nm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c17nm.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c17nm.LIZJ) && this.LIZLLL == c17nm.LIZLLL && Double.compare(this.LJ, c17nm.LJ) == 0;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Map<String, Object> map = this.LIZIZ;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        C17NN c17nn = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (c17nn != null ? c17nn.hashCode() : 0)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        long jDoubleToLongBits = Double.doubleToLongBits(this.LJ);
        return iHashCode3 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoadConfig(url=");
        sb.append(this.LIZ);
        sb.append(", initData=");
        sb.append(this.LIZIZ);
        sb.append(", lifecycle=");
        sb.append(this.LIZJ);
        sb.append(", allowFallback=");
        sb.append(this.LIZLLL);
        sb.append(", startTime=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C17NM(Uri url, Map map, C17NN c17nn, boolean z, int i) {
        map = (i & 2) != 0 ? null : map;
        c17nn = (i & 4) != 0 ? null : c17nn;
        z = (i & 8) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = url;
        this.LIZIZ = map;
        this.LIZJ = c17nn;
        this.LIZLLL = z;
        this.LJ = 0.0d;
    }
}
