package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.11TN, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11TN {

    @SerializedName("enable")
    public boolean LIZ = true;

    @SerializedName("inner_push_enable")
    public boolean LIZIZ = true;

    @SerializedName("local_push_enable")
    public boolean LIZJ = true;

    @SerializedName("toast_enable")
    public boolean LIZLLL = true;

    @SerializedName("apk_multiple")
    public double LJ = 2.5d;

    @SerializedName("time")
    public long LJFF = ImSdkSlowDbOpCostLimitSettings.DEFAULT;

    @SerializedName("apk_downloaded_time")
    public int LJI = 7;

    public final int LIZ() {
        return this.LJI;
    }

    public final double LIZIZ() {
        return this.LJ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZIZ;
    }

    public final boolean LJ() {
        return this.LIZJ;
    }

    public final long LJFF() {
        return this.LJFF;
    }

    public final boolean LJI() {
        return this.LIZLLL;
    }
}
