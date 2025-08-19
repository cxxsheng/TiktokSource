package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.1D53, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D53 extends C1D58 {

    @SerializedName("num_threshold")
    public final int LIZIZ;

    @SerializedName("times_threshold")
    public final int LIZJ;

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public C1D53() {
        this(0, 1, 3);
    }

    public C1D53(int i, int i2, int i3) {
        super(i);
        this.LIZIZ = i2;
        this.LIZJ = i3;
    }
}
