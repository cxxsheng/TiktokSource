package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.02u8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C778102u8 {
    public final boolean LIZ = false;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C778102u8) {
            return CheckNpe.checkEqual(((C778102u8) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ByteSyncModuleConfig:%s", LIZ());
    }
}
