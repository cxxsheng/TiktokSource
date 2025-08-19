package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.060J, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C060J {
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C060J) {
            return CheckNpe.checkEqual(((C060J) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("KeyboardViewModel$LiveInputData:%s", LIZ());
    }

    public C060J(int i) {
        this.LIZ = i;
    }
}
