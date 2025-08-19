package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0agC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C948450agC extends AbstractC948480agF {
    public final int LIZ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C948450agC) {
            return CheckNpe.checkEqual(((C948450agC) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DoubleIntLong$IntValue:%s", LIZJ());
    }

    public C948450agC(int i) {
        this.LIZ = i;
    }
}
