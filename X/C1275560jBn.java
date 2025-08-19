package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0jBn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1275560jBn {

    @SerializedName("compile")
    public int LIZ;

    @SerializedName("warmup")
    public int LIZIZ;

    @SerializedName("osr")
    public int LIZJ;

    @SerializedName("thread_weight")
    public int LIZLLL;

    @SerializedName("invoke_weight")
    public int LJ;

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LJ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    public final int LJ() {
        return this.LIZIZ;
    }

    public C1275560jBn() {
        this(-1, -1, -1, -1, -1);
    }

    public C1275560jBn(int i, int i2, int i3, int i4, int i5) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
    }
}
