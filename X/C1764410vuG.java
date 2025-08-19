package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0vuG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1764410vuG extends AbstractC1764420vuH {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1764410vuG) {
            return CheckNpe.checkEqual(((C1764410vuG) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VERecordPreInitManager$State$HardEncoderInitState:%s", LIZ());
    }

    public C1764410vuG(boolean z) {
        this.LIZ = z;
    }
}
