package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ugl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1717600ugl {
    public final boolean LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1717600ugl) {
            return CheckNpe.checkEqual(((C1717600ugl) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InputViewReadyCondition:%s,%s", LIZ());
    }

    public C1717600ugl(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
