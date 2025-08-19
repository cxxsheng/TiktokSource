package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0Zb9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C906880Zb9 {

    @SerializedName("enable_use_new_monitor")
    public final boolean LIZ;

    @SerializedName("enable_tea_log")
    public final boolean LIZJ;

    @SerializedName("log_when_mobile_use")
    public final boolean LIZLLL;

    @SerializedName("enable_use_old_monitor")
    public final boolean LIZIZ = true;

    @SerializedName("log_check_interval")
    public final long LJ = 300;

    @SerializedName("enable_alert_log")
    public final boolean LJFF = true;

    @SerializedName("client_alert_traffic")
    public final long LJI = 1024;

    @SerializedName("day_alert_traffic")
    public final long LJII = 2048;

    public final long LIZ() {
        return this.LJ;
    }

    public final long LIZIZ() {
        return this.LJI;
    }

    public final long LIZJ() {
        return this.LJII;
    }

    public final boolean LIZLLL() {
        return this.LJFF;
    }

    public final boolean LJ() {
        return this.LIZJ;
    }

    public final boolean LJFF() {
        return this.LIZ;
    }

    public final boolean LJI() {
        return this.LIZIZ;
    }

    public final boolean LJII() {
        return this.LIZLLL;
    }
}
