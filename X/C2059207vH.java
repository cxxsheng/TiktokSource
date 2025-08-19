package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07vH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2059207vH {
    public long LIZ = -1;
    public final long LIZIZ = -1;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2059207vH) {
            return CheckNpe.checkEqual(((C2059207vH) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AnnieDomReadyInfo:%s,%s", LIZ());
    }
}
