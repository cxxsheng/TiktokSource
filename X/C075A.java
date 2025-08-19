package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.075A, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C075A {

    @SerializedName("timer_interval")
    public final long LIZ;

    @SerializedName("test_temp_watch_duration")
    public final long LIZIZ;

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final long LIZIZ() {
        return this.LIZ;
    }

    public C075A() {
        this(30L, -1L);
    }

    public C075A(long j, long j2) {
        this.LIZ = j;
        this.LIZIZ = j2;
    }
}
