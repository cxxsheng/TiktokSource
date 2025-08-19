package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gQr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1169580gQr {
    public static final /* synthetic */ int LJFF = 0;
    public final String LIZ;
    public final Map<String, Object> LIZIZ;
    public final String LIZJ;
    public final Map<String, Object> LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1169580gQr)) {
            return false;
        }
        C1169580gQr c1169580gQr = (C1169580gQr) obj;
        return Intrinsics.areEqual(this.LIZ, c1169580gQr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1169580gQr.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1169580gQr.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1169580gQr.LIZLLL) && Intrinsics.areEqual(this.LJ, c1169580gQr.LJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Map<String, Object> map = this.LIZIZ;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Map<String, Object> map2 = this.LIZLLL;
        return ((iHashCode3 + (map2 != null ? map2.hashCode() : 0)) * 31) + this.LJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchPrefetchConfig(url=");
        sb.append(this.LIZ);
        sb.append(", params=");
        sb.append(this.LIZIZ);
        sb.append(", ackUrl=");
        sb.append(this.LIZJ);
        sb.append(", ackParams=");
        sb.append(this.LIZLLL);
        sb.append(", alias=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1169580gQr(String url, String str, String alias, Map map, Map map2) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(alias, "alias");
        this.LIZ = url;
        this.LIZIZ = map;
        this.LIZJ = str;
        this.LIZLLL = map2;
        this.LJ = alias;
    }
}
