package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SLb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C723920SLb {
    public final boolean LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C723920SLb) {
            return CheckNpe.checkEqual(((C723920SLb) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UpdateRotateEvent:%s,%s", LIZ());
    }

    public C723920SLb(boolean z, String degree) {
        Intrinsics.checkNotNullParameter(degree, "degree");
        this.LIZ = z;
        this.LIZIZ = degree;
    }
}
