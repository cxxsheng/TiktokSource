package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Qlt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C684220Qlt {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C684220Qlt) {
            return CheckNpe.checkEqual(((C684220Qlt) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ScanDarkFlashLightStates:%s", LIZ());
    }

    public C684220Qlt(boolean z) {
        this.LIZ = z;
    }
}
