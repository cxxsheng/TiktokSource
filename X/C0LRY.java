package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0LRY, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LRY implements InterfaceC534800KrT {
    public final boolean LIZ;
    public final int LIZIZ;

    public C0LRY() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0LRY) {
            return CheckNpe.checkEqual(((C0LRY) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MobC2EntrancePerformanceAction:%s,%s", LIZ());
    }

    public C0LRY(int i) {
        this.LIZ = false;
        this.LIZIZ = 0;
    }
}
