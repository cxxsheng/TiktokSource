package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0vlg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1759090vlg {
    public int LIZ;
    public int LIZIZ;

    public C1759090vlg() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1759090vlg) {
            return CheckNpe.checkEqual(((C1759090vlg) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MainTabStripScrollView$TabSizePair:%s,%s", LIZ());
    }

    public C1759090vlg(int i) {
        this.LIZ = 0;
        this.LIZIZ = 0;
    }
}
