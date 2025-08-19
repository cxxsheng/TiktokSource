package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.1Hnf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2372721Hnf {

    @SerializedName("relaim_percent")
    public int LIZ;

    @SerializedName("mlock_percent")
    public int LIZIZ;

    @SerializedName("munlock_in_bg")
    public boolean LIZJ;

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C2372721Hnf() {
        this(-1, -1, false);
    }

    public C2372721Hnf(int i, int i2, boolean z) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = z;
    }
}
