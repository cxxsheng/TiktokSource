package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1B4Y, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B4Y {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("request_count")
    public final int LIZIZ;

    @SerializedName("load_more_request_count")
    public final int LIZJ;

    @SerializedName("enable_mob")
    public final boolean LIZLLL;

    @SerializedName("adapt_recall_reason_section")
    public final boolean LJ;

    @SerializedName("adapt_progress_bar_section")
    public final boolean LJFF;

    @SerializedName("max_recycled_view_count")
    public final int LJI;

    @SerializedName("pre_create_view_holder_count")
    public final int LJII;

    @SerializedName("preload_view_holder_count")
    public final int LJIIIIZZ;

    @SerializedName("pre_load_more_count")
    public final int LJIIIZ;

    @SerializedName("check_load_more")
    public final boolean LJIIJ;

    @SerializedName("big_card_style")
    public final int LJIIJJI;

    @SerializedName("opt_page_layout_cache")
    public final boolean LJIIL;

    @SerializedName("opt_orientation_changed_position")
    public final boolean LJIILIIL;

    @SerializedName("child_tab_request_count")
    public final int LJIILJJIL;

    public final Object[] LJII() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Integer.valueOf(this.LJI), Integer.valueOf(this.LJII), Integer.valueOf(this.LJIIIIZZ), Integer.valueOf(this.LJIIIZ), Boolean.valueOf(this.LJIIJ), Integer.valueOf(this.LJIIJJI), Boolean.valueOf(this.LJIIL), Boolean.valueOf(this.LJIILIIL), Integer.valueOf(this.LJIILJJIL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1B4Y) {
            return CheckNpe.checkEqual(((C1B4Y) obj).LJII(), LJII());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJII());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PadDYMLConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LJII());
    }

    public final boolean LIZ() {
        return this.LJFF;
    }

    public final boolean LIZIZ() {
        return this.LJ;
    }

    public final int LIZJ() {
        return this.LJIIJJI;
    }

    public final boolean LIZLLL() {
        return this.LJIIJ;
    }

    public final boolean LJ() {
        return this.LIZ;
    }

    public final int LJFF() {
        return this.LIZJ;
    }

    public final int LJI() {
        return this.LJI;
    }

    public final boolean LJIIIIZZ() {
        return this.LJIILIIL;
    }

    public final boolean LJIIIZ() {
        return this.LJIIL;
    }

    public final int LJIIJ() {
        return this.LJII;
    }

    public final int LJIIJJI() {
        return this.LJIIIZ;
    }

    public final int LJIIL() {
        return this.LJIIIIZZ;
    }

    public final int LJIILIIL() {
        return this.LIZIZ;
    }

    public C1B4Y() {
        this(false, 24, 12, false, false, false, 5, 0, 0, 30, false, 0, false, false, 15);
    }

    public C1B4Y(boolean z, int i, int i2, boolean z2, boolean z3, boolean z4, int i3, int i4, int i5, int i6, boolean z5, int i7, boolean z6, boolean z7, int i8) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = z2;
        this.LJ = z3;
        this.LJFF = z4;
        this.LJI = i3;
        this.LJII = i4;
        this.LJIIIIZZ = i5;
        this.LJIIIZ = i6;
        this.LJIIJ = z5;
        this.LJIIJJI = i7;
        this.LJIIL = z6;
        this.LJIILIIL = z7;
        this.LJIILJJIL = i8;
    }
}
