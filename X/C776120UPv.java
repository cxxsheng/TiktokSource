package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UPv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C776120UPv {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final String LJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, Integer.valueOf(this.LIZLLL), this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C776120UPv) {
            return CheckNpe.checkEqual(((C776120UPv) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InferResult:%s,%s,%s,%s,%s", LIZ());
    }

    public C776120UPv(int i, int i2, String businessName, String businessVersion, String algorithmMsg) {
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        Intrinsics.checkNotNullParameter(businessVersion, "businessVersion");
        Intrinsics.checkNotNullParameter(algorithmMsg, "algorithmMsg");
        this.LIZ = i;
        this.LIZIZ = businessName;
        this.LIZJ = businessVersion;
        this.LIZLLL = i2;
        this.LJ = algorithmMsg;
    }
}
