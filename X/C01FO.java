package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01FO, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01FO {
    public final Object[] LIZ() {
        return new Object[]{null, null, null, null};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01FO) {
            return CheckNpe.checkEqual(((C01FO) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RectFootPointResult:%s,%s,%s,%s", LIZ());
    }
}
