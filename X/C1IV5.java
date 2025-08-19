package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.1IV5, reason: invalid class name */
/* loaded from: classes50.dex */
public final class C1IV5 {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("io_bound_thread_pool_size")
    public int LIZIZ = -1;

    @SerializedName("io_bound_executor_priority")
    public int LIZJ = 10;

    @SerializedName("decode_thread_pool_size")
    public int LIZLLL = -1;

    @SerializedName("decode_executor_priority")
    public int LJ = -2;

    @SerializedName("light_weight_background_thread_pool_size")
    public int LJFF = -1;

    @SerializedName("light_weight_background_executor_priority")
    public int LJI = 10;

    @SerializedName("background_executor_priority")
    public int LJII = 10;

    public final int LIZ() {
        return this.LJII;
    }

    public final int LIZIZ() {
        return this.LJ;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public final int LJ() {
        return this.LIZJ;
    }

    public final int LJFF() {
        return this.LIZIZ;
    }

    public final int LJI() {
        return this.LJI;
    }

    public final int LJII() {
        return this.LJFF;
    }
}
