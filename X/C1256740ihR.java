package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0ihR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1256740ihR {

    @SerializedName("finish_when_trans_deeplink")
    public final boolean LIZ;

    @SerializedName("finish_when_hot_start")
    public final boolean LIZIZ;

    @SerializedName("finish_always")
    public final boolean LIZJ;

    public final boolean LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public C1256740ihR() {
        this(false, false, false);
    }

    public C1256740ihR(boolean z, boolean z2, boolean z3) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
    }
}
