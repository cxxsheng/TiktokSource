package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01z9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C554401z9 {
    public final String LIZ;
    public final String LIZIZ;

    public C554401z9() {
        this(null, 3);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C554401z9) {
            return CheckNpe.checkEqual(((C554401z9) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RefreshChangedParams:%s,%s", LIZ());
    }

    public C554401z9(String eventName, int i) {
        eventName = (i & 1) != 0 ? "" : eventName;
        String data = (i & 2) == 0 ? null : "";
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = eventName;
        this.LIZIZ = data;
    }
}
