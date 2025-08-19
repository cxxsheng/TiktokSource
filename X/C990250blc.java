package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0blc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C990250blc {
    public final boolean LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C990250blc) {
            return CheckNpe.checkEqual(((C990250blc) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LocationBottomBarEvent:%s,%s", LIZ());
    }

    public C990250blc() {
        this(false, false);
    }

    public C990250blc(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
