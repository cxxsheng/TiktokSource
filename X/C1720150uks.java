package X;

import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0uks, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1720150uks implements State {
    public final boolean a;
    public final boolean b;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.a), Boolean.valueOf(this.b)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1720150uks) {
            return CheckNpe.checkEqual(((C1720150uks) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StrangerBarState:%s,%s", LIZIZ());
    }

    public C1720150uks() {
        this(false, false);
    }

    public C1720150uks(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    public static C1720150uks LIZ(C1720150uks c1720150uks, boolean z, boolean z2, int i) {
        if ((i & 1) != 0) {
            z = c1720150uks.a;
        }
        if ((i & 2) != 0) {
            z2 = c1720150uks.b;
        }
        c1720150uks.getClass();
        return new C1720150uks(z, z2);
    }
}
