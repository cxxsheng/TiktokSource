package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.14zO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20487514zO {

    @SerializedName("top")
    public final int LIZ;

    @SerializedName("bottom")
    public final int LIZIZ;

    @SerializedName("left")
    public final int LIZJ;

    @SerializedName("right")
    public final int LIZLLL;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20487514zO) {
            return CheckNpe.checkEqual(((C20487514zO) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Position:%s,%s,%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    public final int LJ() {
        return this.LIZ;
    }

    public C20487514zO() {
        this(-1, -1, -1, -1);
    }

    public C20487514zO(int i, int i2, int i3, int i4) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
    }
}
