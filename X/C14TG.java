package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.14TG, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14TG {
    public final boolean LIZ;
    public final long LIZIZ;
    public final long LIZJ;

    public C14TG() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C14TG) {
            return CheckNpe.checkEqual(((C14TG) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImExceptionMonitor$ReceiveMsgState:%s,%s,%s", LIZ());
    }

    public /* synthetic */ C14TG(int i) {
        this(false, 0L, 0L);
    }

    public C14TG(boolean z, long j, long j2) {
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = j2;
    }
}
