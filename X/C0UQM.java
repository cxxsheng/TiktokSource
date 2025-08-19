package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UQM, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UQM {
    public final boolean LIZ;

    public C0UQM() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0UQM) {
            return CheckNpe.checkEqual(((C0UQM) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VideoPlayer$Configure:%s", LIZ());
    }

    public C0UQM(int i) {
        this.LIZ = true;
    }
}
