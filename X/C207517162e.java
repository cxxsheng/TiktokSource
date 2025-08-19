package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.162e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207517162e {

    @SerializedName("poi_name")
    public final String LIZ;

    @SerializedName("navi_first")
    public final Integer LIZIZ;

    @SerializedName("navi_info")
    public final String LIZJ;

    @SerializedName("show_navi")
    public final String LIZLLL;

    @SerializedName("poi_latitude")
    public final Double LJ;

    @SerializedName("poi_longitude")
    public final Double LJFF;

    @SerializedName("poi_latitude_gcj02")
    public final Double LJI;

    @SerializedName("poi_longitude_gcj02")
    public final Double LJII;

    @SerializedName("poi_address")
    public final C960700azx LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C207517162e)) {
            return false;
        }
        C207517162e c207517162e = (C207517162e) obj;
        return Intrinsics.areEqual(this.LIZ, c207517162e.LIZ) && Intrinsics.areEqual(this.LIZIZ, c207517162e.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c207517162e.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c207517162e.LIZLLL) && Intrinsics.areEqual((Object) this.LJ, (Object) c207517162e.LJ) && Intrinsics.areEqual((Object) this.LJFF, (Object) c207517162e.LJFF) && Intrinsics.areEqual((Object) this.LJI, (Object) c207517162e.LJI) && Intrinsics.areEqual((Object) this.LJII, (Object) c207517162e.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c207517162e.LJIIIIZZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Double d = this.LJ;
        int iHashCode5 = (iHashCode4 + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.LJI;
        int iHashCode7 = (iHashCode6 + (d3 == null ? 0 : d3.hashCode())) * 31;
        Double d4 = this.LJII;
        int iHashCode8 = (iHashCode7 + (d4 == null ? 0 : d4.hashCode())) * 31;
        C960700azx c960700azx = this.LJIIIIZZ;
        return iHashCode8 + (c960700azx != null ? c960700azx.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AddressIntro(poiName=");
        sb.append(this.LIZ);
        sb.append(", naviFirst=");
        sb.append(this.LIZIZ);
        sb.append(", naviInfo=");
        sb.append(this.LIZJ);
        sb.append(", showNavi=");
        sb.append(this.LIZLLL);
        sb.append(", poiLatitude=");
        sb.append(this.LJ);
        sb.append(", poiLongitude=");
        sb.append(this.LJFF);
        sb.append(", poiLatitudeGcj=");
        sb.append(this.LJI);
        sb.append(", poiLongitudeGcj=");
        sb.append(this.LJII);
        sb.append(", poiAddress=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C207517162e() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public C207517162e(String str, Integer num, String str2, String str3, Double d, Double d2, Double d3, Double d4, C960700azx c960700azx) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = d;
        this.LJFF = d2;
        this.LJI = d3;
        this.LJII = d4;
        this.LJIIIIZZ = c960700azx;
    }
}
