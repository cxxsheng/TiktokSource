package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.06oF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1760806oF {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1760806oF) {
            return CheckNpe.checkEqual(((C1760806oF) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShowCarnivalTrayContentEvent:%s", LIZ());
    }

    public C1760806oF(boolean z) {
        this.LIZ = z;
    }
}
