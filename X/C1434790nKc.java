package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nKc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1434790nKc {

    @SerializedName("name")
    public String LIZ;

    @SerializedName("value")
    public int LIZIZ;

    @SerializedName("tag")
    public String LIZJ;

    @SerializedName("max")
    public int LIZLLL;

    @SerializedName("min")
    public int LJ;

    @SerializedName("doubleDirection")
    public boolean LJFF;

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LJFF;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final int LIZLLL() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public final String LJFF() {
        return this.LIZJ;
    }

    public C1434790nKc(String tag, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ = "";
        this.LIZJ = tag;
        this.LIZIZ = i;
        this.LJ = i2;
        this.LIZLLL = i3;
    }
}
