package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0axN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959100axN {
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C959100axN) {
            return CheckNpe.checkEqual(((C959100axN) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DotState:%s", LIZ());
    }

    public C959100axN() {
        this(0);
    }

    public C959100axN(int i) {
        this.LIZ = i;
    }
}
