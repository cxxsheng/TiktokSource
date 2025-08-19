package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.06GI, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06GI extends C1528505rs {
    public int LIZ = 1;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C06GI) {
            return CheckNpe.checkEqual(((C06GI) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SignalStatusEvent:%s", LIZ());
    }
}
