package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hlT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1220800hlT {

    @SerializedName("id")
    public String LIZ;

    @SerializedName("extra_padding")
    public C1220790hlS LIZIZ;

    public final C1220790hlS LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C1220800hlT() {
        this.LIZ = "";
        this.LIZIZ = new C1220790hlS();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1220800hlT(String id, double d, double d2, double d3, double d4) {
        this();
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZ = id;
        C1220790hlS c1220790hlS = new C1220790hlS();
        c1220790hlS.LJFF(d);
        c1220790hlS.LJII(d2);
        c1220790hlS.LJI(d3);
        c1220790hlS.LJ(d4);
        this.LIZIZ = c1220790hlS;
    }
}
