package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.1BDx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2205621BDx {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("freeze_close_freq")
    public final int LIZIZ;

    @SerializedName("freeze_timestamp")
    public final long LIZJ;

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final long LIZJ() {
        return this.LIZJ;
    }

    public C2205621BDx() {
        this(false, 0, 0L);
    }

    public C2205621BDx(boolean z, int i, long j) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = j;
    }
}
