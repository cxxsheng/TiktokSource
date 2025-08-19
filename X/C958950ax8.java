package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ax8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C958950ax8 {
    public final long LIZ = 0;
    public final long LIZIZ = 0;
    public final long LIZJ = 0;
    public long LIZLLL = 0;
    public final long LJ = 0;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Long.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C958950ax8) {
            return CheckNpe.checkEqual(((C958950ax8) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GiftEventTime:%s,%s,%s,%s,%s", LIZ());
    }
}
