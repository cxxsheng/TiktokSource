package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0zr2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1916170zr2 {

    @SerializedName("page_parse_start_ts")
    public Long LIZ;

    @SerializedName("page_parse_build_tree_ts")
    public Long LIZIZ;

    @SerializedName("page_parse_build_tree_cost")
    public Long LIZJ;

    @SerializedName("page_parse_merge_tree_ts")
    public Long LIZLLL;

    @SerializedName("page_parse_merge_tree_cost")
    public Long LJ;

    @SerializedName("page_parse_create_model_cost")
    public Long LJFF;

    @SerializedName("page_parse_create_model_ts")
    public Long LJI;

    @SerializedName("page_parse_cost")
    public Long LJII;

    public final Long LIZ() {
        return this.LIZIZ;
    }

    public final Long LIZIZ() {
        return this.LJI;
    }

    public final Long LIZJ() {
        return this.LIZLLL;
    }

    public final Long LIZLLL() {
        return this.LIZ;
    }

    public C1916170zr2() {
        this(Long.valueOf(System.currentTimeMillis()));
    }

    public final void LJ(Long l) {
        this.LIZJ = l;
    }

    public final void LJFF(Long l) {
        this.LIZIZ = l;
    }

    public final void LJI(Long l) {
        this.LJII = l;
    }

    public final void LJII(Long l) {
        this.LJFF = l;
    }

    public final void LJIIIIZZ(Long l) {
        this.LJI = l;
    }

    public final void LJIIIZ(Long l) {
        this.LIZLLL = l;
    }

    public C1916170zr2(Long l) {
        this.LIZ = l;
    }
}
