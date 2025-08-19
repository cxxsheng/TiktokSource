package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b0T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C961020b0T {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C961020b0T) {
            return CheckNpe.checkEqual(((C961020b0T) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TabConfig:%s", LIZ());
    }

    public C961020b0T() {
        this(false);
    }

    public C961020b0T(boolean z) {
        this.LIZ = z;
    }
}
