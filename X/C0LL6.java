package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0LL6, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LL6 {
    public final String LIZ = "";
    public final String LIZIZ = "";
    public final String LIZJ = "";
    public final String LIZLLL = "";
    public final String LJ = "";

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0LL6) {
            return CheckNpe.checkEqual(((C0LL6) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RelatedReviewContent:%s,%s,%s,%s", LIZ());
    }
}
