package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17nU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21178117nU {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final String LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ, Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21178117nU) {
            return CheckNpe.checkEqual(((C21178117nU) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IncomeExchangeResult:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C21178117nU(String exchangeSessionId, int i, String exchangeType, int i2, int i3, String errorMsg) {
        Intrinsics.checkNotNullParameter(exchangeSessionId, "exchangeSessionId");
        Intrinsics.checkNotNullParameter(exchangeType, "exchangeType");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        this.LIZ = exchangeSessionId;
        this.LIZIZ = i;
        this.LIZJ = exchangeType;
        this.LIZLLL = i2;
        this.LJ = i3;
        this.LJFF = errorMsg;
    }
}
