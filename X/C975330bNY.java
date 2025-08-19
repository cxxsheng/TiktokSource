package X;

import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bNY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C975330bNY {

    @SerializedName("id")
    public final String LIZ;

    @SerializedName("pageId")
    public final String LIZIZ;

    @SerializedName("instanceId")
    public final String LIZJ;

    @SerializedName("pageKey")
    public final String LIZLLL;

    @SerializedName("version")
    public final String LJ;

    @SerializedName("createdTime")
    public final String LJFF;

    @SerializedName("name")
    public final String LJI;

    @SerializedName("updateTime")
    public final String LJII;

    @SerializedName("sessionId")
    public final String LJIIIIZZ;

    @SerializedName("sessionType")
    public String LJIIIZ;

    @SerializedName("trackParams")
    public final Map<String, Object> LJIIJ;

    @SerializedName("globalTrackParams")
    public final Map<String, String> LJIIJJI;

    @SerializedName("data")
    public Map<String, Object> LJIIL;

    @SerializedName("pageControlInfo")
    public C975400bNf LJIILIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C975330bNY)) {
            return false;
        }
        C975330bNY c975330bNY = (C975330bNY) obj;
        return Intrinsics.areEqual(this.LIZ, c975330bNY.LIZ) && Intrinsics.areEqual(this.LIZIZ, c975330bNY.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c975330bNY.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c975330bNY.LIZLLL) && Intrinsics.areEqual(this.LJ, c975330bNY.LJ) && Intrinsics.areEqual(this.LJFF, c975330bNY.LJFF) && Intrinsics.areEqual(this.LJI, c975330bNY.LJI) && Intrinsics.areEqual(this.LJII, c975330bNY.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c975330bNY.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c975330bNY.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c975330bNY.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c975330bNY.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c975330bNY.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c975330bNY.LJIILIIL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        Map<String, Object> map = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, String> map2 = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, Object> map3 = this.LJIIL;
        int iHashCode13 = (iHashCode12 + (map3 == null ? 0 : map3.hashCode())) * 31;
        C975400bNf c975400bNf = this.LJIILIIL;
        return iHashCode13 + (c975400bNf != null ? c975400bNf.hashCode() : 0);
    }

    public final String toString() {
        return "GuessLikePageInfo(id=" + this.LIZ + ", pageId=" + this.LIZIZ + ", instanceId=" + this.LIZJ + ", pageKey=" + this.LIZLLL + ", version=" + this.LJ + ", createdTime=" + this.LJFF + ", name=" + this.LJI + ", updateTime=" + this.LJII + ", sessionId=" + this.LJIIIIZZ + ", sessionType=" + this.LJIIIZ + ", trackParams=" + this.LJIIJ + ", globalTrackParams=" + this.LJIIJJI + ", data=" + this.LJIIL + ", pageControlInfo=" + this.LJIILIIL + ')';
    }

    public final String LIZ() {
        return this.LJFF;
    }

    public final Map<String, Object> LIZIZ() {
        return this.LJIIL;
    }

    public final Map<String, String> LIZJ() {
        return this.LJIIJJI;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LJI;
    }

    public final C975400bNf LJFF() {
        return this.LJIILIIL;
    }

    public final String LJI() {
        return this.LIZIZ;
    }

    public final String LJII() {
        return this.LIZLLL;
    }

    public final String LJIIIIZZ() {
        return this.LJIIIIZZ;
    }

    public final String LJIIIZ() {
        return this.LJIIIZ;
    }

    public final Map<String, Object> LJIIJ() {
        return this.LJIIJ;
    }

    public final String LJIIJJI() {
        return this.LJII;
    }

    public final String LJIIL() {
        return this.LJ;
    }

    public final void LJIILIIL() {
        this.LJIIIZ = "cache";
    }

    public C975330bNY() {
        this("", "", "", "", "", "", "", "", UUID.randomUUID().toString(), "", null, new LinkedHashMap(), null, null);
    }

    public C975330bNY(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, Map<String, Object> map, Map<String, String> map2, Map<String, Object> map3, C975400bNf c975400bNf) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = str7;
        this.LJII = str8;
        this.LJIIIIZZ = str9;
        this.LJIIIZ = str10;
        this.LJIIJ = map;
        this.LJIIJJI = map2;
        this.LJIIL = map3;
        this.LJIILIIL = c975400bNf;
    }
}
