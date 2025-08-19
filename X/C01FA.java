package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01FA, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01FA {
    public final Object[] LIZ() {
        return new Object[]{null, null, 0L};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01FA) {
            return CheckNpe.checkEqual(((C01FA) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IESGurdObserverAccessInfo:%s,%s,%s", LIZ());
    }
}
