package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VJ5, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VJ5 {

    @SerializedName("theme_id")
    public final String LIZ;

    @SerializedName("guide_conf")
    public final C0VDA LIZIZ;

    @SerializedName("intercept_conf")
    public final C0VDA LIZJ;

    @SerializedName("guide_show_frequency")
    public final int LIZLLL;

    @SerializedName("intercept_theme_show_frequency")
    public final int LJ;

    @SerializedName("max_count_limit")
    public final int LJFF;

    @SerializedName("start_time")
    public final long LJI;

    @SerializedName("end_time")
    public final long LJII;

    @SerializedName("half_screen_res")
    public final C0VJ4 LJIIIIZZ;

    @SerializedName("full_screen_res")
    public final C0VJ3 LJIIIZ;

    @SerializedName("disable_if_no_check")
    public final boolean LJIIJ;

    @SerializedName("redirect_url_after_login")
    public final String LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0VJ5)) {
            return false;
        }
        C0VJ5 c0vj5 = (C0VJ5) obj;
        return Intrinsics.areEqual(this.LIZ, c0vj5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0vj5.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0vj5.LIZJ) && this.LIZLLL == c0vj5.LIZLLL && this.LJ == c0vj5.LJ && this.LJFF == c0vj5.LJFF && this.LJI == c0vj5.LJI && this.LJII == c0vj5.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c0vj5.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c0vj5.LJIIIZ) && this.LJIIJ == c0vj5.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, c0vj5.LJIIJJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C0VDA c0vda = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c0vda == null ? 0 : c0vda.hashCode())) * 31;
        C0VDA c0vda2 = this.LIZJ;
        int iHashCode3 = (((((((iHashCode2 + (c0vda2 == null ? 0 : c0vda2.hashCode())) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF) * 31;
        long j = this.LJI;
        int i = (iHashCode3 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJII;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        C0VJ4 c0vj4 = this.LJIIIIZZ;
        int iHashCode4 = (i2 + (c0vj4 == null ? 0 : c0vj4.hashCode())) * 31;
        C0VJ3 c0vj3 = this.LJIIIZ;
        int iHashCode5 = (((iHashCode4 + (c0vj3 == null ? 0 : c0vj3.hashCode())) * 31) + (this.LJIIJ ? 1231 : 1237)) * 31;
        String str2 = this.LJIIJJI;
        return iHashCode5 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return "SingleThemeConfig(themeId=" + this.LIZ + ", guideDataConfig=" + this.LIZIZ + ", interceptDataConfig=" + this.LIZJ + ", guideShowFrequency=" + this.LIZLLL + ", interceptThemeShowFrequency=" + this.LJ + ", maxCountLimit=" + this.LJFF + ", startTime=" + this.LJI + ", endTime=" + this.LJII + ", halfScreenRes=" + this.LJIIIIZZ + ", fullScreenRes=" + this.LJIIIZ + ", disableWithoutCheck=" + this.LJIIJ + ", redirectUrlAfterLogin=" + this.LJIIJJI + ')';
    }

    public final boolean LIZ() {
        return this.LJIIJ;
    }

    public final long LIZIZ() {
        return this.LJII;
    }

    public final C0VJ3 LIZJ() {
        return this.LJIIIZ;
    }

    public final C0VDA LIZLLL() {
        return this.LIZIZ;
    }

    public final C0VJ4 LJ() {
        return this.LJIIIIZZ;
    }

    public final C0VDA LJFF() {
        return this.LIZJ;
    }

    public final int LJI() {
        return this.LJ;
    }

    public final int LJII() {
        return this.LJFF;
    }

    public final String LJIIIIZZ() {
        return this.LJIIJJI;
    }

    public final long LJIIIZ() {
        return this.LJI;
    }

    public final String LJIIJ() {
        return this.LIZ;
    }

    public C0VJ5() {
        this("", null, null, 3, UserPublishActiveness.INVALID_VALUE, 0, 0L, 0L, null, null, false, null);
    }

    public C0VJ5(String str, C0VDA c0vda, C0VDA c0vda2, int i, int i2, int i3, long j, long j2, C0VJ4 c0vj4, C0VJ3 c0vj3, boolean z, String str2) {
        this.LIZ = str;
        this.LIZIZ = c0vda;
        this.LIZJ = c0vda2;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = i3;
        this.LJI = j;
        this.LJII = j2;
        this.LJIIIIZZ = c0vj4;
        this.LJIIIZ = c0vj3;
        this.LJIIJ = z;
        this.LJIIJJI = str2;
    }
}
