package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01FI, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01FI {
    public final Object[] LIZ() {
        return new Object[]{false, false, false, false};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01FI) {
            return CheckNpe.checkEqual(((C01FI) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RedPacketFeatureSet:%s,%s,%s,%s", LIZ());
    }
}
