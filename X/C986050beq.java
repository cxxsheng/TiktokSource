package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0beq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C986050beq {

    @SerializedName("left")
    public final int LIZ;

    @SerializedName("right")
    public final int LIZIZ;

    @SerializedName("horizontal_middle")
    public final int LIZJ;

    @SerializedName("top")
    public final int LIZLLL;

    @SerializedName("bottom")
    public final int LJ;

    @SerializedName("vertical_middle")
    public final int LJFF;

    @SerializedName("card_padding")
    public final int LJI;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C986050beq) {
            return CheckNpe.checkEqual(((C986050beq) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NearbyC2FeedGapConfig:%s,%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LJI;
    }

    public C986050beq() {
        this(8, 8, 5, 8, 0, 5, 8);
    }

    public final C985670beE LIZJ() {
        int i = this.LIZ;
        int i2 = this.LIZJ;
        int i3 = this.LIZIZ;
        return new C985670beE(i - i2, i3 - i2, i2, this.LJFF, this.LIZLLL, i, i3, i + i3 + i2, i + i3);
    }

    public C986050beq(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = i6;
        this.LJI = i7;
    }
}
