package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0yqN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1877320yqN {

    @SerializedName("left")
    public final int LIZ;

    @SerializedName("right")
    public final int LIZIZ;

    @SerializedName("top")
    public final int LIZJ;

    @SerializedName("bottom")
    public final int LIZLLL;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1877320yqN) {
            return CheckNpe.checkEqual(((C1877320yqN) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PaddingVO:%s,%s,%s,%s", LIZJ());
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

    public C1877320yqN() {
        this(0, 0, 0, 0);
    }

    public C1877320yqN(int i, int i2, int i3, int i4) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
    }
}
