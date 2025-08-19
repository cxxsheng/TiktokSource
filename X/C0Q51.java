package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q51, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q51 {

    @SerializedName("w")
    public int LIZ;

    @SerializedName("h")
    public int LIZIZ;

    @SerializedName("background_color")
    public String LIZJ = "#322542";

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public final C0Q51 LIZ() {
        C0Q51 c0q51 = new C0Q51();
        c0q51.LIZ = this.LIZ;
        c0q51.LIZIZ = this.LIZIZ;
        c0q51.LIZJ = this.LIZJ;
        return c0q51;
    }

    public final void LJFF(int i) {
        this.LIZIZ = i;
    }

    public final void LJI(int i) {
        this.LIZ = i;
    }

    public final void LJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZJ = str;
    }
}
