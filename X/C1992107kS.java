package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07kS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1992107kS {
    public final long LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1992107kS) {
            return CheckNpe.checkEqual(((C1992107kS) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ResPreHandler$LoadPerfParams:%s,%s", LIZ());
    }

    public C1992107kS(long j, int i) {
        this.LIZ = j;
        this.LIZIZ = i;
    }
}
