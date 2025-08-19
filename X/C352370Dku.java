package X;

import com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Dku, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C352370Dku {
    public final C357790Dte LIZ;
    public final DownLinkDataResponse LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C352370Dku) {
            return CheckNpe.checkEqual(((C352370Dku) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UplinkResponseInfo:%s,%s", LIZ());
    }

    public C352370Dku(C357790Dte c357790Dte, DownLinkDataResponse downLinkDataResponse) {
        this.LIZ = c357790Dte;
        this.LIZIZ = downLinkDataResponse;
    }
}
