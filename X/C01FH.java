package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01FH, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01FH {
    public final Object[] LIZ() {
        return new Object[]{0L, 0L, 0L};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01FH) {
            return CheckNpe.checkEqual(((C01FH) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SseOverheadInfo:%s,%s,%s", LIZ());
    }
}
