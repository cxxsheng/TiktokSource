package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.10k4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19373310k4 {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19373310k4) {
            return CheckNpe.checkEqual(((C19373310k4) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UserViewUserActiveStatus:%s", LIZ());
    }

    public C19373310k4() {
        this(false);
    }

    public C19373310k4(boolean z) {
        this.LIZ = z;
    }
}
