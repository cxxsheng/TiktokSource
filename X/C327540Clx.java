package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Clx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C327540Clx {
    public final Boolean LIZ;
    public final Boolean LIZIZ;
    public final String LIZJ;
    public final Boolean LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final Map<String, Object> LJIIIZ;

    public C327540Clx() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C327540Clx)) {
            return false;
        }
        C327540Clx c327540Clx = (C327540Clx) obj;
        return Intrinsics.areEqual(this.LIZ, c327540Clx.LIZ) && Intrinsics.areEqual(this.LIZIZ, c327540Clx.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c327540Clx.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c327540Clx.LIZLLL) && Intrinsics.areEqual(this.LJ, c327540Clx.LJ) && Intrinsics.areEqual(this.LJFF, c327540Clx.LJFF) && Intrinsics.areEqual(this.LJI, c327540Clx.LJI) && Intrinsics.areEqual(this.LJII, c327540Clx.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c327540Clx.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c327540Clx.LJIIIZ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Map<String, Object> map = this.LJIIIZ;
        return iHashCode9 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchParams(isLuban=");
        sb.append(this.LIZ);
        sb.append(", thirdParty=");
        sb.append(this.LIZIZ);
        sb.append(", productId=");
        sb.append(this.LIZJ);
        sb.append(", fullscreen=");
        sb.append(this.LIZLLL);
        sb.append(", enterFrom=");
        sb.append(this.LJ);
        sb.append(", authorId=");
        sb.append(this.LJFF);
        sb.append(", enterMethod=");
        sb.append(this.LJI);
        sb.append(", enterFromSecond=");
        sb.append(this.LJII);
        sb.append(", searchPageSchema=");
        sb.append(this.LJIIIIZZ);
        sb.append(", searchPageParams=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C327540Clx(Boolean bool, Boolean bool2, String str, Boolean bool3, String str2, String str3, String str4, String str5, Map map, int i) {
        str3 = (i & 64) != 0 ? null : str3;
        str4 = (i & 128) != 0 ? null : str4;
        str5 = (i & 256) != 0 ? null : str5;
        map = (i & 512) != 0 ? null : map;
        this.LIZ = bool;
        this.LIZIZ = bool2;
        this.LIZJ = str;
        this.LIZLLL = bool3;
        this.LJ = str2;
        this.LJFF = null;
        this.LJI = str3;
        this.LJII = str4;
        this.LJIIIIZZ = str5;
        this.LJIIIZ = map;
    }
}
