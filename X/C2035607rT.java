package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07rT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2035607rT {
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2035607rT) {
            return CheckNpe.checkEqual(((C2035607rT) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RTChorusSentenceEvent:%s", LIZ());
    }

    public C2035607rT() {
        this(0);
    }

    public C2035607rT(int i) {
        this.LIZ = i;
    }
}
