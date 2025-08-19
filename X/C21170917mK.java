package X;

import com.bytedance.android.live.recharge.platform.service.IExchangeService;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17mK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21170917mK {
    public final AbstractC21156117jw LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final IExchangeService.ExchangeApiType LJ;
    public final String LJFF;
    public final boolean LJI;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), this.LJ, this.LJFF, Boolean.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21170917mK) {
            return CheckNpe.checkEqual(((C21170917mK) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IExchangeService$ExchangeParams:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C21170917mK(AbstractC21156117jw deal, IExchangeService.ExchangeApiType exchangeType, String ugExchangeVersion, boolean z, int i) {
        ugExchangeVersion = (i & 32) != 0 ? "" : ugExchangeVersion;
        z = (i & 64) != 0 ? true : z;
        Intrinsics.checkNotNullParameter(deal, "deal");
        Intrinsics.checkNotNullParameter(exchangeType, "exchangeType");
        Intrinsics.checkNotNullParameter(ugExchangeVersion, "ugExchangeVersion");
        this.LIZ = deal;
        this.LIZIZ = 0;
        this.LIZJ = 0;
        this.LIZLLL = 0;
        this.LJ = exchangeType;
        this.LJFF = ugExchangeVersion;
        this.LJI = z;
    }
}
