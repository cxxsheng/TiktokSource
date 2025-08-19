package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0aTk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C940730aTk {
    public final long LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C940730aTk) {
            return CheckNpe.checkEqual(((C940730aTk) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ReserveEvent:%s,%s", LIZ());
    }

    public C940730aTk(long j, boolean z) {
        this.LIZ = j;
        this.LIZIZ = z;
    }
}
