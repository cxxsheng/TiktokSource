package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.03od, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C998803od {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C998803od) {
            return CheckNpe.checkEqual(((C998803od) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HighPriorityDialogEvent:%s", LIZ());
    }

    public C998803od(boolean z) {
        this.LIZ = z;
    }
}
