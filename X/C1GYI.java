package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.1GYI, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GYI {
    public static final C1GYI LJI = new C1GYI();

    @SerializedName("detect_type")
    public int LIZJ;

    @SerializedName("use_monitor_detect")
    public boolean LIZ = true;

    @SerializedName("monitor_detect_time")
    public long LIZIZ = 6000;

    @SerializedName("url_blocklist")
    public String[] LIZLLL = new String[0];

    @SerializedName("stay_duration")
    public long LJ = 4000;

    @SerializedName("url_appinfo_list")
    public String[] LJFF = new String[0];

    public final int LIZ() {
        return this.LIZJ;
    }

    public final long LIZIZ() {
        return this.LJ;
    }

    public final String[] LIZJ() {
        return this.LIZLLL;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }
}
