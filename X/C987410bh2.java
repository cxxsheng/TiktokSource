package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bh2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C987410bh2 {
    public final String LIZ;
    public final String LIZIZ;
    public final Map<String, String> LIZJ;
    public final boolean LIZLLL;
    public final Map<Object, Object> LJ;
    public final int LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C987410bh2)) {
            return false;
        }
        C987410bh2 c987410bh2 = (C987410bh2) obj;
        return Intrinsics.areEqual(this.LIZ, c987410bh2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c987410bh2.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c987410bh2.LIZJ) && this.LIZLLL == c987410bh2.LIZLLL && Intrinsics.areEqual(this.LJ, c987410bh2.LJ) && this.LJFF == c987410bh2.LJFF;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Map<String, String> map = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (map == null ? 0 : map.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        Map<Object, Object> map2 = this.LJ;
        return ((iHashCode3 + (map2 != null ? map2.hashCode() : 0)) * 31) + this.LJFF;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyC2SearchReqParams(type=");
        sb.append(this.LIZ);
        sb.append(", fromPage=");
        sb.append(this.LIZIZ);
        sb.append(", penetrateParams=");
        sb.append(this.LIZJ);
        sb.append(", useRequestApiV1=");
        sb.append(this.LIZLLL);
        sb.append(", paramsApiV1=");
        sb.append(this.LJ);
        sb.append(", fetchType=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C987410bh2(String type, String str, Map map, boolean z, Map map2, int i, int i2) {
        z = (i2 & 8) != 0 ? false : z;
        map2 = (i2 & 16) != 0 ? null : map2;
        i = (i2 & 32) != 0 ? 0 : i;
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = str;
        this.LIZJ = map;
        this.LIZLLL = z;
        this.LJ = map2;
        this.LJFF = i;
    }
}
