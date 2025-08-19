package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0lab, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1367820lab {
    public final boolean LIZ;
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1367820lab) {
            return CheckNpe.checkEqual(((C1367820lab) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PanelShowData:%s,%s", LIZ());
    }

    public C1367820lab(boolean z, long j) {
        this.LIZ = z;
        this.LIZIZ = j;
    }
}
