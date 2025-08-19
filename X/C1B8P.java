package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.1B8P, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B8P {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("tab_type")
    public final int LIZIZ;

    @SerializedName("time_to_report")
    public final long LIZJ;

    @SerializedName("count_to_report")
    public final long LIZLLL;

    @SerializedName("upload_c2_unconsume_sequence")
    public final boolean LJ;

    public final long LIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final long LIZLLL() {
        return this.LIZJ;
    }

    public final boolean LJ() {
        return this.LJ;
    }

    public C1B8P() {
        this(false, 101, 2L, 2L, false);
    }

    public C1B8P(boolean z, int i, long j, long j2, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = j;
        this.LIZLLL = j2;
        this.LJ = z2;
    }
}
