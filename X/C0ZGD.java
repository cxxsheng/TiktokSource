package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ZGD, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZGD {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0ZGD) {
            return CheckNpe.checkEqual(((C0ZGD) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LynxEnvModuleConfig:%s", LIZ());
    }

    public C0ZGD() {
        this(false);
    }

    public C0ZGD(boolean z) {
        this.LIZ = z;
    }
}
