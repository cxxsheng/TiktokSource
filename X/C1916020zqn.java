package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zqn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1916020zqn {

    @SerializedName("component_sub_type")
    public String LIZ;

    @SerializedName("component_render_create_view_ts")
    public Long LIZIZ;

    @SerializedName("is_load_in_fmp")
    public boolean LIZJ;

    @SerializedName("component_parse_create_model_ts")
    public Long LIZLLL;

    @SerializedName("component_parse_create_model_cost")
    public Long LJ;

    @SerializedName("component_render_create_view_cost")
    public Long LJFF;

    @SerializedName("component_render_view_bind_model_ts")
    public Long LJI;

    @SerializedName("component_render_view_bind_model_cost")
    public Long LJII;

    @SerializedName("component_render_view_show_ts")
    public Long LJIIIIZZ;

    @SerializedName("component_render_fcp_cost")
    public Long LJIIIZ;

    @SerializedName("component_render_total_fcp_cost")
    public Long LJIIJ;

    @SerializedName("component_render_fcp_ts")
    public Long LJIIJJI;

    @SerializedName("component_render_size_stable_cost")
    public Long LJIIL;

    @SerializedName("component_render_size_stable_ts")
    public Long LJIILIIL;

    @SerializedName("gecko_id")
    public String LJIILJJIL;

    @SerializedName("component_render_fmp_cost")
    public Long LJIILL;

    @SerializedName("component_render_total_fmp_cost")
    public Long LJIILLIIL;

    @SerializedName("component_render_fmp_ts")
    public Long LJIIZILJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1916020zqn)) {
            return false;
        }
        C1916020zqn c1916020zqn = (C1916020zqn) obj;
        return Intrinsics.areEqual(this.LIZ, c1916020zqn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1916020zqn.LIZIZ) && this.LIZJ == c1916020zqn.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.LIZIZ;
        return ((iHashCode + (l != null ? l.hashCode() : 0)) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final Long LIZ() {
        return this.LIZLLL;
    }

    public final Long LIZIZ() {
        return this.LJIIZILJ;
    }

    public final Long LIZJ() {
        return this.LJIILIIL;
    }

    public C1916020zqn() {
        this(null, null, false);
    }

    public final String toString() {
        return "DitoComponentTimingInfo(subType=" + this.LIZ + ", componentRenderCreateViewTs=" + this.LIZIZ + ", componentParseCreateModelTs=" + this.LIZLLL + ", componentParseCreateModelCost=" + this.LJ + ", componentRenderCreateViewCost=" + this.LJFF + ", componentRenderViewBindModelTs=" + this.LJI + ", componentRenderViewBindModelCost=" + this.LJII + ", componentRenderViewShowTs=" + this.LJIIIIZZ + ", componentRenderFcpCost=" + this.LJIIIZ + ", componentRenderTotalFcp=" + this.LJIIJ + ", componentRenderFcpTs=" + this.LJIIJJI + ", componentRenderViewSizeStableCost=" + this.LJIIL + ", componentSizeStableTs=" + this.LJIILIIL + ", componentRenderViewFmpCost=" + this.LJIILL + ", componentRenderTotalFmp=" + this.LJIILLIIL + ", componentRenderFmpTs=" + this.LJIIZILJ + ')';
    }

    public final void LIZLLL(String str) {
        this.LJIILJJIL = str;
    }

    public final void LJ(Long l) {
        this.LJ = l;
    }

    public final void LJFF(Long l) {
        this.LIZLLL = l;
    }

    public final void LJI(Long l) {
        this.LIZIZ = l;
    }

    public final void LJIIL(boolean z) {
        this.LIZJ = z;
    }

    public final void LJIIIZ(Long l) {
        this.LJI = l;
        if (this.LJFF == null) {
            this.LJFF = C1915800zqR.LIZ(this.LIZIZ, l);
        }
    }

    public final void LJIIJ(Long l) {
        this.LJIIIIZZ = l;
        this.LJII = C1915800zqR.LIZ(this.LJI, l);
    }

    public final void LJIIJJI(Long l) {
        this.LJIILIIL = l;
        this.LJIIL = C1915800zqR.LIZ(this.LJIIIIZZ, l);
    }

    public final void LJII(Long l) {
        this.LJIIJJI = l;
        this.LJIIIZ = C1915800zqR.LIZ(this.LJIIIIZZ, l);
        this.LJIIJ = C1915800zqR.LIZ(this.LIZIZ, this.LJIIJJI);
    }

    public final void LJIIIIZZ(Long l) {
        this.LJIIZILJ = l;
        this.LJIILL = C1915800zqR.LIZ(this.LJIIIIZZ, l);
        this.LJIILLIIL = C1915800zqR.LIZ(this.LIZIZ, this.LJIIZILJ);
    }

    public C1916020zqn(String str, Long l, boolean z) {
        this.LIZ = str;
        this.LIZIZ = l;
        this.LIZJ = z;
    }
}
