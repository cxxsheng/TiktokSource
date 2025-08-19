package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.14P1, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14P1 {
    public final int LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C14P1) {
            return CheckNpe.checkEqual(((C14P1) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FlexboxShrinkExpandHelper$ChildMeasureSpecParam:%s,%s", LIZ());
    }

    public C14P1(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
