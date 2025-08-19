package X;

import com.bytedance.android.live.recharge.platform.business.model.exchange.IExchangeResultRevenueInfo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17mF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21170417mF {
    public final int LIZ;
    public final Throwable LIZIZ;
    public final Integer LIZJ;
    public final String LIZLLL;
    public final long LJ;
    public final IExchangeResultRevenueInfo LJFF;
    public final InterfaceC21185817oj LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21170417mF)) {
            return false;
        }
        C21170417mF c21170417mF = (C21170417mF) obj;
        return this.LIZ == c21170417mF.LIZ && Intrinsics.areEqual(this.LIZIZ, c21170417mF.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c21170417mF.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c21170417mF.LIZLLL) && this.LJ == c21170417mF.LJ && Intrinsics.areEqual(this.LJFF, c21170417mF.LJFF) && Intrinsics.areEqual(this.LJI, c21170417mF.LJI);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Throwable th = this.LIZIZ;
        int iHashCode = (i + (th == null ? 0 : th.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode3 = str == null ? 0 : str.hashCode();
        long j = this.LJ;
        int i2 = (((iHashCode2 + iHashCode3) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        IExchangeResultRevenueInfo iExchangeResultRevenueInfo = this.LJFF;
        int iHashCode4 = (i2 + (iExchangeResultRevenueInfo == null ? 0 : iExchangeResultRevenueInfo.hashCode())) * 31;
        InterfaceC21185817oj interfaceC21185817oj = this.LJI;
        return iHashCode4 + (interfaceC21185817oj != null ? interfaceC21185817oj.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StateBean(status=");
        sb.append(this.LIZ);
        sb.append(", message=");
        sb.append(this.LIZIZ);
        sb.append(", rebateCoin=");
        sb.append(this.LIZJ);
        sb.append(", rebateMessage=");
        sb.append(this.LIZLLL);
        sb.append(", diamond=");
        sb.append(this.LJ);
        sb.append(", exchangeMarketData=");
        sb.append(this.LJFF);
        sb.append(", listener=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C21170417mF(int i, Throwable th, Integer num, String str, long j, InterfaceC21185817oj interfaceC21185817oj, int i2) {
        th = (i2 & 2) != 0 ? null : th;
        num = (i2 & 4) != 0 ? 0 : num;
        str = (i2 & 8) != 0 ? null : str;
        j = (i2 & 16) != 0 ? 0L : j;
        interfaceC21185817oj = (i2 & 64) != 0 ? null : interfaceC21185817oj;
        this.LIZ = i;
        this.LIZIZ = th;
        this.LIZJ = num;
        this.LIZLLL = str;
        this.LJ = j;
        this.LJFF = null;
        this.LJI = interfaceC21185817oj;
    }
}
