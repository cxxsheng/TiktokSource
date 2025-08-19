package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.124T, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C124T {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("request_interval")
    public long LIZIZ;

    @SerializedName("init_req_shake_can_reset_time")
    public boolean LIZJ;

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    public final long LIZJ() {
        return this.LIZIZ;
    }

    public C124T() {
        this(true, 1100L, true);
    }

    public C124T(boolean z, long j, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = z2;
    }
}
