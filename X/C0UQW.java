package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UQW, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UQW {
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0UQW) {
            return CheckNpe.checkEqual(((C0UQW) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MiniAppStatusEvent:%s", LIZ());
    }

    public C0UQW(int i) {
        this.LIZ = i;
    }
}
