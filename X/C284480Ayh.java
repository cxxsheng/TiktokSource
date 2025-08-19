package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0Ayh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C284480Ayh {

    @SerializedName("is_turn_on")
    public boolean LIZ;

    @SerializedName("enable_pre_enter")
    public boolean LIZIZ;

    @SerializedName("enable_widget_load_priority")
    public boolean LIZJ;

    @SerializedName("room_cache_duration")
    public long LIZLLL = 60000;

    @SerializedName("p0_widget_load_timeout")
    public long LJ = 500;

    @SerializedName("p1_widget_load_timeout")
    public long LJFF = 500;

    @SerializedName("p2_widget_load_timeout")
    public long LJI = 1000;

    @SerializedName("room_cache_size")
    public int LJII = 50;

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    public final long LIZJ() {
        return this.LJ;
    }

    public final long LIZLLL() {
        return this.LJFF;
    }

    public final long LJ() {
        return this.LIZLLL;
    }

    public final int LJFF() {
        return this.LJII;
    }

    public final boolean LJI() {
        return this.LIZ;
    }
}
