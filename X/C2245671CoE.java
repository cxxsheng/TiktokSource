package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.1CoE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2245671CoE {
    public static final C2245671CoE LJ;

    @SerializedName("reply_notify_innerpush_text")
    public String LIZ = "";

    @SerializedName("cold_launch_request_interval")
    public Integer LIZIZ = 15;

    @SerializedName("cold_launch_request_interval_for_android")
    public Integer LIZJ = 15;

    @SerializedName("innerpush_keep_interval")
    public Integer LIZLLL = 180;

    public final Integer LIZ() {
        return this.LIZJ;
    }

    public final Integer LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    static {
        C2245671CoE c2245671CoE = new C2245671CoE();
        c2245671CoE.LIZ = "回复";
        c2245671CoE.LIZIZ = 15;
        c2245671CoE.LIZJ = 15;
        c2245671CoE.LIZLLL = 180;
        LJ = c2245671CoE;
    }
}
