package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.1D4Y, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D4Y {

    @SerializedName("show_interval")
    public final int LIZ;

    @SerializedName("show_max_without_click")
    public final int LIZIZ;

    @SerializedName("show_max_without_click_interval")
    public final int LIZJ;

    @SerializedName("show_duration")
    public final int LIZLLL;

    @SerializedName("text_with_number")
    public final String LJ;

    public final int LIZ() {
        return this.LIZLLL;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LJ;
    }

    public C1D4Y() {
        this(24, 2, 72, 5, null);
    }

    public C1D4Y(int i, int i2, int i3, int i4, String str) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = str;
    }
}
