package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0oTH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1478600oTH {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("check_delay")
    public long LIZIZ = ImSdkSlowDbOpCostLimitSettings.DEFAULT;

    @SerializedName("compress_rate")
    public float LIZJ = 0.1f;

    @SerializedName("pixel_threshold")
    public float LIZLLL = 0.98f;

    @SerializedName("use_cache")
    public boolean LJ = true;

    @SerializedName("use_full_detect")
    public boolean LJFF = true;

    @SerializedName("upload_bitmap")
    public boolean LJI = true;

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final float LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final float LIZLLL() {
        return this.LIZLLL;
    }

    public final boolean LJ() {
        return this.LJI;
    }

    public final boolean LJFF() {
        return this.LJ;
    }

    public final boolean LJI() {
        return this.LJFF;
    }
}
