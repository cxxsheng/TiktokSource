package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0HkK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C453930HkK {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("max_send_count")
    public final int LIZIZ;

    @SerializedName("min_send_interval")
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

    public C453930HkK() {
        this(true, 2, 1800);
    }

    public C453930HkK(boolean z, int i, int i2) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
