package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.1Fn1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2321361Fn1 {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("thread_pri")
    public int LIZJ;

    @SerializedName("block_ratio")
    public float LIZIZ = 0.7f;

    @SerializedName("restore_time")
    public long LIZLLL = 10;

    @SerializedName("interval")
    public long LJ = 30;

    public final float LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final long LIZJ() {
        return this.LJ;
    }

    public final long LIZLLL() {
        return this.LIZLLL;
    }

    public final int LJ() {
        return this.LIZJ;
    }
}
