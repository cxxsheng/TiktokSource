package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ftN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1148820ftN {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public C1148820ftN() {
        this(null, 7);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1148820ftN) {
            return CheckNpe.checkEqual(((C1148820ftN) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ExchangeCommonLog:%s,%s,%s", LIZ());
    }

    public C1148820ftN(String exchangeReason, int i) {
        exchangeReason = (i & 1) != 0 ? "" : exchangeReason;
        String eventModule = (i & 2) == 0 ? null : "";
        String popupType = (i & 4) != 0 ? "insufficient_balance_popup" : null;
        Intrinsics.checkNotNullParameter(exchangeReason, "exchangeReason");
        Intrinsics.checkNotNullParameter(eventModule, "eventModule");
        Intrinsics.checkNotNullParameter(popupType, "popupType");
        this.LIZ = exchangeReason;
        this.LIZIZ = eventModule;
        this.LIZJ = popupType;
    }
}
