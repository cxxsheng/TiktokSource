package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0zr1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1916160zr1 {

    @SerializedName("page_open_ts")
    public Long LIZ;

    @SerializedName("page_create_ts")
    public Long LIZIZ;

    @SerializedName("page_monitor_start_ts")
    public Long LIZJ;

    @SerializedName("page_init_ts")
    public Long LIZLLL;

    @SerializedName("page_create_view_ts")
    public Long LJ;

    @SerializedName("page_init_view_ts")
    public Long LJFF;

    @SerializedName("page_init_end_ts")
    public Long LJI;

    @SerializedName("page_http_detail_info")
    public C2400701Irh LJII;

    @SerializedName("page_fmp_type")
    public String LJIIIIZZ;

    @SerializedName("page_fmp_cost")
    public Long LJIIIZ;

    @SerializedName("page_fmp_ts")
    public Long LJIIJ;

    @SerializedName("page_fcp_cost")
    public Long LJIIJJI;

    @SerializedName("page_fcp_ts")
    public Long LJIIL;

    public final String LIZ() {
        return this.LJIIIIZZ;
    }

    public final Long LIZIZ() {
        return this.LIZIZ;
    }

    public final Long LIZJ() {
        return this.LJIIL;
    }

    public C1916160zr1() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public final void LIZLLL(String str) {
        this.LJIIIIZZ = str;
    }

    public final void LJ(Long l) {
        this.LIZIZ = l;
    }

    public final void LJFF(Long l) {
        this.LJ = l;
    }

    public final void LJIIIIZZ(C2400701Irh c2400701Irh) {
        this.LJII = c2400701Irh;
    }

    public final void LJIIIZ(Long l) {
        this.LJI = l;
    }

    public final void LJIIJ(Long l) {
        this.LIZLLL = l;
    }

    public final void LJIIJJI(Long l) {
        this.LJFF = l;
    }

    public final void LJIIL(Long l) {
        this.LIZJ = l;
    }

    public final void LJIILIIL(Long l) {
        this.LIZ = l;
    }

    public final void LJI(Long l) {
        this.LJIIL = l;
        this.LJIIJJI = C1915790zqQ.LIZ(this.LIZ, l);
    }

    public final void LJII(Long l) {
        this.LJIIJ = l;
        this.LJIIIZ = C1915790zqQ.LIZ(this.LIZ, l);
    }

    public C1916160zr1(Long l, Long l2, Long l3, Long l4, Long l5, Long l6, Long l7, C2400701Irh c2400701Irh, String str) {
        this.LIZ = l;
        this.LIZIZ = l2;
        this.LIZJ = l3;
        this.LIZLLL = l4;
        this.LJ = l5;
        this.LJFF = l6;
        this.LJI = l7;
        this.LJII = c2400701Irh;
        this.LJIIIIZZ = str;
    }
}
