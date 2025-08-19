package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.09FF, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09FF {
    public final long LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C09FF) {
            return CheckNpe.checkEqual(((C09FF) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PadMLWatchHistoryRequestParams:%s,%s", LIZ());
    }

    public C09FF(long j, int i) {
        this.LIZ = j;
        this.LIZIZ = i;
    }
}
