package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01F5, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01F5 {
    public static Object[] LIZ() {
        return new Object[]{0, null, 0};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01F5)) {
            return false;
        }
        obj.getClass();
        return CheckNpe.checkEqual(LIZ(), LIZ());
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ECHybridListPreloadNativeCard:%s,%s,%s", LIZ());
    }
}
