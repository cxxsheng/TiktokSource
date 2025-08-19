package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.1B4P, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B4P {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("preload_count")
    public final int LIZIZ;

    @SerializedName("preload_delay")
    public final long LIZJ;

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final long LIZJ() {
        return this.LIZJ;
    }

    public C1B4P() {
        this(0, 6, 5000L);
    }

    public C1B4P(int i, int i2, long j) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = j;
    }
}
