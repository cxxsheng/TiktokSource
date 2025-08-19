package X;

import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XQ8, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XQ8 {

    @SerializedName("entry_id")
    public final String LIZ;

    @SerializedName("version")
    public final long LIZIZ;

    @SerializedName("lottie_url")
    public final String LIZJ;

    @SerializedName("start_time")
    public final long LIZLLL;

    @SerializedName("end_time")
    public final long LJ;

    @SerializedName("schema")
    public final String LJFF;

    @SerializedName("need_login")
    public final boolean LJI;

    @SerializedName("business_id")
    public final String LJII;

    @SerializedName("necessary_open_sidebar")
    public final boolean LJIIIIZZ;

    @SerializedName("business_extra_data")
    public final Map<String, Object> LJIIIZ;

    @SerializedName("enter_from")
    public final String LJIIJ;

    @SerializedName("lottie_type")
    public final int LJIIJJI;

    @SerializedName("image_url")
    public final String LJIIL;

    @SerializedName("light_theme_image_url")
    public final String LJIILIIL;

    @SerializedName("lottie_duration")
    public final long LJIILJJIL;

    @SerializedName("show_duration")
    public final long LJIILL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0XQ8)) {
            return false;
        }
        C0XQ8 c0xq8 = (C0XQ8) obj;
        return Intrinsics.areEqual(this.LIZ, c0xq8.LIZ) && this.LIZIZ == c0xq8.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0xq8.LIZJ) && this.LIZLLL == c0xq8.LIZLLL && this.LJ == c0xq8.LJ && Intrinsics.areEqual(this.LJFF, c0xq8.LJFF) && this.LJI == c0xq8.LJI && Intrinsics.areEqual(this.LJII, c0xq8.LJII) && this.LJIIIIZZ == c0xq8.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c0xq8.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c0xq8.LJIIJ) && this.LJIIJJI == c0xq8.LJIIJJI && Intrinsics.areEqual(this.LJIIL, c0xq8.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c0xq8.LJIILIIL) && this.LJIILJJIL == c0xq8.LJIILJJIL && this.LJIILL == c0xq8.LJIILL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZIZ;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = str2 == null ? 0 : str2.hashCode();
        long j2 = this.LIZLLL;
        int i2 = (((i + iHashCode2) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LJ;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        String str3 = this.LJFF;
        int iHashCode3 = (((i3 + (str3 == null ? 0 : str3.hashCode())) * 31) + (this.LJI ? 1231 : 1237)) * 31;
        String str4 = this.LJII;
        int iHashCode4 = (((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31;
        Map<String, Object> map = this.LJIIIZ;
        int iHashCode5 = (((((iHashCode4 + (map == null ? 0 : map.hashCode())) * 31) + this.LJIIJ.hashCode()) * 31) + this.LJIIJJI) * 31;
        String str5 = this.LJIIL;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIILIIL;
        int iHashCode7 = str6 != null ? str6.hashCode() : 0;
        long j4 = this.LJIILJJIL;
        int i4 = (((iHashCode6 + iHashCode7) * 31) + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.LJIILL;
        return i4 + ((int) (j5 ^ (j5 >>> 32)));
    }

    public final String toString() {
        return "EntryLottieConfig(entryId=" + this.LIZ + ", version=" + this.LIZIZ + ", lottieUrl=" + this.LIZJ + ", startTime=" + this.LIZLLL + ", endTime=" + this.LJ + ", schema=" + this.LJFF + ", needLogin=" + this.LJI + ", businessId=" + this.LJII + ", necessaryOpenSidebar=" + this.LJIIIIZZ + ", businessExtraData=" + this.LJIIIZ + ", enterFrom=" + this.LJIIJ + ", lottieType=" + this.LJIIJJI + ", imageUrl=" + this.LJIIL + ", lightImageUrl=" + this.LJIILIIL + ", lottieDuration=" + this.LJIILJJIL + ", showDuration=" + this.LJIILL + ')';
    }

    public final Map<String, Object> LIZ() {
        return this.LJIIIZ;
    }

    public final String LIZIZ() {
        return this.LJII;
    }

    public final long LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LJIIJ;
    }

    public final String LJ() {
        return this.LJIIL;
    }

    public final String LJFF() {
        return this.LJIILIIL;
    }

    public final long LJI() {
        return this.LJIILJJIL;
    }

    public final int LJII() {
        return this.LJIIJJI;
    }

    public final String LJIIIIZZ() {
        return this.LIZJ;
    }

    public final boolean LJIIIZ() {
        return this.LJIIIIZZ;
    }

    public final boolean LJIIJ() {
        return this.LJI;
    }

    public final String LJIIJJI() {
        return this.LJFF;
    }

    public final long LJIIL() {
        return this.LJIILL;
    }

    public final long LJIILIIL() {
        return this.LIZLLL;
    }

    public final long LJIILJJIL() {
        return this.LIZIZ;
    }

    public C0XQ8() {
        this(null, 0L, "", 0L, 0L, null, false, null, false, null, "", 0, null, null, -1L, -1L);
    }

    public C0XQ8(String str, long j, String str2, long j2, long j3, String str3, boolean z, String str4, boolean z2, Map<String, ? extends Object> map, String enterFrom, int i, String str5, String str6, long j4, long j5) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = str2;
        this.LIZLLL = j2;
        this.LJ = j3;
        this.LJFF = str3;
        this.LJI = z;
        this.LJII = str4;
        this.LJIIIIZZ = z2;
        this.LJIIIZ = map;
        this.LJIIJ = enterFrom;
        this.LJIIJJI = i;
        this.LJIIL = str5;
        this.LJIILIIL = str6;
        this.LJIILJJIL = j4;
        this.LJIILL = j5;
    }
}
