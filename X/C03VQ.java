package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.03VQ, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03VQ {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C03VQ) {
            return CheckNpe.checkEqual(((C03VQ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LongPressPanelStageChangeEvent:%s", LIZ());
    }

    public C03VQ(boolean z) {
        this.LIZ = z;
    }
}
