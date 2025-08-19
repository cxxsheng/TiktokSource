package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0jYM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1289550jYM {

    @SerializedName("level1")
    public final int LIZ;

    @SerializedName("level2")
    public final int LIZIZ;

    @SerializedName("level3")
    public final int LIZJ;

    @SerializedName("level4")
    public final int LIZLLL;

    public final Object[] LJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1289550jYM) {
            return CheckNpe.checkEqual(((C1289550jYM) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DropFpsConfig:%s,%s,%s,%s", LJ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    public C1289550jYM() {
        this(1, 3, 7, 14);
    }

    public C1289550jYM(int i, int i2, int i3, int i4) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
    }
}
