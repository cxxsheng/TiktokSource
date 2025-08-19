package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b1G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C961510b1G {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C961510b1G) {
            return CheckNpe.checkEqual(((C961510b1G) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("XrMemberDisplayViewParams:%s", LIZ());
    }

    public C961510b1G() {
        this(false);
    }

    public C961510b1G(boolean z) {
        this.LIZ = z;
    }
}
