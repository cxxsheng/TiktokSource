package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01FN, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01FN {
    public static Object[] LIZ() {
        return new Object[]{null, Boolean.FALSE};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01FN)) {
            return false;
        }
        obj.getClass();
        return CheckNpe.checkEqual(LIZ(), LIZ());
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BaseSearchBottomBarState:%s,%s", LIZ());
    }
}
