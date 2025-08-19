package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FQy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2310931FQy {

    @SerializedName("token")
    public final String LIZ;

    @SerializedName("popup_id")
    public final String LIZIZ;

    @SerializedName("show_page")
    public final List<Integer> LIZJ;

    @SerializedName("show_tab")
    public final List<Integer> LIZLLL;

    @SerializedName("stop_video")
    public final boolean LJ;

    @SerializedName("rounds_conf")
    public final List<Object> LJFF;

    @SerializedName("use_native")
    public final boolean LJI;

    @SerializedName("is_spring")
    public final boolean LJII;

    @SerializedName("background_image_url")
    public final String LJIIIIZZ;

    @SerializedName("target_url")
    public final String LJIIIZ;

    @SerializedName("mask")
    public final String LJIIJ;

    @SerializedName("primary_btn")
    public final C1FR1 LJIIJJI;

    @SerializedName("do_not_disturb_btn")
    public final C1FR1 LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2310931FQy)) {
            return false;
        }
        C2310931FQy c2310931FQy = (C2310931FQy) obj;
        return Intrinsics.areEqual(this.LIZ, c2310931FQy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2310931FQy.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2310931FQy.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2310931FQy.LIZLLL) && this.LJ == c2310931FQy.LJ && Intrinsics.areEqual(this.LJFF, c2310931FQy.LJFF) && this.LJI == c2310931FQy.LJI && this.LJII == c2310931FQy.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c2310931FQy.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c2310931FQy.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c2310931FQy.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c2310931FQy.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c2310931FQy.LJIIL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<Integer> list = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<Integer> list2 = this.LIZLLL;
        int iHashCode4 = (((iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        List<Object> list3 = this.LJFF;
        int iHashCode5 = (((((iHashCode4 + (list3 == null ? 0 : list3.hashCode())) * 31) + (this.LJI ? 1231 : 1237)) * 31) + (this.LJII ? 1231 : 1237)) * 31;
        String str3 = this.LJIIIIZZ;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJIIIZ;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIIJ;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        C1FR1 c1fr1 = this.LJIIJJI;
        int iHashCode9 = (iHashCode8 + (c1fr1 == null ? 0 : c1fr1.hashCode())) * 31;
        C1FR1 c1fr12 = this.LJIIL;
        return iHashCode9 + (c1fr12 != null ? c1fr12.hashCode() : 0);
    }

    public final String toString() {
        return "GlobalActPopup(token=" + this.LIZ + ", popupId=" + this.LIZIZ + ", showPage=" + this.LIZJ + ", showTab=" + this.LIZLLL + ", stopVideo=" + this.LJ + ", roundsConf=" + this.LJFF + ", useNative=" + this.LJI + ", isSpring=" + this.LJII + ", backgroundImageUrl=" + this.LJIIIIZZ + ", targetUrl=" + this.LJIIIZ + ", mask=" + this.LJIIJ + ", primaryBtn=" + this.LJIIJJI + ", dndBtn=" + this.LJIIL + ')';
    }

    public final String LIZ() {
        return this.LJIIIIZZ;
    }

    public final C1FR1 LIZIZ() {
        return this.LJIIL;
    }

    public final String LIZJ() {
        return this.LJIIJ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final C1FR1 LJ() {
        return this.LJIIJJI;
    }

    public final List<Integer> LJFF() {
        return this.LIZJ;
    }

    public final List<Integer> LJI() {
        return this.LIZLLL;
    }

    public final boolean LJII() {
        return this.LJ;
    }

    public final String LJIIIIZZ() {
        return this.LJIIIZ;
    }

    public final String LJIIIZ() {
        return this.LIZ;
    }

    public final boolean LJIIJ() {
        return this.LJI;
    }

    public final boolean LJIIJJI() {
        return this.LJII;
    }

    public C2310931FQy() {
        this("", "", null, null, true, null, false, false, "", "", "", null, null);
    }

    public C2310931FQy(String str, String str2, List<Integer> list, List<Integer> list2, boolean z, List<Object> list3, boolean z2, boolean z3, String str3, String str4, String str5, C1FR1 c1fr1, C1FR1 c1fr12) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = list;
        this.LIZLLL = list2;
        this.LJ = z;
        this.LJFF = list3;
        this.LJI = z2;
        this.LJII = z3;
        this.LJIIIIZZ = str3;
        this.LJIIIZ = str4;
        this.LJIIJ = str5;
        this.LJIIJJI = c1fr1;
        this.LJIIL = c1fr12;
    }
}
