package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0vl1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1758680vl1 {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1758680vl1) {
            return CheckNpe.checkEqual(((C1758680vl1) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BadgeAnimationConfig:%s", LIZ());
    }

    public C1758680vl1() {
        this(false);
    }

    public C1758680vl1(boolean z) {
        this.LIZ = z;
    }
}
