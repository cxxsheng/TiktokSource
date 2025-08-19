package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0qyZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1574880qyZ {

    @SerializedName("enable_ad_sdk_network")
    public final boolean LIZ;

    @SerializedName("enable_get_local_visible_rect")
    public final boolean LIZIZ;

    @SerializedName("enable_layout_change_traceability")
    public final boolean LIZJ;

    @SerializedName("disable_component_post_layout")
    public final boolean LIZLLL;

    @SerializedName("enable_support_template_reuse")
    public final boolean LJ;

    @SerializedName("enable_optimize_view_create")
    public final boolean LJFF;

    @SerializedName("enable_lynx_support_reload")
    public final boolean LJI;

    @SerializedName("enable_anniex_lynx_render")
    public final boolean LJII;

    @SerializedName("enable_lynx_async_render")
    public final boolean LJIIIIZZ;

    @SerializedName("enable_adapt_dynamic_segmented_url")
    public final boolean LJIIIZ;

    @SerializedName("enable_migrate_to_forest_load_template")
    public final boolean LJIIJ;

    @SerializedName("debug_only_get_template_for_cdn")
    public final boolean LJIIJJI;

    @SerializedName("opt_loki_bridge_marker")
    public final boolean LJIIL;

    @SerializedName("enable_lynx_async_init")
    public final boolean LJIILIIL;

    @SerializedName("enable_delay_attach_lynx_view")
    public final boolean LJIILJJIL;

    @SerializedName("loki_component_async_init_type")
    public final int LJIILL;

    @SerializedName("enable_default_gone_visibility")
    public final boolean LJIILLIIL;

    @SerializedName("enable_matrix_layout")
    public final boolean LJIIZILJ;

    public final Object[] LJIIZILJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Boolean.valueOf(this.LJI), Boolean.valueOf(this.LJII), Boolean.valueOf(this.LJIIIIZZ), Boolean.valueOf(this.LJIIIZ), Boolean.valueOf(this.LJIIJ), Boolean.valueOf(this.LJIIJJI), Boolean.valueOf(this.LJIIL), Boolean.valueOf(this.LJIILIIL), Boolean.valueOf(this.LJIILJJIL), Integer.valueOf(this.LJIILL), Boolean.valueOf(this.LJIILLIIL), Boolean.valueOf(this.LJIIZILJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1574880qyZ) {
            return CheckNpe.checkEqual(((C1574880qyZ) obj).LJIIZILJ(), LJIIZILJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJIIZILJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LokiSettingsModel:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LJIIZILJ());
    }

    public final boolean LIZ() {
        return this.LJIIJJI;
    }

    public final boolean LIZIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final boolean LIZLLL() {
        return this.LJIIIZ;
    }

    public final boolean LJ() {
        return this.LJII;
    }

    public final boolean LJFF() {
        return this.LJIILLIIL;
    }

    public final boolean LJI() {
        return this.LJIILJJIL;
    }

    public final boolean LJII() {
        return this.LIZIZ;
    }

    public final boolean LJIIIIZZ() {
        return this.LIZJ;
    }

    public final boolean LJIIIZ() {
        return this.LJIILIIL;
    }

    public final boolean LJIIJ() {
        return this.LJIIIIZZ;
    }

    public final boolean LJIIJJI() {
        return this.LJI;
    }

    public final boolean LJIIL() {
        return this.LJIIZILJ;
    }

    public final boolean LJIILIIL() {
        return this.LJIIJ;
    }

    public final boolean LJIILJJIL() {
        return this.LJFF;
    }

    public final boolean LJIILL() {
        return this.LJ;
    }

    public final int LJIILLIIL() {
        return this.LJIILL;
    }

    public final boolean LJIJ() {
        return this.LJIIL;
    }

    public C1574880qyZ() {
        this(false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, 0, false, false);
    }

    public C1574880qyZ(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, int i, boolean z16, boolean z17) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = z5;
        this.LJFF = z6;
        this.LJI = z7;
        this.LJII = z8;
        this.LJIIIIZZ = z9;
        this.LJIIIZ = z10;
        this.LJIIJ = z11;
        this.LJIIJJI = z12;
        this.LJIIL = z13;
        this.LJIILIIL = z14;
        this.LJIILJJIL = z15;
        this.LJIILL = i;
        this.LJIILLIIL = z16;
        this.LJIIZILJ = z17;
    }
}
