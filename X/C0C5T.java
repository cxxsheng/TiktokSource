package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0C5T, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C5T {
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0C5T) {
            return CheckNpe.checkEqual(((C0C5T) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AudienceInteractChangedEvent:%s", LIZ());
    }

    public C0C5T(int i) {
        this.LIZ = i;
    }
}
