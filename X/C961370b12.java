package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b12, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C961370b12 implements InterfaceC961310b0w {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C961370b12) {
            return CheckNpe.checkEqual(((C961370b12) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SchoolVideoState:%s", LIZ());
    }

    public C961370b12(boolean z) {
        this.LIZ = z;
    }
}
