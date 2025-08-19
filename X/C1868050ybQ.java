package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ybQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1868050ybQ {

    @SerializedName("address")
    public final String LIZ;

    @SerializedName("area")
    public final String LIZIZ;

    @SerializedName("aweme_id")
    public final String LIZJ;

    @SerializedName("distance")
    public final Integer LIZLLL;

    @SerializedName("id")
    public final String LJ;

    @SerializedName("location")
    public final String LJFF;

    @SerializedName("name")
    public final String LJI;

    @SerializedName("sid")
    public final String LJII;

    @SerializedName("typecode")
    public final String LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1868050ybQ)) {
            return false;
        }
        C1868050ybQ c1868050ybQ = (C1868050ybQ) obj;
        return Intrinsics.areEqual(this.LIZ, c1868050ybQ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1868050ybQ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1868050ybQ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1868050ybQ.LIZLLL) && Intrinsics.areEqual(this.LJ, c1868050ybQ.LJ) && Intrinsics.areEqual(this.LJFF, c1868050ybQ.LJFF) && Intrinsics.areEqual(this.LJI, c1868050ybQ.LJI) && Intrinsics.areEqual(this.LJII, c1868050ybQ.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1868050ybQ.LJIIIIZZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIIIIZZ;
        return iHashCode8 + (str8 != null ? str8.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Aoi(address=");
        sb.append((Object) this.LIZ);
        sb.append(", area=");
        sb.append((Object) this.LIZIZ);
        sb.append(", aweme_id=");
        sb.append((Object) this.LIZJ);
        sb.append(", distance=");
        sb.append(this.LIZLLL);
        sb.append(", id=");
        sb.append((Object) this.LJ);
        sb.append(", location=");
        sb.append((Object) this.LJFF);
        sb.append(", name=");
        sb.append((Object) this.LJI);
        sb.append(", sid=");
        sb.append((Object) this.LJII);
        sb.append(", typecode=");
        sb.append((Object) this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final Integer LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LJ;
    }

    public final String LJFF() {
        return this.LJFF;
    }

    public final String LJI() {
        return this.LJI;
    }

    public final String LJII() {
        return this.LJII;
    }

    public final String LJIIIIZZ() {
        return this.LJIIIIZZ;
    }

    public C1868050ybQ(String str, String str2, String str3, Integer num, String str4, String str5, String str6, String str7, String str8) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = num;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = str6;
        this.LJII = str7;
        this.LJIIIIZZ = str8;
    }
}
