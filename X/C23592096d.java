package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.096d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23592096d {

    @SerializedName("position")
    public int LIZ;

    @SerializedName("style")
    public int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C23592096d) {
            return CheckNpe.checkEqual(((C23592096d) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LPPEnableCleanModeAB$Config:%s,%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C23592096d() {
        this(1, 1);
    }

    public C23592096d(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
