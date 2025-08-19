package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.1AWU, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AWU {

    @SerializedName("task_status")
    public final int LIZ;

    @SerializedName("amount")
    public final int LIZIZ;

    @SerializedName("amount_type")
    public final int LIZJ;

    @SerializedName("is_last_time")
    public final boolean LIZLLL;

    @SerializedName("is_receiver_last_time")
    public final boolean LJ;

    public final boolean LIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZIZ() {
        return this.LJ;
    }

    public C1AWU() {
        this(0, 0, 0, false, false);
    }

    public C1AWU(int i, int i2, int i3, boolean z, boolean z2) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = z;
        this.LJ = z2;
    }
}
