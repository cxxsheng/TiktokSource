package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.1E2I, reason: invalid class name */
/* loaded from: classes46.dex */
public class C1E2I {

    @SerializedName("delay")
    public final long LIZ;

    @SerializedName("fast_end")
    public final boolean LIZIZ;

    public final long LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public C1E2I() {
        this(60L, false);
    }

    public C1E2I(long j, boolean z) {
        this.LIZ = j;
        this.LIZIZ = z;
    }
}
