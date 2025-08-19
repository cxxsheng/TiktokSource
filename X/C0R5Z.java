package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R5Z, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R5Z {
    public boolean LIZ;
    public final C0R5R LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0R5Z) {
            return CheckNpe.checkEqual(((C0R5Z) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StopVECameraRecordTask$VEStopState:%s,%s", LIZ());
    }

    public C0R5Z(C0R5R preStopPramas) {
        Intrinsics.checkNotNullParameter(preStopPramas, "preStopPramas");
        this.LIZ = false;
        this.LIZIZ = preStopPramas;
    }
}
