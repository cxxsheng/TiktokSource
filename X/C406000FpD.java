package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0FpD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C406000FpD {
    public final long LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C406000FpD) {
            return CheckNpe.checkEqual(((C406000FpD) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OptionStartInfo:%s,%s", LIZ());
    }

    public C406000FpD(long j, int i) {
        this.LIZ = j;
        this.LIZIZ = i;
    }
}
