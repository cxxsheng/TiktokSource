package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.1D3L, reason: invalid class name */
/* loaded from: classes44.dex */
public abstract class C1D3L {

    @SerializedName("everyday_show_limit")
    public final int LIZ;

    @SerializedName("everyday_show_limit_exit")
    public final int LIZIZ;

    @SerializedName("max_show_limit")
    public final int LIZJ;

    @SerializedName("dialog_show_limit")
    public final int LIZLLL;

    @SerializedName("text")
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

    public C1D3L() {
        this(1, 24, 3, 1, null);
    }

    public C1D3L(int i, int i2, int i3, int i4, String str) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = str;
    }
}
