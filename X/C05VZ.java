package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.05VZ, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05VZ {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C05VZ) {
            return CheckNpe.checkEqual(((C05VZ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InfiniChangeMusicBottomBarState:%s", LIZ());
    }

    public C05VZ(boolean z) {
        this.LIZ = z;
    }
}
