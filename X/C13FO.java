package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.13FO, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13FO {
    public static final C13FO LJII = new C13FO(false, 10, 30, 30, 3, 100, 300);

    @SerializedName("enable_async_get_ad")
    public final boolean LIZ;

    @SerializedName("async_async_request_interval")
    public final int LIZIZ;

    @SerializedName("async_normal_request_interval")
    public final int LIZJ;

    @SerializedName("server_no_response_time")
    public final int LIZLLL;

    @SerializedName("server_no_response_num")
    public final int LJ;

    @SerializedName("no_response_request_interval")
    public final int LJFF;

    @SerializedName("cache_expire_time")
    public final int LJI;

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LJI;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public final int LJ() {
        return this.LJFF;
    }

    public final int LJFF() {
        return this.LJ;
    }

    public final int LJI() {
        return this.LIZLLL;
    }

    public C13FO() {
        this(false, 10, 30, 30, 3, 100, 300);
    }

    public C13FO(boolean z, int i, int i2, int i3, int i4, int i5, int i6) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = i4;
        this.LJFF = i5;
        this.LJI = i6;
    }
}
