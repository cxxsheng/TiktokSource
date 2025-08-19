package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UrA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C789410UrA {

    @SerializedName("type")
    public int LIZ = -1;

    @SerializedName("click_type")
    public int LIZIZ = -1;

    @SerializedName("productId")
    public String LIZJ = "";

    @SerializedName("click_times")
    public long LIZLLL;

    @SerializedName("show_times")
    public long LJ;

    @SerializedName("last_click_timestamp")
    public long LJFF;

    public final void LJI() {
        this.LIZIZ = 0;
    }

    public final long LIZ() {
        return this.LIZLLL;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final long LIZJ() {
        return this.LJFF;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final long LJ() {
        return this.LJ;
    }

    public final void LJFF(long j) {
        this.LIZLLL = j;
    }

    public final void LJII(long j) {
        this.LJFF = j;
    }

    public final void LJIIIZ(long j) {
        this.LJ = j;
    }

    public final void LJIIJ(int i) {
        this.LIZ = i;
    }

    public final void LJIIIIZZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZJ = str;
    }
}
