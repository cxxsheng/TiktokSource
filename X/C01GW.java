package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01GW, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01GW {
    public final String LIZ;
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01GW) {
            return CheckNpe.checkEqual(((C01GW) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PaidLinkMicAddPriceState:%s,%s", LIZ());
    }

    public C01GW() {
        this("", 0L);
    }

    public C01GW(String addPriceUserId, long j) {
        Intrinsics.checkNotNullParameter(addPriceUserId, "addPriceUserId");
        this.LIZ = addPriceUserId;
        this.LIZIZ = j;
    }
}
