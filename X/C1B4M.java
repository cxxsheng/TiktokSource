package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B4M, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B4M {

    @SerializedName("card_type")
    public final String LIZ;

    @SerializedName("conf_id")
    public final String LIZIZ;

    @SerializedName("conf_source")
    public final String LIZJ;

    @SerializedName("cover")
    public final UrlModel LIZLLL;

    @SerializedName("small_card_cover")
    public final C1B4N LJ;

    @SerializedName("desc")
    public final String LJFF;

    @SerializedName("start_time")
    public final long LJI;

    @SerializedName("end_time")
    public final long LJII;

    @SerializedName("landing_schema")
    public final String LJIIIIZZ;

    @SerializedName("show_strategy")
    public final int LJIIIZ;

    @SerializedName("show_activity_tags")
    public final int LJIIJ;

    @SerializedName("spot_key")
    public final String LJIIJJI;

    @SerializedName("video_source")
    public final String LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1B4M)) {
            return false;
        }
        C1B4M c1b4m = (C1B4M) obj;
        return Intrinsics.areEqual(this.LIZ, c1b4m.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1b4m.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1b4m.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1b4m.LIZLLL) && Intrinsics.areEqual(this.LJ, c1b4m.LJ) && Intrinsics.areEqual(this.LJFF, c1b4m.LJFF) && this.LJI == c1b4m.LJI && this.LJII == c1b4m.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c1b4m.LJIIIIZZ) && this.LJIIIZ == c1b4m.LJIIIZ && this.LJIIJ == c1b4m.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, c1b4m.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1b4m.LJIIL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        UrlModel urlModel = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        C1B4N c1b4n = this.LJ;
        int iHashCode5 = (iHashCode4 + (c1b4n == null ? 0 : c1b4n.hashCode())) * 31;
        String str4 = this.LJFF;
        int iHashCode6 = str4 == null ? 0 : str4.hashCode();
        long j = this.LJI;
        int i = (((iHashCode5 + iHashCode6) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJII;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str5 = this.LJIIIIZZ;
        int iHashCode7 = (((((i2 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.LJIIIZ) * 31) + this.LJIIJ) * 31;
        String str6 = this.LJIIJJI;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIL;
        return iHashCode8 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        return "MLBannerCardBean(cardType=" + this.LIZ + ", configId=" + this.LIZIZ + ", configSource=" + this.LIZJ + ", cover=" + this.LIZLLL + ", smallCover=" + this.LJ + ", desc=" + this.LJFF + ", startTime=" + this.LJI + ", endTime=" + this.LJII + ", landingSchema=" + this.LJIIIIZZ + ", showStrategy=" + this.LJIIIZ + ", showActivityTags=" + this.LJIIJ + ", spotKey=" + this.LJIIJJI + ", videoSource=" + this.LJIIL + ')';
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

    public final UrlModel LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LJFF;
    }

    public final long LJFF() {
        return this.LJII;
    }

    public final String LJI() {
        return this.LJIIIIZZ;
    }

    public final int LJII() {
        return this.LJIIJ;
    }

    public final int LJIIIIZZ() {
        return this.LJIIIZ;
    }

    public final C1B4N LJIIIZ() {
        return this.LJ;
    }

    public final String LJIIJ() {
        return this.LJIIJJI;
    }

    public final long LJIIJJI() {
        return this.LJI;
    }

    public final String LJIIL() {
        return this.LJIIL;
    }

    public C1B4M(String str, String str2, String str3, UrlModel urlModel, C1B4N c1b4n, String str4, long j, long j2, String str5, int i, int i2, String str6, String str7) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = urlModel;
        this.LJ = c1b4n;
        this.LJFF = str4;
        this.LJI = j;
        this.LJII = j2;
        this.LJIIIIZZ = str5;
        this.LJIIIZ = i;
        this.LJIIJ = i2;
        this.LJIIJJI = str6;
        this.LJIIL = str7;
    }
}
