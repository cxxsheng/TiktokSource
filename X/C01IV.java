package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01IV, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01IV {

    @SerializedName("featureOn")
    public final boolean LIZ;

    @SerializedName("x")
    public final int LIZIZ;

    @SerializedName("y")
    public final int LIZJ;

    @SerializedName("expireInterval")
    public final long LIZLLL;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01IV) {
            return CheckNpe.checkEqual(((C01IV) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TTSBubbleRateSwitchConfig:%s,%s,%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public C01IV() {
        this(false, 1, 3, 604800L);
    }

    public C01IV(boolean z, int i, int i2, long j) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = j;
    }
}
