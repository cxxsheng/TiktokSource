package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01FK, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01FK {
    public final Object[] LIZ() {
        return new Object[]{false};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01FK) {
            return CheckNpe.checkEqual(((C01FK) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MainChainResultData:%s", LIZ());
    }
}
