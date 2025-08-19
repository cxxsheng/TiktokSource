package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.058E, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C058E {
    public final String LIZ;
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C058E) {
            return CheckNpe.checkEqual(((C058E) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DebugLogMgr$LogItem:%s,%s", LIZ());
    }

    public C058E(String log, long j) {
        Intrinsics.checkNotNullParameter(log, "log");
        this.LIZ = log;
        this.LIZIZ = j;
    }
}
