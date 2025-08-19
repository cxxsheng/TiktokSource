package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0IQy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C470650IQy {
    public final long LIZ;
    public int LIZIZ = 1;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C470650IQy) {
            return CheckNpe.checkEqual(((C470650IQy) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CurrentVersionShowTimes:%s,%s", LIZ());
    }

    public C470650IQy(long j) {
        this.LIZ = j;
    }
}
