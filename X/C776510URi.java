package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0URi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C776510URi {
    public final boolean LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C776510URi) {
            return CheckNpe.checkEqual(((C776510URi) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("INetworkModule$ResultExtra:%s,%s", LIZ());
    }

    public C776510URi(boolean z, int i) {
        this.LIZ = z;
        this.LIZIZ = i;
    }
}
