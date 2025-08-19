package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0aQs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C938950aQs {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("render_ready_threshold")
    public final long LIZIZ;

    @SerializedName("check_buffer")
    public final long LIZJ;

    public final boolean LIZ() {
        return this.LIZ;
    }

    public C938950aQs() {
        this(false, 200L, 100L);
    }

    public C938950aQs(boolean z, long j, long j2) {
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = j2;
    }
}
