package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0vlA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1758770vlA {
    public Integer LIZ;
    public Integer LIZIZ;

    public C1758770vlA() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1758770vlA) {
            return CheckNpe.checkEqual(((C1758770vlA) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RootMeasureData:%s,%s", LIZ());
    }

    public C1758770vlA(int i) {
        this.LIZ = null;
        this.LIZIZ = null;
    }
}
