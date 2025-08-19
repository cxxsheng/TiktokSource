package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bF3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C970060bF3 {

    @SerializedName("type")
    public final String LIZ;

    @SerializedName("background_image_url")
    public final String LIZIZ;

    @SerializedName("title_image_url")
    public final String LIZJ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZLLL;

    @SerializedName("sub_title")
    public final String LJ;

    @SerializedName("mask")
    public final String LJFF;

    @SerializedName("btn_label")
    public final String LJI;

    @SerializedName("rand_time")
    public final long LJII;

    @SerializedName("complete_id")
    public final String LJIIIIZZ;

    @SerializedName("url")
    public final String LJIIIZ;

    @SerializedName("time_range")
    public final C914640Znf[] LJIIJ;

    @SerializedName("primary_btn")
    public final C2554809t1 LJIIJJI;

    @SerializedName("secondary_btn")
    public final C2554809t1 LJIIL;

    @SerializedName("popups_id")
    public final String LJIILIIL;

    @SerializedName("multi_schema")
    public final String LJIILJJIL;

    @SerializedName("show_type")
    public List<String> LJIILL;
    public final int LJIILLIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C970060bF3)) {
            return false;
        }
        C970060bF3 c970060bF3 = (C970060bF3) obj;
        return Intrinsics.areEqual(this.LIZ, c970060bF3.LIZ) && Intrinsics.areEqual(this.LIZIZ, c970060bF3.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c970060bF3.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c970060bF3.LIZLLL) && Intrinsics.areEqual(this.LJ, c970060bF3.LJ) && Intrinsics.areEqual(this.LJFF, c970060bF3.LJFF) && Intrinsics.areEqual(this.LJI, c970060bF3.LJI) && this.LJII == c970060bF3.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c970060bF3.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c970060bF3.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c970060bF3.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c970060bF3.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c970060bF3.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c970060bF3.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c970060bF3.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c970060bF3.LJIILL) && this.LJIILLIIL == c970060bF3.LJIILLIIL;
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
        int iHashCode7 = str7 == null ? 0 : str7.hashCode();
        long j = this.LJII;
        int iHashCode8 = (((((iHashCode6 + iHashCode7) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.LJIIIIZZ.hashCode()) * 31;
        String str8 = this.LJIIIZ;
        int iHashCode9 = (((iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31) + Arrays.hashCode(this.LJIIJ)) * 31;
        C2554809t1 c2554809t1 = this.LJIIJJI;
        int iHashCode10 = (iHashCode9 + (c2554809t1 == null ? 0 : c2554809t1.hashCode())) * 31;
        C2554809t1 c2554809t12 = this.LJIIL;
        int iHashCode11 = (iHashCode10 + (c2554809t12 == null ? 0 : c2554809t12.hashCode())) * 31;
        String str9 = this.LJIILIIL;
        int iHashCode12 = (iHashCode11 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.LJIILJJIL;
        return ((((iHashCode12 + (str10 != null ? str10.hashCode() : 0)) * 31) + this.LJIILL.hashCode()) * 31) + this.LJIILLIIL;
    }

    public final String toString() {
        return "KproPopupSetting(type=" + this.LIZ + ", backGroundImageUrl=" + this.LIZIZ + ", title_image_url=" + this.LIZJ + ", title=" + this.LIZLLL + ", sub_title=" + this.LJ + ", mask=" + this.LJFF + ", btn_label=" + this.LJI + ", rand_time=" + this.LJII + ", complete_id=" + this.LJIIIIZZ + ", url=" + this.LJIIIZ + ", time_range=" + Arrays.toString(this.LJIIJ) + ", primaryBtn=" + this.LJIIJJI + ", secondaryBtn=" + this.LJIIL + ", popups_id=" + this.LJIILIIL + ", multiSchema=" + this.LJIILJJIL + ", showType=" + this.LJIILL + ", popupType=" + this.LJIILLIIL + ')';
    }

    public C970060bF3(String str, String str2, String str3, String str4, String str5, String str6, String str7, long j, String complete_id, String str8, C914640Znf[] time_range, C2554809t1 c2554809t1, C2554809t1 c2554809t12, String str9, String str10, List<String> showType, int i) {
        Intrinsics.checkNotNullParameter(complete_id, "complete_id");
        Intrinsics.checkNotNullParameter(time_range, "time_range");
        Intrinsics.checkNotNullParameter(showType, "showType");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = str7;
        this.LJII = j;
        this.LJIIIIZZ = complete_id;
        this.LJIIIZ = str8;
        this.LJIIJ = time_range;
        this.LJIIJJI = c2554809t1;
        this.LJIIL = c2554809t12;
        this.LJIILIIL = str9;
        this.LJIILJJIL = str10;
        this.LJIILL = showType;
        this.LJIILLIIL = i;
    }
}
