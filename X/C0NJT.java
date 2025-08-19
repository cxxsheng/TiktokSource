package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0NJT, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NJT {

    @SerializedName("left")
    public int LIZ;

    @SerializedName("top")
    public int LIZIZ;

    @SerializedName("right")
    public int LIZJ;

    @SerializedName("bottom")
    public int LIZLLL;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0NJT) {
            return CheckNpe.checkEqual(((C0NJT) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("WindowLynxItemVO$ShopLynxPadding:%s,%s,%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZLLL;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public final int LJ() {
        return this.LIZIZ;
    }

    public C0NJT() {
        this(0, 0, 0, 0);
    }

    public C0NJT(int i, int i2, int i3, int i4) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
    }
}
