package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.1E2s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2279151E2s {

    @SerializedName("init_bot_delay")
    public final long LIZ;

    @SerializedName("min_delay")
    public final long LIZIZ;

    @SerializedName("max_delay")
    public final long LIZJ;

    @SerializedName("fast_end")
    public final boolean LIZLLL;

    public final boolean LIZ() {
        return this.LIZLLL;
    }

    public final long LIZIZ() {
        return this.LIZ;
    }

    public final long LIZJ() {
        return this.LIZJ;
    }

    public final long LIZLLL() {
        return this.LIZIZ;
    }

    public C2279151E2s() {
        this(60L, 20L, 120L, false);
    }

    public C2279151E2s(long j, long j2, long j3, boolean z) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = j3;
        this.LIZLLL = z;
    }
}
