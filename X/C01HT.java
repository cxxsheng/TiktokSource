package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01HT, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01HT {
    public final long LIZ;
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01HT) {
            return CheckNpe.checkEqual(((C01HT) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SecSdkConfig:%s,%s", LIZ());
    }

    public C01HT(long j, long j2) {
        this.LIZ = j;
        this.LIZIZ = j2;
    }
}
