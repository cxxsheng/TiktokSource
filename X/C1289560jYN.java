package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0jYN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1289560jYN {

    @SerializedName("weight1")
    public final int LIZ;

    @SerializedName("weight2")
    public final int LIZIZ;

    @SerializedName("weight3")
    public final int LIZJ;

    @SerializedName("weight4")
    public final int LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1289560jYN) {
            return CheckNpe.checkEqual(((C1289560jYN) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DropFpsWeightConfig:%s,%s,%s,%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public final int LJ() {
        return this.LIZLLL;
    }

    public C1289560jYN() {
        this(0, 1, 1, 1);
    }

    public C1289560jYN(int i, int i2, int i3, int i4) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
    }
}
