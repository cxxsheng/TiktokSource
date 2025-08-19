package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0ipR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1261700ipR {

    @SerializedName("open")
    public boolean LIZ;

    @SerializedName("enable_anr_scene")
    public boolean LIZIZ;

    @SerializedName("enable_pre_anr_dump_hprof")
    public boolean LIZJ;

    @SerializedName("enable_anr_memory_info")
    public boolean LIZLLL;

    @SerializedName("enable_pre_anr_dump")
    public boolean LJFF;

    @SerializedName("java_heap_usage")
    public double LJ = 0.5d;

    @SerializedName("pre_anr_java_heap_usage")
    public double LJI = 0.8d;

    @SerializedName("dump_interval")
    public long LJII = 24;

    public final boolean LIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LJFF;
    }

    public final boolean LIZLLL() {
        return this.LIZJ;
    }

    public final double LJ() {
        return this.LJ;
    }

    public final boolean LJFF() {
        return this.LIZ;
    }

    public final double LJI() {
        return this.LJI;
    }
}
