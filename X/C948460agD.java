package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0agD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C948460agD extends AbstractC948480agF {
    public final double LIZ;

    public final Object[] LIZJ() {
        return new Object[]{Double.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C948460agD) {
            return CheckNpe.checkEqual(((C948460agD) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DoubleIntLong$DoubleValue:%s", LIZJ());
    }

    public C948460agD(double d) {
        this.LIZ = d;
    }
}
