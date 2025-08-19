package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.052H, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C052H {
    public final String LIZ;
    public final Map<String, String> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C052H) {
            return CheckNpe.checkEqual(((C052H) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DraggableLogParams:%s,%s", LIZ());
    }

    public C052H(String eventName, Map<String, String> extra) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ = eventName;
        this.LIZIZ = extra;
    }
}
