package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0vlx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1759260vlx {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1759260vlx) {
            return CheckNpe.checkEqual(((C1759260vlx) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("INextRewardListener$RequestNextSuccessParam:%s", LIZ());
    }

    public C1759260vlx() {
        this(false);
    }

    public C1759260vlx(boolean z) {
        this.LIZ = z;
    }
}
