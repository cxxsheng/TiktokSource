package X;

import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.shopping.orderlist.search.starter.OrderSearchResultParams;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dzv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C361680Dzv {
    public boolean LIZ;
    public boolean LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public OrderSearchResultParams LJ;
    public C0E00 LJFF;
    public final Map<String, IECJsEventSubscriber> LJI;

    public C361680Dzv() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C361680Dzv)) {
            return false;
        }
        C361680Dzv c361680Dzv = (C361680Dzv) obj;
        return this.LIZ == c361680Dzv.LIZ && this.LIZIZ == c361680Dzv.LIZIZ && Intrinsics.areEqual(this.LIZJ, c361680Dzv.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c361680Dzv.LIZLLL) && Intrinsics.areEqual(this.LJ, c361680Dzv.LJ) && Intrinsics.areEqual(this.LJFF, c361680Dzv.LJFF) && Intrinsics.areEqual(this.LJI, c361680Dzv.LJI);
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        String str = this.LIZJ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        OrderSearchResultParams orderSearchResultParams = this.LJ;
        int iHashCode3 = (iHashCode2 + (orderSearchResultParams == null ? 0 : orderSearchResultParams.hashCode())) * 31;
        C0E00 c0e00 = this.LJFF;
        return ((iHashCode3 + (c0e00 != null ? c0e00.hashCode() : 0)) * 31) + this.LJI.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OrderSearchResultStaticState(isActivityReload=");
        sb.append(this.LIZ);
        sb.append(", isFirstEnter=");
        sb.append(this.LIZIZ);
        sb.append(", sessionId=");
        sb.append(this.LIZJ);
        sb.append(", logId=");
        sb.append(this.LIZLLL);
        sb.append(", orderSearchParams=");
        sb.append(this.LJ);
        sb.append(", queryCacheInfo=");
        sb.append(this.LJFF);
        sb.append(", selfRegisterJsSubscriber=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C361680Dzv(Object obj) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.LIZ = false;
        this.LIZIZ = true;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = linkedHashMap;
    }
}
