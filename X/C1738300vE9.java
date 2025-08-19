package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0vE9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1738300vE9 {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("pct1_rate_filter")
    public final int LIZIZ;

    @SerializedName("report_rate")
    public final int LIZJ;

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public C1738300vE9() {
        this(true, 20, 5);
    }

    public C1738300vE9(boolean z, int i, int i2) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
