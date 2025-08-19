package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UPZ, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UPZ {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0UPZ) {
            return CheckNpe.checkEqual(((C0UPZ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LivePreviewPlayerOptConfig:%s", LIZ());
    }

    public C0UPZ() {
        this(false);
    }

    public C0UPZ(boolean z) {
        this.LIZ = z;
    }
}
