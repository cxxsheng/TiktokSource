package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0GTL, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GTL {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0GTL) {
            return CheckNpe.checkEqual(((C0GTL) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AICreationCreateLoraPanelStateNew:%s", LIZ());
    }

    public C0GTL(boolean z) {
        this.LIZ = z;
    }
}
