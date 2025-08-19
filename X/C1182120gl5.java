package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0gl5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1182120gl5 {
    public final long LIZ = 16;
    public final long LIZIZ = 30;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1182120gl5) {
            return CheckNpe.checkEqual(((C1182120gl5) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DoFrameBalancer$Threshold:%s,%s", LIZ());
    }
}
