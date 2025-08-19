package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.13FP, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13FP {

    @SerializedName("record_aweme_count")
    public final int LIZ;

    @SerializedName("record_aweme_count_pitaya")
    public final int LIZIZ;

    @SerializedName("enable_report_recent_items")
    public final boolean LIZJ;

    @SerializedName("log_anr_opt")
    public final boolean LIZLLL;

    public final boolean LIZ() {
        return this.LIZLLL;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C13FP() {
        this(30, 30, true, true);
    }

    public C13FP(int i, int i2, boolean z, boolean z2) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = z;
        this.LIZLLL = z2;
    }
}
