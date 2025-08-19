package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1Bps, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2221211Bps {
    public final long LIZ;
    public final int LIZIZ;

    public C2221211Bps() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2221211Bps) {
            return CheckNpe.checkEqual(((C2221211Bps) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ChunkBlockIndexingInfo:%s,%s", LIZ());
    }

    public /* synthetic */ C2221211Bps(int i) {
        this(0L, 0);
    }

    public C2221211Bps(long j, int i) {
        this.LIZ = j;
        this.LIZIZ = i;
    }
}
