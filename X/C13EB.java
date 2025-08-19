package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.13EB, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13EB {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("group_feature_max_cnt")
    public final int LIZIZ;

    @SerializedName("single_feature_max_cnt")
    public final int LIZJ;

    @SerializedName("auto_clear_time_interval")
    public final int LIZLLL;

    public final int LIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public C13EB() {
        this(false, 50, 100, 1800);
    }

    public C13EB(boolean z, int i, int i2, int i3) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
    }
}
