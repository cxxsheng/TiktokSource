package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b9g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C966730b9g {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final List<String> LJ;
    public final Integer LJFF;
    public final List<String> LJI;
    public final List<Map<String, String>> LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C966730b9g)) {
            return false;
        }
        C966730b9g c966730b9g = (C966730b9g) obj;
        return this.LIZ == c966730b9g.LIZ && this.LIZIZ == c966730b9g.LIZIZ && this.LIZJ == c966730b9g.LIZJ && this.LIZLLL == c966730b9g.LIZLLL && Intrinsics.areEqual(this.LJ, c966730b9g.LJ) && Intrinsics.areEqual(this.LJFF, c966730b9g.LJFF) && Intrinsics.areEqual(this.LJI, c966730b9g.LJI) && Intrinsics.areEqual(this.LJII, c966730b9g.LJII);
    }

    public final int hashCode() {
        int iHashCode = (((((((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + this.LJ.hashCode()) * 31;
        Integer num = this.LJFF;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        List<String> list = this.LJI;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<Map<String, String>> list2 = this.LJII;
        return iHashCode3 + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PrecacheSwitch(enable=");
        sb.append(this.LIZ);
        sb.append(", enableOnPoiPath=");
        sb.append(this.LIZIZ);
        sb.append(", enableOnLivePath=");
        sb.append(this.LIZJ);
        sb.append(", enableOnGoodsDetailPath=");
        sb.append(this.LIZLLL);
        sb.append(", allowList=");
        sb.append(this.LJ);
        sb.append(", validTime=");
        sb.append(this.LJFF);
        sb.append(", routerKeys=");
        sb.append(this.LJI);
        sb.append(", cacheBlockRulesList=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C966730b9g(boolean z, boolean z2, boolean z3, boolean z4, List<String> allowList, Integer num, List<String> list, List<? extends Map<String, String>> list2) {
        Intrinsics.checkNotNullParameter(allowList, "allowList");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = allowList;
        this.LJFF = num;
        this.LJI = list;
        this.LJII = list2;
    }
}
