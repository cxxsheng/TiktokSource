package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DaS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2262611DaS {
    public final int LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final List<Integer> LIZLLL;
    public final String LJ;
    public final boolean LJFF;
    public final int LJI;
    public final Long LJII;
    public final Integer LJIIIIZZ;

    public C2262611DaS() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2262611DaS)) {
            return false;
        }
        C2262611DaS c2262611DaS = (C2262611DaS) obj;
        return this.LIZ == c2262611DaS.LIZ && Intrinsics.areEqual(this.LIZIZ, c2262611DaS.LIZIZ) && this.LIZJ == c2262611DaS.LIZJ && Intrinsics.areEqual(this.LIZLLL, c2262611DaS.LIZLLL) && Intrinsics.areEqual(this.LJ, c2262611DaS.LJ) && this.LJFF == c2262611DaS.LJFF && this.LJI == c2262611DaS.LJI && Intrinsics.areEqual(this.LJII, c2262611DaS.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c2262611DaS.LJIIIIZZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (((i + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ) * 31;
        List<Integer> list = this.LIZLLL;
        int iHashCode2 = (((((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.LJ.hashCode()) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + this.LJI) * 31;
        Long l = this.LJII;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Integer num = this.LJIIIIZZ;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PostLoadReqParamWrapper(queryType=");
        sb.append(this.LIZ);
        sb.append(", awemeId=");
        sb.append(this.LIZIZ);
        sb.append(", filterMode=");
        sb.append(this.LIZJ);
        sb.append(", filterRules=");
        sb.append(this.LIZLLL);
        sb.append(", newPageFrom=");
        sb.append(this.LJ);
        sb.append(", useNewRequest=");
        sb.append(this.LJFF);
        sb.append(", loadCount=");
        sb.append(this.LJI);
        sb.append(", totalFavorited=");
        sb.append(this.LJII);
        sb.append(", totalAwemeCount=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2262611DaS(int i, String str, int i2, int i3, Long l, Integer num, int i4) {
        String str2;
        i2 = (i4 & 4) != 0 ? 0 : i2;
        if ((i4 & 16) != 0) {
            str2 = "";
        } else {
            str2 = ProfileManager.VERSION;
        }
        i3 = (i4 & 64) != 0 ? 0 : i3;
        l = (i4 & 128) != 0 ? null : l;
        num = (i4 & 256) != 0 ? null : num;
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = i2;
        this.LIZLLL = null;
        this.LJ = str2;
        this.LJFF = false;
        this.LJI = i3;
        this.LJII = l;
        this.LJIIIIZZ = num;
    }
}
