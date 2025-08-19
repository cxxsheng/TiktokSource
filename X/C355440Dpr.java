package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dpr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C355440Dpr {
    public final C355500Dpx LIZ;
    public Integer LIZIZ;
    public final Integer LIZJ;
    public final Map<String, Object> LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C355440Dpr)) {
            return false;
        }
        C355440Dpr c355440Dpr = (C355440Dpr) obj;
        return Intrinsics.areEqual(this.LIZ, c355440Dpr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c355440Dpr.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c355440Dpr.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c355440Dpr.LIZLLL) && this.LJ == c355440Dpr.LJ && this.LJFF == c355440Dpr.LJFF;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Map<String, Object> map = this.LIZLLL;
        return ((((iHashCode3 + (map != null ? map.hashCode() : 0)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CheckInfo(checkPayStatusParams=");
        sb.append(this.LIZ);
        sb.append(", payCode=");
        sb.append(this.LIZIZ);
        sb.append(", orderPayType=");
        sb.append(this.LIZJ);
        sb.append(", payParams=");
        sb.append(this.LIZLLL);
        sb.append(", payWithWechatOrAlipay=");
        sb.append(this.LJ);
        sb.append(", isAppPay=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C355440Dpr(C355500Dpx checkPayStatusParams, Integer num, Integer num2, Map<String, ? extends Object> map, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(checkPayStatusParams, "checkPayStatusParams");
        this.LIZ = checkPayStatusParams;
        this.LIZIZ = num;
        this.LIZJ = num2;
        this.LIZLLL = map;
        this.LJ = z;
        this.LJFF = z2;
    }
}
