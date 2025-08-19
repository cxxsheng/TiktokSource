package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0aKk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C935150aKk {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("enable_debug")
    public boolean LIZIZ;

    @SerializedName("disable_old_mem_collect")
    public boolean LJ;

    @SerializedName("enable_new_mem_collect")
    public boolean LJFF;

    @SerializedName("disable_flags")
    public int LJIIJ;

    @SerializedName("enable_device_mem")
    public boolean LIZJ = true;

    @SerializedName("disable_old_gc_collect")
    public boolean LIZLLL = true;

    @SerializedName("enable_filter_put_param")
    public boolean LJI = true;

    @SerializedName("gc_listener_async")
    public boolean LJII = true;

    @SerializedName("detail_mem_info_interval")
    public int LJIIIIZZ = 300000;

    @SerializedName("first_detail_mem_info_delay")
    public int LJIIIZ = 60000;

    public final int LIZ() {
        return this.LJIIIIZZ;
    }

    public final int LIZIZ() {
        return this.LJIIJ;
    }

    public final boolean LIZJ() {
        return this.LIZLLL;
    }

    public final boolean LIZLLL() {
        return this.LJ;
    }

    public final boolean LJ() {
        return this.LIZ;
    }

    public final boolean LJFF() {
        return this.LIZIZ;
    }

    public final boolean LJI() {
        return this.LIZJ;
    }

    public final boolean LJII() {
        return this.LJI;
    }

    public final boolean LJIIIIZZ() {
        return this.LJFF;
    }

    public final int LJIIIZ() {
        return this.LJIIIZ;
    }

    public final boolean LJIIJ() {
        return this.LJII;
    }
}
