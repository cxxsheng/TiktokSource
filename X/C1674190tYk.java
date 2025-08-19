package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0tYk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1674190tYk {
    public final long LIZ;
    public long LIZIZ = 0;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1674190tYk) {
            return CheckNpe.checkEqual(((C1674190tYk) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AlienCardTemplateMonitor$RecordTimeEntity:%s,%s", LIZ());
    }

    public C1674190tYk(long j) {
        this.LIZ = j;
    }
}
