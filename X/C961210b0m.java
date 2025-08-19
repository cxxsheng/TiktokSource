package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b0m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C961210b0m {

    @SerializedName("serious_threshold")
    public final int LIZ;

    @SerializedName("x_second")
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C961210b0m) {
            return CheckNpe.checkEqual(((C961210b0m) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FpsConfig:%s,%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C961210b0m() {
        this(14, 10);
    }

    public C961210b0m(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
