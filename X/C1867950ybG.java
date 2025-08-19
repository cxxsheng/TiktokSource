package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ybG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1867950ybG {

    @SerializedName("City")
    public final C1867960ybH LIZ;

    @SerializedName("Continent")
    public final C1867960ybH LIZIZ;

    @SerializedName("Country")
    public final C1867960ybH LIZJ;

    @SerializedName("District")
    public final C1867960ybH LIZLLL;

    @SerializedName("GPS")
    public final C958560awV LJ;

    @SerializedName("Place")
    public final C1868000ybL LJFF;

    @SerializedName("Subdivisions")
    public final List<C1867960ybH> LJI;

    @SerializedName("Town")
    public final C1867960ybH LJII;

    @SerializedName("Version")
    public final String LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1867950ybG)) {
            return false;
        }
        C1867950ybG c1867950ybG = (C1867950ybG) obj;
        return Intrinsics.areEqual(this.LIZ, c1867950ybG.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1867950ybG.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1867950ybG.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1867950ybG.LIZLLL) && Intrinsics.areEqual(this.LJ, c1867950ybG.LJ) && Intrinsics.areEqual(this.LJFF, c1867950ybG.LJFF) && Intrinsics.areEqual(this.LJI, c1867950ybG.LJI) && Intrinsics.areEqual(this.LJII, c1867950ybG.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1867950ybG.LJIIIIZZ);
    }

    public final int hashCode() {
        C1867960ybH c1867960ybH = this.LIZ;
        int iHashCode = (c1867960ybH == null ? 0 : c1867960ybH.hashCode()) * 31;
        C1867960ybH c1867960ybH2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1867960ybH2 == null ? 0 : c1867960ybH2.hashCode())) * 31;
        C1867960ybH c1867960ybH3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c1867960ybH3 == null ? 0 : c1867960ybH3.hashCode())) * 31;
        C1867960ybH c1867960ybH4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c1867960ybH4 == null ? 0 : c1867960ybH4.hashCode())) * 31;
        C958560awV c958560awV = this.LJ;
        int iHashCode5 = (iHashCode4 + (c958560awV == null ? 0 : c958560awV.hashCode())) * 31;
        C1868000ybL c1868000ybL = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c1868000ybL == null ? 0 : c1868000ybL.hashCode())) * 31;
        List<C1867960ybH> list = this.LJI;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        C1867960ybH c1867960ybH5 = this.LJII;
        int iHashCode8 = (iHashCode7 + (c1867960ybH5 == null ? 0 : c1867960ybH5.hashCode())) * 31;
        String str = this.LJIIIIZZ;
        return iHashCode8 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Location(City=");
        sb.append(this.LIZ);
        sb.append(", Continent=");
        sb.append(this.LIZIZ);
        sb.append(", Country=");
        sb.append(this.LIZJ);
        sb.append(", District=");
        sb.append(this.LIZLLL);
        sb.append(", GPS=");
        sb.append(this.LJ);
        sb.append(", Place=");
        sb.append(this.LJFF);
        sb.append(", Subdivisions=");
        sb.append(this.LJI);
        sb.append(", Town=");
        sb.append(this.LJII);
        sb.append(", Version=");
        sb.append((Object) this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1867960ybH LIZ() {
        return this.LIZ;
    }

    public final C1867960ybH LIZIZ() {
        return this.LIZIZ;
    }

    public final C1867960ybH LIZJ() {
        return this.LIZJ;
    }

    public final C1867960ybH LIZLLL() {
        return this.LIZLLL;
    }

    public final C1868000ybL LJ() {
        return this.LJFF;
    }

    public final List<C1867960ybH> LJFF() {
        return this.LJI;
    }

    public final C1867960ybH LJI() {
        return this.LJII;
    }

    public C1867950ybG(C1867960ybH c1867960ybH, C1867960ybH c1867960ybH2, C1867960ybH c1867960ybH3, C1867960ybH c1867960ybH4, C958560awV c958560awV, C1868000ybL c1868000ybL, List<C1867960ybH> list, C1867960ybH c1867960ybH5, String str) {
        this.LIZ = c1867960ybH;
        this.LIZIZ = c1867960ybH2;
        this.LIZJ = c1867960ybH3;
        this.LIZLLL = c1867960ybH4;
        this.LJ = c958560awV;
        this.LJFF = c1868000ybL;
        this.LJI = list;
        this.LJII = c1867960ybH5;
        this.LJIIIIZZ = str;
    }
}
