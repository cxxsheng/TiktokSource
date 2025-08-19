package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Hyx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C463000Hyx {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C463000Hyx) {
            return CheckNpe.checkEqual(((C463000Hyx) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BusinessIconConfig:%s", LIZ());
    }

    public C463000Hyx() {
        this(true);
    }

    public C463000Hyx(boolean z) {
        this.LIZ = z;
    }
}
