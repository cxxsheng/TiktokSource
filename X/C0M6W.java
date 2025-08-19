package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0M6W, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M6W {

    @SerializedName("item_count")
    public final int LIZ;

    @SerializedName("mini_thumbnail_width")
    public final int LIZIZ;

    @SerializedName("mini_thumbnail_height")
    public final int LIZJ;

    @SerializedName("only_thumbnail_opt")
    public final boolean LIZLLL;

    @SerializedName("thumbnail_preview_opt")
    public final boolean LJ;

    @SerializedName("need_query_status")
    public final boolean LJFF;

    @SerializedName("rv_scroll_opt")
    public final boolean LJI;

    @SerializedName("fast_rv_scroll_opt")
    public final boolean LJII;

    @SerializedName("need_filter_data")
    public final boolean LJIIIIZZ;

    @SerializedName("cursor_data_mob")
    public final boolean LJIIIZ;

    @SerializedName("combine_retry_cnt")
    public final int LJIIJ;

    @SerializedName("need_preload_view")
    public final boolean LJIIJJI;

    @SerializedName("cache_nita_view_cnt")
    public final int LJIIL;

    @SerializedName("cache_rv_view_holder_cnt")
    public final int LJIILIIL;

    @SerializedName("cache_fast_rv_view_holder_cnt")
    public final int LJIILJJIL;

    @SerializedName("cache_rv_view_cnt")
    public final int LJIILL;

    @SerializedName("clear_all_cache_when_change")
    public final boolean LJIILLIIL;

    public final Object[] LJIILIIL() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Boolean.valueOf(this.LJI), Boolean.valueOf(this.LJII), Boolean.valueOf(this.LJIIIIZZ), Boolean.valueOf(this.LJIIIZ), Integer.valueOf(this.LJIIJ), Boolean.valueOf(this.LJIIJJI), Integer.valueOf(this.LJIIL), Integer.valueOf(this.LJIILIIL), Integer.valueOf(this.LJIILJJIL), Integer.valueOf(this.LJIILL), Boolean.valueOf(this.LJIILLIIL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0M6W) {
            return CheckNpe.checkEqual(((C0M6W) obj).LJIILIIL(), LJIILIIL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJIILIIL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommonConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LJIILIIL());
    }

    public final int LIZ() {
        return this.LJIILJJIL;
    }

    public final int LIZIZ() {
        return this.LJIILIIL;
    }

    public final int LIZJ() {
        return this.LJIIL;
    }

    public final int LIZLLL() {
        return this.LJIILL;
    }

    public final boolean LJ() {
        return this.LJIILLIIL;
    }

    public final int LJFF() {
        return this.LJIIJ;
    }

    public final boolean LJI() {
        return this.LJIIIZ;
    }

    public final boolean LJII() {
        return this.LJII;
    }

    public final int LJIIIIZZ() {
        return this.LIZ;
    }

    public final int LJIIIZ() {
        return this.LIZJ;
    }

    public final boolean LJIIJ() {
        return this.LJIIIIZZ;
    }

    public final boolean LJIIJJI() {
        return this.LJIIJJI;
    }

    public final boolean LJIIL() {
        return this.LJFF;
    }

    public final boolean LJIILJJIL() {
        return this.LJI;
    }

    public C0M6W() {
        this(3, 512, 384, false, false, true, true, true, true, true, 1, true, 20, 12, 8, 10, true);
    }

    public C0M6W(int i, int i2, int i3, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, int i4, boolean z8, int i5, int i6, int i7, int i8, boolean z9) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = z;
        this.LJ = z2;
        this.LJFF = z3;
        this.LJI = z4;
        this.LJII = z5;
        this.LJIIIIZZ = z6;
        this.LJIIIZ = z7;
        this.LJIIJ = i4;
        this.LJIIJJI = z8;
        this.LJIIL = i5;
        this.LJIILIIL = i6;
        this.LJIILJJIL = i7;
        this.LJIILL = i8;
        this.LJIILLIIL = z9;
    }
}
