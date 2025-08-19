package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0tqv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1685460tqv implements InterfaceC534800KrT {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1685460tqv) {
            return CheckNpe.checkEqual(((C1685460tqv) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MuteSwitchEvent:%s", LIZ());
    }

    public C1685460tqv(boolean z) {
        this.LIZ = z;
    }
}
