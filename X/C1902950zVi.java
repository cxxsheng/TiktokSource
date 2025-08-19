package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0zVi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1902950zVi extends C1870560yfT {

    @SerializedName("page_exit_preload_delay_time")
    public long LJFF;

    @SerializedName("for_node_precreate_count")
    public final int LIZLLL = 3;

    @SerializedName("app_start_preload_delay_time")
    public long LJ = 20000;

    @SerializedName("enable_app_start_preload")
    public int LJI = 1;

    @SerializedName("enable_page_exit_preload")
    public int LJII = 1;

    @SerializedName("preload_view_tree_valid_days")
    public int LJIIIIZZ = 7;

    @SerializedName("preload_proto_tree_valid_days")
    public int LJIIIZ = 14;

    public final long LIZLLL() {
        return this.LJ;
    }

    public final int LJ() {
        return this.LJI;
    }

    public final int LJFF() {
        return this.LJII;
    }

    public final int LJI() {
        return this.LIZLLL;
    }

    public final long LJII() {
        return this.LJFF;
    }

    public final int LJIIIIZZ() {
        return this.LJIIIZ;
    }

    public final int LJIIIZ() {
        return this.LJIIIIZZ;
    }

    public final void LJIIJ(long j) {
        this.LJ = j;
    }

    public final void LJIIJJI(int i) {
        this.LJI = i;
    }

    public final void LJIIL(int i) {
        this.LJII = i;
    }

    public final void LJIILIIL(long j) {
        this.LJFF = j;
    }
}
