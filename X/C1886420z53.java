package X;

import com.google.gson.annotations.SerializedName;
import java.util.HashSet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0z53, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1886420z53 {

    @SerializedName("bucket_name")
    public final String LIZ;

    @SerializedName("service_id")
    public final String LIZIZ;

    @SerializedName("origin_tmpl_name")
    public final String LIZJ;

    @SerializedName("tmpl_name")
    public final String LIZLLL;

    @SerializedName("img_encode")
    public final String LJ;

    @SerializedName("biz_tag")
    public final String LJFF;

    @SerializedName("biz_tag#starts_with")
    public final String LJI;

    @SerializedName("biz_tag#contains")
    public final String LJII;

    @SerializedName("biz_tag#list")
    public final HashSet<String> LJIIIIZZ;

    @SerializedName("scene_tag")
    public final String LJIIIZ;

    @SerializedName("scene_tag#starts_with")
    public final String LJIIJ;

    @SerializedName("scene_tag#contains")
    public final String LJIIJJI;

    @SerializedName("scene_tag#list")
    public final HashSet<String> LJIIL;

    @SerializedName("img_encode#list")
    public final HashSet<String> LJIILIIL;

    @SerializedName("quality")
    public final List<C027Q> LJIILJJIL;

    @SerializedName("resize_width")
    public final List<C027Q> LJIILL;

    @SerializedName("resize_height")
    public final List<C027Q> LJIILLIIL;

    @SerializedName("pixel_size")
    public final List<C027Q> LJIIZILJ;

    @SerializedName("has_query")
    public final C2082807z5 LJIJ;

    @SerializedName("is_exclude")
    public final Boolean LJIJI;

    @SerializedName("contains")
    public final String LJIJJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1886420z53)) {
            return false;
        }
        C1886420z53 c1886420z53 = (C1886420z53) obj;
        return Intrinsics.areEqual(this.LIZ, c1886420z53.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1886420z53.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1886420z53.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1886420z53.LIZLLL) && Intrinsics.areEqual(this.LJ, c1886420z53.LJ) && Intrinsics.areEqual(this.LJFF, c1886420z53.LJFF) && Intrinsics.areEqual(this.LJI, c1886420z53.LJI) && Intrinsics.areEqual(this.LJII, c1886420z53.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1886420z53.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1886420z53.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1886420z53.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1886420z53.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1886420z53.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1886420z53.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c1886420z53.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c1886420z53.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c1886420z53.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c1886420z53.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c1886420z53.LJIJ) && Intrinsics.areEqual(this.LJIJI, c1886420z53.LJIJI) && Intrinsics.areEqual(this.LJIJJ, c1886420z53.LJIJJ);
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
        HashSet<String> hashSet = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (hashSet == null ? 0 : hashSet.hashCode())) * 31;
        String str9 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        HashSet<String> hashSet2 = this.LJIIL;
        int iHashCode13 = (iHashCode12 + (hashSet2 == null ? 0 : hashSet2.hashCode())) * 31;
        HashSet<String> hashSet3 = this.LJIILIIL;
        int iHashCode14 = (iHashCode13 + (hashSet3 == null ? 0 : hashSet3.hashCode())) * 31;
        List<C027Q> list = this.LJIILJJIL;
        int iHashCode15 = (iHashCode14 + (list == null ? 0 : list.hashCode())) * 31;
        List<C027Q> list2 = this.LJIILL;
        int iHashCode16 = (iHashCode15 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<C027Q> list3 = this.LJIILLIIL;
        int iHashCode17 = (iHashCode16 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<C027Q> list4 = this.LJIIZILJ;
        int iHashCode18 = (iHashCode17 + (list4 == null ? 0 : list4.hashCode())) * 31;
        C2082807z5 c2082807z5 = this.LJIJ;
        int iHashCode19 = (iHashCode18 + (c2082807z5 == null ? 0 : c2082807z5.hashCode())) * 31;
        Boolean bool = this.LJIJI;
        int iHashCode20 = (iHashCode19 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str12 = this.LJIJJ;
        return iHashCode20 + (str12 != null ? str12.hashCode() : 0);
    }

    public final String toString() {
        return "ECImageUrlMatcher(bucketName=" + this.LIZ + ", serviceId=" + this.LIZIZ + ", originTmplName=" + this.LIZJ + ", tmplName=" + this.LIZLLL + ", imgEncode=" + this.LJ + ", bizTag=" + this.LJFF + ", bizTagStartsWith=" + this.LJI + ", bizTagContains=" + this.LJII + ", bizTags=" + this.LJIIIIZZ + ", sceneTag=" + this.LJIIIZ + ", sceneTagStartsWith=" + this.LJIIJ + ", sceneTagContains=" + this.LJIIJJI + ", sceneTags=" + this.LJIIL + ", imgEncodes=" + this.LJIILIIL + ", quality=" + this.LJIILJJIL + ", resizeWidth=" + this.LJIILL + ", resizeHeight=" + this.LJIILLIIL + ", pixelSize=" + this.LJIIZILJ + ", hasQuery=" + this.LJIJ + ", isExclude=" + this.LJIJI + ", contains=" + this.LJIJJ + ')';
    }

    public C1886420z53() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x012f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(X.C1886380z4z r6, X.InterfaceC1886640z5P r7) {
        /*
            Method dump skipped, instructions count: 507
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1886420z53.LIZ(X.0z4z, X.0z5P):boolean");
    }

    public C1886420z53(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, HashSet<String> hashSet, String str9, String str10, String str11, HashSet<String> hashSet2, HashSet<String> hashSet3, List<C027Q> list, List<C027Q> list2, List<C027Q> list3, List<C027Q> list4, C2082807z5 c2082807z5, Boolean bool, String str12) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = str7;
        this.LJII = str8;
        this.LJIIIIZZ = hashSet;
        this.LJIIIZ = str9;
        this.LJIIJ = str10;
        this.LJIIJJI = str11;
        this.LJIIL = hashSet2;
        this.LJIILIIL = hashSet3;
        this.LJIILJJIL = list;
        this.LJIILL = list2;
        this.LJIILLIIL = list3;
        this.LJIIZILJ = list4;
        this.LJIJ = c2082807z5;
        this.LJIJI = bool;
        this.LJIJJ = str12;
    }
}
