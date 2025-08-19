package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.1D56, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D56 extends C1D58 {

    @SerializedName("vv_threshold")
    public final int LIZIZ;

    @SerializedName("stay_duration_threshold")
    public final int LIZJ;

    @SerializedName("times_threshold")
    public final int LIZLLL;

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public C1D56() {
        this(0, 1, 3, 3);
    }

    public C1D56(int i, int i2, int i3, int i4) {
        super(i);
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
    }
}
