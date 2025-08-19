package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0FyY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C411790FyY implements C039G {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C411790FyY) {
            return CheckNpe.checkEqual(((C411790FyY) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HandleHasMorePayload:%s", LIZ());
    }

    public C411790FyY(boolean z) {
        this.LIZ = z;
    }
}
