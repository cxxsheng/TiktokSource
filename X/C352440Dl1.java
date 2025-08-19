package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dl1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C352440Dl1 {
    public final C353840DnH LIZ;
    public final int LIZIZ;
    public final Integer LIZJ;
    public final String LIZLLL;
    public final Map<String, Object> LJ;
    public final Boolean LJFF;
    public final Boolean LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C352440Dl1)) {
            return false;
        }
        C352440Dl1 c352440Dl1 = (C352440Dl1) obj;
        return Intrinsics.areEqual(this.LIZ, c352440Dl1.LIZ) && this.LIZIZ == c352440Dl1.LIZIZ && Intrinsics.areEqual(this.LIZJ, c352440Dl1.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c352440Dl1.LIZLLL) && Intrinsics.areEqual(this.LJ, c352440Dl1.LJ) && Intrinsics.areEqual(this.LJFF, c352440Dl1.LJFF) && Intrinsics.areEqual(this.LJI, c352440Dl1.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31;
        Integer num = this.LIZJ;
        int iHashCode2 = (((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31;
        Map<String, Object> map = this.LJ;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        Boolean bool = this.LJFF;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LJI;
        return iHashCode4 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CheckParams(checkPayStatusWrapper=");
        sb.append(this.LIZ);
        sb.append(", payCode=");
        sb.append(this.LIZIZ);
        sb.append(", orderPayType=");
        sb.append(this.LIZJ);
        sb.append(", status=");
        sb.append(this.LIZLLL);
        sb.append(", payParams=");
        sb.append(this.LJ);
        sb.append(", payWidthWechatOrAlipay=");
        sb.append(this.LJFF);
        sb.append(", isAppPay=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C352440Dl1(C353840DnH checkPayStatusWrapper, int i, Integer num, String status, Map<String, ? extends Object> map, Boolean bool, Boolean bool2) {
        Intrinsics.checkNotNullParameter(checkPayStatusWrapper, "checkPayStatusWrapper");
        Intrinsics.checkNotNullParameter(status, "status");
        this.LIZ = checkPayStatusWrapper;
        this.LIZIZ = i;
        this.LIZJ = num;
        this.LIZLLL = status;
        this.LJ = map;
        this.LJFF = bool;
        this.LJI = bool2;
    }
}
