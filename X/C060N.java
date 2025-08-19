package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.060N, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C060N extends C1528505rs {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C060N) {
            return CheckNpe.checkEqual(((C060N) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GameClearScreenEvent:%s", LIZ());
    }

    public C060N(boolean z) {
        this.LIZ = z;
    }
}
