package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0dVD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1056960dVD extends AbstractC1056970dVE {
    public final boolean LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1056960dVD) {
            return CheckNpe.checkEqual(((C1056960dVD) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommentPageEvent$FullScreenChangeEvent:%s,%s", LIZ());
    }

    public C1056960dVD(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
