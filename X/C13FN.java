package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.13FN, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13FN {

    @SerializedName("async_async_request_interval")
    public final int LIZ;

    @SerializedName("async_normal_request_interval")
    public final int LIZIZ;

    @SerializedName("server_no_response_time")
    public final int LIZJ;

    @SerializedName("server_no_response_num")
    public final int LIZLLL;

    @SerializedName("no_response_request_interval")
    public final int LJ;

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LJ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    public final int LJ() {
        return this.LIZJ;
    }

    public C13FN() {
        this(10, 10, 30, 3, 10);
    }

    public C13FN(int i, int i2, int i3, int i4, int i5) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
    }
}
