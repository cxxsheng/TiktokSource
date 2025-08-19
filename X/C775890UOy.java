package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UOy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C775890UOy {
    public final int LIZ;
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C775890UOy) {
            return CheckNpe.checkEqual(((C775890UOy) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Timer:%s,%s", LIZ());
    }

    public C775890UOy(int i, long j) {
        this.LIZ = i;
        this.LIZIZ = j;
    }
}
