package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01FB, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01FB {
    public final Object[] LIZ() {
        return new Object[]{null, null, 0L, 0L};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01FB) {
            return CheckNpe.checkEqual(((C01FB) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IESGurdObserverUpdateInfo:%s,%s,%s,%s", LIZ());
    }
}
