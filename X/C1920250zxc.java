package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0zxc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1920250zxc implements InterfaceC2384161IEp {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1920250zxc) {
            return CheckNpe.checkEqual(((C1920250zxc) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PadPackState$GiveUpRound:%s", LIZ());
    }

    public C1920250zxc(boolean z) {
        this.LIZ = z;
    }
}
