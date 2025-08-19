package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.13PH, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13PH {

    @SerializedName("ladder_selection_predict_type")
    public final int LIZ;

    @SerializedName("max_reserved_duration_ms")
    public final long LIZIZ;

    @SerializedName("safe_cache_duration_ms")
    public final long LIZJ;

    @SerializedName("checking_playlist_offset")
    public final int LIZLLL;

    @SerializedName("checking_playlist_len")
    public final int LJ;

    @SerializedName("max_bandwidth_usage_factor")
    public final float LJFF;

    @SerializedName("min_bandwidth_usage_factor")
    public final float LJI;

    @SerializedName("max_nfd_internet_speed_KBps")
    public final int LJII;

    @SerializedName("min_nfd_internet_speed_KBps")
    public final int LJIIIIZZ;

    @SerializedName("first_feed_cnt_threshold")
    public final int LJIIIZ;

    @SerializedName("max_fd_bandwidth_usage_factor")
    public final float LJIIJ;

    @SerializedName("min_fd_bandwidth_usage_factor")
    public final float LJIIJJI;

    @SerializedName("max_fd_internet_speed_KBps")
    public final int LJIIL;

    @SerializedName("min_fd_internet_speed_KBps")
    public final int LJIILIIL;

    @SerializedName("max_nfd_internet_speed_for_curve_KBps")
    public final int LJIILJJIL;

    @SerializedName("max_video_duration_ms")
    public final long LJIILL;

    @SerializedName("min_nfd_internet_speed_for_curve_KBps")
    public final int LJIILLIIL;

    @SerializedName("max_fd_internet_speed_for_curve_KBps")
    public final int LJIIZILJ;

    @SerializedName("min_fd_internet_speed_for_curve_KBps")
    public final int LJIJ;

    @SerializedName("current_mp4_use_mdl_file_cache")
    public final boolean LJIJI;

    public final Object[] LJIJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Float.valueOf(this.LJFF), Float.valueOf(this.LJI), Integer.valueOf(this.LJII), Integer.valueOf(this.LJIIIIZZ), Integer.valueOf(this.LJIIIZ), Float.valueOf(this.LJIIJ), Float.valueOf(this.LJIIJJI), Integer.valueOf(this.LJIIL), Integer.valueOf(this.LJIILIIL), Integer.valueOf(this.LJIILJJIL), Long.valueOf(this.LJIILL), Integer.valueOf(this.LJIILLIIL), Integer.valueOf(this.LJIIZILJ), Integer.valueOf(this.LJIJ), Boolean.valueOf(this.LJIJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C13PH) {
            return CheckNpe.checkEqual(((C13PH) obj).LJIJ(), LJIJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJIJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PlayListWiseBitrateSelectConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LJIJ());
    }

    public final int LIZ() {
        return this.LJ;
    }

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZJ() {
        return this.LJIIZILJ;
    }

    public final int LIZLLL() {
        return this.LJIILJJIL;
    }

    public final int LJ() {
        return this.LJIJ;
    }

    public final int LJFF() {
        return this.LJIILLIIL;
    }

    public final int LJI() {
        return this.LJIIIZ;
    }

    public final int LJII() {
        return this.LIZ;
    }

    public final float LJIIIIZZ() {
        return this.LJFF;
    }

    public final float LJIIIZ() {
        return this.LJIIJ;
    }

    public final int LJIIJ() {
        return this.LJIIL;
    }

    public final int LJIIJJI() {
        return this.LJII;
    }

    public final long LJIIL() {
        return this.LIZIZ;
    }

    public final long LJIILIIL() {
        return this.LJIILL;
    }

    public final float LJIILJJIL() {
        return this.LJI;
    }

    public final float LJIILL() {
        return this.LJIIJJI;
    }

    public final int LJIILLIIL() {
        return this.LJIILIIL;
    }

    public final int LJIIZILJ() {
        return this.LJIIIIZZ;
    }

    public final long LJIJI() {
        return this.LIZJ;
    }

    public C13PH() {
        this(0, 5000L, 2000L, 0, 4, 1.5f, 0.7f, 8000, 100, 5, 1.2f, 0.8f, ReportExperiment.REPORT_RANDOM_MAX, 1000, 8000, 18000L, 100, ReportExperiment.REPORT_RANDOM_MAX, 1000, true);
    }

    public C13PH(int i, long j, long j2, int i2, int i3, float f, float f2, int i4, int i5, int i6, float f3, float f4, int i7, int i8, int i9, long j3, int i10, int i11, int i12, boolean z) {
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = i2;
        this.LJ = i3;
        this.LJFF = f;
        this.LJI = f2;
        this.LJII = i4;
        this.LJIIIIZZ = i5;
        this.LJIIIZ = i6;
        this.LJIIJ = f3;
        this.LJIIJJI = f4;
        this.LJIIL = i7;
        this.LJIILIIL = i8;
        this.LJIILJJIL = i9;
        this.LJIILL = j3;
        this.LJIILLIIL = i10;
        this.LJIIZILJ = i11;
        this.LJIJ = i12;
        this.LJIJI = z;
    }
}
