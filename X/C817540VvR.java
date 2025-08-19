package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0VvR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C817540VvR {

    @SerializedName("preload_series_inner_nita_view")
    public final boolean LIZ;

    @SerializedName("use_basic_seek_bar")
    public final boolean LIZIZ;

    @SerializedName("seek_bar_init_delay")
    public final boolean LIZJ;

    @SerializedName("prefetch_delay_mills")
    public long LIZLLL;

    @SerializedName("is_use_adapter")
    public boolean LJ;

    @SerializedName("is_use_holder")
    public boolean LJFF;

    @SerializedName("is_filter_presenter")
    public boolean LJI;

    @SerializedName("is_filter_module")
    public boolean LJII;

    @SerializedName("is_filter_component")
    public boolean LJIIIIZZ;

    @SerializedName("is_opt_component")
    public boolean LJIIIZ;

    @SerializedName("is_request_parallel")
    public boolean LJIIJ;

    @SerializedName("is_use_series_detail_operator_opt")
    public boolean LJIIJJI;

    @SerializedName("is_delay_feed_root_module_bind")
    public boolean LJIIL;

    @SerializedName("delay_feed_root_module_enable_position")
    public int LJIILIIL;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Boolean.valueOf(this.LJI), Boolean.valueOf(this.LJII), Boolean.valueOf(this.LJIIIIZZ), Boolean.valueOf(this.LJIIIZ), Boolean.valueOf(this.LJIIJ), Boolean.valueOf(this.LJIIJJI), Boolean.valueOf(this.LJIIL), Integer.valueOf(this.LJIILIIL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C817540VvR) {
            return CheckNpe.checkEqual(((C817540VvR) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SeriesInnerFirstFrameOptimizeConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LJIILIIL;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZJ;
    }

    public final boolean LJ() {
        return this.LIZIZ;
    }

    public final boolean LJFF() {
        return this.LJIIL;
    }

    public final boolean LJI() {
        return this.LJIIIIZZ;
    }

    public final boolean LJII() {
        return this.LJII;
    }

    public final boolean LJIIIIZZ() {
        return this.LJI;
    }

    public final boolean LJIIIZ() {
        return this.LJIIIZ;
    }

    public final boolean LJIIJ() {
        return this.LJ;
    }

    public final boolean LJIIJJI() {
        return this.LJFF;
    }

    public final boolean LJIIL() {
        return this.LJIIJJI;
    }

    public C817540VvR() {
        this(false, false, false, 0L, false, false, false, false, false, false, false, false, false, 0);
    }

    public C817540VvR(boolean z, boolean z2, boolean z3, long j, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, int i) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = j;
        this.LJ = z4;
        this.LJFF = z5;
        this.LJI = z6;
        this.LJII = z7;
        this.LJIIIIZZ = z8;
        this.LJIIIZ = z9;
        this.LJIIJ = z10;
        this.LJIIJJI = z11;
        this.LJIIL = z12;
        this.LJIILIIL = i;
    }
}
