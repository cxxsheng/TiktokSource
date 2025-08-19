package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cP6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1014730cP6 {
    public final String LIZ;
    public final AbstractC1015100cPh LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1014730cP6) {
            return CheckNpe.checkEqual(((C1014730cP6) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TrackModel:%s,%s", LIZ());
    }

    public C1014730cP6(AbstractC1015100cPh params, String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = eventName;
        this.LIZIZ = params;
    }
}
