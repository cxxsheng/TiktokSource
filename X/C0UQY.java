package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UQY, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UQY {
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0UQY) {
            return CheckNpe.checkEqual(((C0UQY) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MiniGameStatusEvent:%s", LIZ());
    }

    public C0UQY(int i) {
        this.LIZ = i;
    }
}
