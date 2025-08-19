package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.129s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C197521129s {

    @SerializedName("check_start_timeout")
    public boolean LIZ;

    @SerializedName("start_allow_time")
    public long LIZIZ;

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final long LIZIZ() {
        return this.LIZIZ;
    }

    public C197521129s() {
        this(true, 4000L);
    }

    public C197521129s(boolean z, long j) {
        this.LIZ = z;
        this.LIZIZ = j;
    }
}
