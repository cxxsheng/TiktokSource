package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0y5W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1848270y5W extends AbstractC1848280y5X {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1848270y5W) {
            return CheckNpe.checkEqual(((C1848270y5W) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UserActivePrivacyEvent$StatusIconAnimation:%s", LIZ());
    }

    public C1848270y5W(boolean z) {
        this.LIZ = z;
    }
}
