package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NHL, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NHL {
    public final String LIZ;
    public final String LIZIZ;
    public final Map<String, String> LIZJ;
    public final Map<String, String> LIZLLL;
    public final Map<String, String> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0NHL)) {
            return false;
        }
        C0NHL c0nhl = (C0NHL) obj;
        return Intrinsics.areEqual(this.LIZ, c0nhl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0nhl.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0nhl.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0nhl.LIZLLL) && Intrinsics.areEqual(this.LJ, c0nhl.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        Map<String, String> map = this.LIZJ;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, String> map2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, String> map3 = this.LJ;
        return iHashCode3 + (map3 != null ? map3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MallRequestConfig(apiUrl=");
        sb.append(this.LIZ);
        sb.append(", method=");
        sb.append(this.LIZIZ);
        sb.append(", headerMap=");
        sb.append(this.LIZJ);
        sb.append(", GetDataMap=");
        sb.append(this.LIZLLL);
        sb.append(", PostDataMap=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0NHL(String apiUrl, Map map, Map map2, Map map3, String method) {
        Intrinsics.checkNotNullParameter(apiUrl, "apiUrl");
        Intrinsics.checkNotNullParameter(method, "method");
        this.LIZ = apiUrl;
        this.LIZIZ = method;
        this.LIZJ = map;
        this.LIZLLL = map2;
        this.LJ = map3;
    }
}
