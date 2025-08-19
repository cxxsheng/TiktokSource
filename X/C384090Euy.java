package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0Euy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C384090Euy {

    @SerializedName("use_no_limit_thread_pool")
    public boolean LIZ;

    @SerializedName("core_thread_factor")
    public float LIZJ;

    @SerializedName("max_thread_factor")
    public float LIZLLL;

    @SerializedName("queue_capacity_factor")
    public float LJ;

    @SerializedName("enable_async")
    public boolean LJII;

    @SerializedName("concurrent_thread_count")
    public int LIZIZ = 12;

    @SerializedName("alive_time")
    public long LJFF = 60;

    @SerializedName("async_min_cpu")
    public int LJI = 3;

    public final long LIZ() {
        return this.LJFF;
    }

    public final int LIZIZ() {
        return this.LJI;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final float LIZLLL() {
        return this.LIZJ;
    }

    public final boolean LJ() {
        return this.LJII;
    }

    public final float LJFF() {
        return this.LIZLLL;
    }

    public final float LJI() {
        return this.LJ;
    }

    public final boolean LJII() {
        return this.LIZ;
    }
}
