package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.1GKH, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GKH {

    @SerializedName("enable_all_log")
    public boolean LIZ;

    @SerializedName("enable_log_network")
    public boolean LIZIZ;

    @SerializedName("enable_log_lifecycle")
    public boolean LIZJ;

    @SerializedName("enable_log_dump")
    public boolean LIZLLL;

    @SerializedName("enable_log_settings")
    public boolean LJ;

    @SerializedName("enable_log_message")
    public boolean LJFF;

    @SerializedName("enable_log_network_details")
    public boolean LJI;

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZLLL() {
        return this.LJI;
    }

    public final boolean LIZIZ() {
        return this.LIZ & this.LJFF;
    }

    public final boolean LIZJ() {
        return this.LIZ & this.LIZIZ;
    }

    public static C1GKH LJ() {
        C1GKH c1gkh = new C1GKH();
        c1gkh.LIZ = true;
        c1gkh.LIZIZ = true;
        c1gkh.LIZJ = true;
        c1gkh.LIZLLL = true;
        c1gkh.LJ = false;
        c1gkh.LJFF = true;
        c1gkh.LJI = true;
        return c1gkh;
    }

    public static C1GKH LJFF() {
        C1GKH c1gkh = new C1GKH();
        c1gkh.LIZ = true;
        c1gkh.LIZIZ = true;
        c1gkh.LIZJ = true;
        c1gkh.LIZLLL = true;
        c1gkh.LJ = false;
        c1gkh.LJFF = true;
        c1gkh.LJI = true;
        return c1gkh;
    }
}
