package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0oA5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1466700oA5 {
    public boolean LIZ;
    public boolean LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1466700oA5) {
            return CheckNpe.checkEqual(((C1466700oA5) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SimplePanelStateDispatchService$PanelStateType:%s,%s", LIZIZ());
    }

    public C1466700oA5() {
        this(false, true);
    }

    public C1466700oA5(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }

    public static C1466700oA5 LIZ(C1466700oA5 c1466700oA5, boolean z, boolean z2, int i) {
        if ((i & 1) != 0) {
            z = c1466700oA5.LIZ;
        }
        if ((i & 2) != 0) {
            z2 = c1466700oA5.LIZIZ;
        }
        c1466700oA5.getClass();
        return new C1466700oA5(z, z2);
    }
}
