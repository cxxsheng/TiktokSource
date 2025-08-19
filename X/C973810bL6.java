package X;

import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bL6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C973810bL6 {

    @SerializedName("id")
    public final String LIZ;

    @SerializedName("pageId")
    public final String LIZIZ;

    @SerializedName("pageKey")
    public final String LIZJ;

    @SerializedName("version")
    public final String LIZLLL;

    @SerializedName("createdTime")
    public final String LJ;

    @SerializedName("name")
    public final String LJFF;

    @SerializedName("updateTime")
    public final String LJI;

    @SerializedName("sessionId")
    public final String LJII;

    @SerializedName("sessionType")
    public final String LJIIIIZZ;

    @SerializedName("globalTrackParams")
    public final Map<String, String> LJIIIZ;

    @SerializedName("data")
    public Map<String, Object> LJIIJ;

    @SerializedName("debugInfo")
    public final Map<String, Object> LJIIJJI;

    @SerializedName("_ditoId")
    public final String LJIIL;

    @SerializedName("_ditoPageId")
    public final String LJIILIIL;

    @SerializedName("_ditoPageKey")
    public final String LJIILJJIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C973810bL6)) {
            return false;
        }
        C973810bL6 c973810bL6 = (C973810bL6) obj;
        return Intrinsics.areEqual(this.LIZ, c973810bL6.LIZ) && Intrinsics.areEqual(this.LIZIZ, c973810bL6.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c973810bL6.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c973810bL6.LIZLLL) && Intrinsics.areEqual(this.LJ, c973810bL6.LJ) && Intrinsics.areEqual(this.LJFF, c973810bL6.LJFF) && Intrinsics.areEqual(this.LJI, c973810bL6.LJI) && Intrinsics.areEqual(this.LJII, c973810bL6.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c973810bL6.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c973810bL6.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c973810bL6.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c973810bL6.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c973810bL6.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c973810bL6.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c973810bL6.LJIILJJIL);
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
        Map<String, String> map = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, Object> map2 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, Object> map3 = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (map3 == null ? 0 : map3.hashCode())) * 31;
        String str10 = this.LJIIL;
        int iHashCode13 = (iHashCode12 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.LJIILIIL;
        int iHashCode14 = (iHashCode13 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.LJIILJJIL;
        return iHashCode14 + (str12 != null ? str12.hashCode() : 0);
    }

    public final String toString() {
        return "GrouponPageInfo(id=" + this.LIZ + ", pageId=" + this.LIZIZ + ", pageKey=" + this.LIZJ + ", version=" + this.LIZLLL + ", createdTime=" + this.LJ + ", name=" + this.LJFF + ", updateTime=" + this.LJI + ", sessionId=" + this.LJII + ", sessionType=" + this.LJIIIIZZ + ", globalTrackParams=" + this.LJIIIZ + ", data=" + this.LJIIJ + ", debugInfo=" + this.LJIIJJI + ", ditoId=" + this.LJIIL + ", ditoPageId=" + this.LJIILIIL + ", ditoPageKey=" + this.LJIILJJIL + ')';
    }

    public final String LIZ() {
        return this.LJ;
    }

    public final Map<String, Object> LIZIZ() {
        return this.LJIIJ;
    }

    public final Map<String, Object> LIZJ() {
        return this.LJIIJJI;
    }

    public final String LIZLLL() {
        return this.LJIIL;
    }

    public final String LJ() {
        return this.LJIILIIL;
    }

    public final String LJFF() {
        return this.LJIILJJIL;
    }

    public final Map<String, String> LJI() {
        return this.LJIIIZ;
    }

    public final String LJII() {
        return this.LIZ;
    }

    public final String LJIIIIZZ() {
        return this.LJFF;
    }

    public final String LJIIIZ() {
        return this.LIZIZ;
    }

    public final String LJIIJ() {
        return this.LIZJ;
    }

    public final String LJIIJJI() {
        return this.LJII;
    }

    public final String LJIIL() {
        return this.LJIIIIZZ;
    }

    public final String LJIILIIL() {
        return this.LJI;
    }

    public final String LJIILJJIL() {
        return this.LIZLLL;
    }

    public C973810bL6() {
        this("", "", "", "", "", "", "", UUID.randomUUID().toString(), "", new LinkedHashMap(), null, null, null, null, null);
    }

    public C973810bL6(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Map<String, String> map, Map<String, Object> map2, Map<String, Object> map3, String str10, String str11, String str12) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = str7;
        this.LJII = str8;
        this.LJIIIIZZ = str9;
        this.LJIIIZ = map;
        this.LJIIJ = map2;
        this.LJIIJJI = map3;
        this.LJIIL = str10;
        this.LJIILIIL = str11;
        this.LJIILJJIL = str12;
    }
}
