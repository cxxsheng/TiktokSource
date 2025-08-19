package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01hD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C443201hD {

    @SerializedName("use")
    public final boolean LIZ;

    @SerializedName("androidOsVersionThreshold")
    public final int LIZIZ;

    @SerializedName("androidScoreThreshold")
    public final float LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C443201hD) {
            return CheckNpe.checkEqual(((C443201hD) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FlameAnimDowngradeConfig:%s,%s,%s", LIZ());
    }

    public C443201hD() {
        this(true, 0, 0.0f);
    }

    public C443201hD(boolean z, int i, float f) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = f;
    }
}
