package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.10Av, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19245410Av {

    @SerializedName("card_type")
    public final int LIZ;

    @SerializedName("card_portrait_num")
    public final int LIZIZ;

    @SerializedName("card_landscape_num")
    public final int LIZJ;

    @SerializedName("edge_padding")
    public final int LIZLLL;

    @SerializedName("card_padding")
    public final int LJ;

    @SerializedName("card_height_percent")
    public final float LJFF;

    @SerializedName("card_extra_height")
    public final float LJI;

    public final Object[] LJI() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Float.valueOf(this.LJFF), Float.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19245410Av) {
            return CheckNpe.checkEqual(((C19245410Av) obj).LJI(), LJI());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJI());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CardSizeFormula:%s,%s,%s,%s,%s,%s,%s", LJI());
    }

    public final float LIZ() {
        return this.LJFF;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LJ;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public final int LJ() {
        return this.LIZ;
    }

    public final int LJFF() {
        return this.LIZLLL;
    }

    public C19245410Av() {
        this(0, 4, 5, 16, 12, 0.564f, 0.0f);
    }

    public C19245410Av(int i, int i2, int i3, int i4, int i5, float f, float f2) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = f;
        this.LJI = f2;
    }
}
