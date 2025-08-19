package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T4U, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T4U {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0T4U) {
            return CheckNpe.checkEqual(((C0T4U) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AnchorMobInfo:%s,%s", LIZJ());
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C0T4U(String anchorTypeReal, String anchorIdReal) {
        Intrinsics.checkNotNullParameter(anchorTypeReal, "anchorTypeReal");
        Intrinsics.checkNotNullParameter(anchorIdReal, "anchorIdReal");
        this.LIZ = anchorTypeReal;
        this.LIZIZ = anchorIdReal;
    }
}
