package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01FR, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01FR {
    public final Object[] LIZ() {
        return new Object[]{null, null};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01FR) {
            return CheckNpe.checkEqual(((C01FR) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ForestPreloadOperation:%s,%s", LIZ());
    }
}
