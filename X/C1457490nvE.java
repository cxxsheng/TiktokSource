package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0nvE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1457490nvE {

    @SerializedName("show_max_size")
    public int LIZ = 100;

    @SerializedName("freq_limit_hot_room")
    public int LIZIZ = 10000;

    @SerializedName("freq_limit_unhot_room")
    public int LIZJ = 3000;

    @SerializedName("duplicated_check_period")
    public long LIZLLL = ImSdkSlowDbOpCostLimitSettings.DEFAULT;

    @SerializedName("duplicated_check_count")
    public int LJ = 3;

    @SerializedName("enable_gift_panel")
    public boolean LJFF;

    public final int LIZ() {
        return this.LJ;
    }

    public final long LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public final boolean LJ() {
        return this.LJFF;
    }

    public final int LJFF() {
        return this.LIZ;
    }
}
