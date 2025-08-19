package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b0Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C960990b0Q {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C960990b0Q) {
            return CheckNpe.checkEqual(((C960990b0Q) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RenderEventParams:%s", LIZ());
    }

    public C960990b0Q() {
        this(false);
    }

    public C960990b0Q(boolean z) {
        this.LIZ = z;
    }
}
