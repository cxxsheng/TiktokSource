package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.09xE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2580909xE {

    @SerializedName("begin")
    public final int LIZ;

    @SerializedName("end")
    public final int LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2580909xE) {
            return CheckNpe.checkEqual(((C2580909xE) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SugPositionDTO:%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public C2580909xE() {
        this(0, 0);
    }

    public C2580909xE(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
