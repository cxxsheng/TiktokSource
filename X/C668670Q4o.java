package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q4o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C668670Q4o {

    @SerializedName("w")
    public int LIZ;

    @SerializedName("h")
    public int LIZIZ;

    @SerializedName("scale")
    public int LIZJ = 1;

    @SerializedName("align")
    public int LIZLLL = 8;

    @SerializedName("background_color")
    public String LJ = "#322542";

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public final int LJ() {
        return this.LIZJ;
    }

    public final int LJFF() {
        return this.LIZ;
    }

    public final C668670Q4o LIZ() {
        C668670Q4o c668670Q4o = new C668670Q4o();
        c668670Q4o.LIZ = this.LIZ;
        c668670Q4o.LIZIZ = this.LIZIZ;
        c668670Q4o.LIZJ = this.LIZJ;
        c668670Q4o.LIZLLL = this.LIZLLL;
        return c668670Q4o;
    }

    public final void LJI(int i) {
        this.LIZLLL = i;
    }

    public final void LJIIIIZZ(int i) {
        this.LIZIZ = i;
    }

    public final void LJIIIZ(int i) {
        this.LIZJ = i;
    }

    public final void LJIIJ(int i) {
        this.LIZ = i;
    }

    public final void LJII(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJ = str;
    }
}
