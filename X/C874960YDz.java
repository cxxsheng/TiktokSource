package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0YDz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C874960YDz {

    @SerializedName("left")
    public int LIZ;

    @SerializedName("top")
    public int LIZIZ;

    @SerializedName("width")
    public int LIZJ;

    @SerializedName("height")
    public int LIZLLL;

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public final int LJ() {
        return this.LIZJ;
    }

    public final void LJFF(int i) {
        this.LIZLLL = i;
    }

    public final void LJI(int i) {
        this.LIZ = i;
    }

    public final void LJII(int i) {
        this.LIZIZ = i;
    }

    public final void LJIIIIZZ(int i) {
        this.LIZJ = i;
    }

    public final void LIZ(C0YE1 c0ye1) {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        Number number;
        Number number2;
        Number number3;
        Number number4;
        int iIntValue4 = 0;
        if (c0ye1 != null && (number4 = c0ye1.LIZ) != null) {
            iIntValue = number4.intValue();
        } else {
            iIntValue = 0;
        }
        this.LIZ = iIntValue;
        if (c0ye1 != null && (number3 = c0ye1.LIZIZ) != null) {
            iIntValue2 = number3.intValue();
        } else {
            iIntValue2 = 0;
        }
        this.LIZIZ = iIntValue2;
        if (c0ye1 != null && (number2 = c0ye1.LIZJ) != null) {
            iIntValue3 = number2.intValue();
        } else {
            iIntValue3 = 0;
        }
        this.LIZJ = iIntValue3;
        if (c0ye1 != null && (number = c0ye1.LIZLLL) != null) {
            iIntValue4 = number.intValue();
        }
        this.LIZLLL = iIntValue4;
    }
}
