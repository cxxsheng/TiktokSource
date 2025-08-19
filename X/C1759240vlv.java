package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0vlv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1759240vlv {
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1759240vlv) {
            return CheckNpe.checkEqual(((C1759240vlv) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AvEvent:%s", LIZ());
    }

    static {
        new Object() { // from class: X.0vlw
        };
    }

    public C1759240vlv(int i) {
        this.LIZ = i;
    }
}
