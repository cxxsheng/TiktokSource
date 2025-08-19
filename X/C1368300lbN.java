package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lbN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1368300lbN {
    public final C1368260lbJ LIZ;
    public final boolean LIZIZ;

    public /* synthetic */ C1368300lbN() {
        throw null;
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1368300lbN) {
            return CheckNpe.checkEqual(((C1368300lbN) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FilterDataResponse:%s,%s", LIZ());
    }

    public C1368300lbN(C1368260lbJ data, boolean z) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = data;
        this.LIZIZ = z;
    }
}
