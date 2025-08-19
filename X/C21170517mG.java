package X;

import com.bytedance.android.live.recharge.platform.business.model.exchange.IExchangeResultRevenueInfo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17mG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21170517mG {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final String LJFF;
    public final String LJI;
    public final IExchangeResultRevenueInfo LJII;

    public C21170517mG() {
        this(null, 0, null, null, 0, null, null, null, 255);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21170517mG)) {
            return false;
        }
        C21170517mG c21170517mG = (C21170517mG) obj;
        return Intrinsics.areEqual(this.LIZ, c21170517mG.LIZ) && this.LIZIZ == c21170517mG.LIZIZ && Intrinsics.areEqual(this.LIZJ, c21170517mG.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c21170517mG.LIZLLL) && this.LJ == c21170517mG.LJ && Intrinsics.areEqual(this.LJFF, c21170517mG.LJFF) && Intrinsics.areEqual(this.LJI, c21170517mG.LJI) && Intrinsics.areEqual(this.LJII, c21170517mG.LJII);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31;
        IExchangeResultRevenueInfo iExchangeResultRevenueInfo = this.LJII;
        return iHashCode + (iExchangeResultRevenueInfo == null ? 0 : iExchangeResultRevenueInfo.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExchangeResult(orderId=");
        sb.append(this.LIZ);
        sb.append(", userType=");
        sb.append(this.LIZIZ);
        sb.append(", prompt=");
        sb.append(this.LIZJ);
        sb.append(", promptBody=");
        sb.append(this.LIZLLL);
        sb.append(", rebateAmount=");
        sb.append(this.LJ);
        sb.append(", rebateMessage=");
        sb.append(this.LJFF);
        sb.append(", source=");
        sb.append(this.LJI);
        sb.append(", exchangeMarketData=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C21170517mG(String orderId, int i, String prompt, String promptBody, int i2, String rebateMessage, String source, IExchangeResultRevenueInfo iExchangeResultRevenueInfo, int i3) {
        orderId = (i3 & 1) != 0 ? "" : orderId;
        i = (i3 & 2) != 0 ? 0 : i;
        prompt = (i3 & 4) != 0 ? "" : prompt;
        promptBody = (i3 & 8) != 0 ? "" : promptBody;
        i2 = (i3 & 16) != 0 ? 0 : i2;
        rebateMessage = (i3 & 32) != 0 ? "" : rebateMessage;
        source = (i3 & 64) != 0 ? "" : source;
        iExchangeResultRevenueInfo = (i3 & 128) != 0 ? null : iExchangeResultRevenueInfo;
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        Intrinsics.checkNotNullParameter(promptBody, "promptBody");
        Intrinsics.checkNotNullParameter(rebateMessage, "rebateMessage");
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = orderId;
        this.LIZIZ = i;
        this.LIZJ = prompt;
        this.LIZLLL = promptBody;
        this.LJ = i2;
        this.LJFF = rebateMessage;
        this.LJI = source;
        this.LJII = iExchangeResultRevenueInfo;
    }
}
