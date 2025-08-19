package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.1GKI, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GKI {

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

    public final boolean LIZ() {
        return this.LIZ & this.LIZIZ;
    }

    public static C1GKI LIZIZ() {
        C1GKI c1gki = new C1GKI();
        c1gki.LIZ = true;
        c1gki.LIZIZ = true;
        c1gki.LIZJ = true;
        c1gki.LIZLLL = true;
        c1gki.LJ = true;
        c1gki.LJFF = true;
        return c1gki;
    }
}
