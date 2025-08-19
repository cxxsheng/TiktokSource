package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0PI6, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PI6 {
    public final boolean LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0PI6) {
            return CheckNpe.checkEqual(((C0PI6) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CloudGameFloatViewHelper$State:%s,%s", LIZ());
    }

    public C0PI6(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
