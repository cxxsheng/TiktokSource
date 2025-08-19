package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LRF, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LRF {
    public final String LIZ;
    public final Map<String, String> LIZIZ;
    public final Map<String, String> LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0LRF)) {
            return false;
        }
        C0LRF c0lrf = (C0LRF) obj;
        return Intrinsics.areEqual(this.LIZ, c0lrf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0lrf.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0lrf.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0lrf.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map<String, String> map = this.LIZIZ;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, String> map2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (map2 == null ? 0 : map2.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NetReqData(baseUrl=");
        sb.append(this.LIZ);
        sb.append(", queryMap=");
        sb.append(this.LIZIZ);
        sb.append(", headerMap=");
        sb.append(this.LIZJ);
        sb.append(", bizData=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0LRF(String str, Map<String, String> map, Map<String, String> map2, String str2) {
        this.LIZ = str;
        this.LIZIZ = map;
        this.LIZJ = map2;
        this.LIZLLL = str2;
    }
}
