package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0IQZ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IQZ {
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0IQZ) {
            return CheckNpe.checkEqual(((C0IQZ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MateObdShowEvent:%s", LIZ());
    }

    public C0IQZ(int i) {
        this.LIZ = i;
    }
}
