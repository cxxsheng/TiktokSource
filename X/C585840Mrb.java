package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mrb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C585840Mrb {
    public final int LIZ;
    public final int LIZIZ = 0;
    public final Map<String, Object> LIZJ;
    public final Integer LIZLLL;
    public final Map<String, String> LJ;
    public final int LJFF;
    public final HashMap<String, String> LJI;
    public final Function2<? super Map<String, Object>, ? super String, Unit> LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C585840Mrb)) {
            return false;
        }
        C585840Mrb c585840Mrb = (C585840Mrb) obj;
        return this.LIZ == c585840Mrb.LIZ && this.LIZIZ == c585840Mrb.LIZIZ && Intrinsics.areEqual(this.LIZJ, c585840Mrb.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c585840Mrb.LIZLLL) && Intrinsics.areEqual(this.LJ, c585840Mrb.LJ) && this.LJFF == c585840Mrb.LJFF && Intrinsics.areEqual(this.LJI, c585840Mrb.LJI) && Intrinsics.areEqual(this.LJII, c585840Mrb.LJII);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        Map<String, Object> map = this.LIZJ;
        int iHashCode = (i + (map == null ? 0 : map.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Map<String, String> map2 = this.LJ;
        int iHashCode3 = (((iHashCode2 + (map2 == null ? 0 : map2.hashCode())) * 31) + this.LJFF) * 31;
        HashMap<String, String> map3 = this.LJI;
        int iHashCode4 = (iHashCode3 + (map3 == null ? 0 : map3.hashCode())) * 31;
        Function2<? super Map<String, Object>, ? super String, Unit> function2 = this.LJII;
        return iHashCode4 + (function2 != null ? function2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MallNetApplierExtraParams(pageNum=");
        sb.append(this.LIZ);
        sb.append(", cursor=");
        sb.append(this.LIZIZ);
        sb.append(", queryMap=");
        sb.append(this.LIZJ);
        sb.append(", initialTabId=");
        sb.append(this.LIZLLL);
        sb.append(", grassParams=");
        sb.append(this.LJ);
        sb.append(", backUpOffset=");
        sb.append(this.LJFF);
        sb.append(", refreshHomepageReqParams=");
        sb.append(this.LJI);
        sb.append(", extraParamsGetter=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C585840Mrb(int i, Map map, Integer num, Map map2, int i2, HashMap map3, Function2 function2) {
        this.LIZ = i;
        this.LIZJ = map;
        this.LIZLLL = num;
        this.LJ = map2;
        this.LJFF = i2;
        this.LJI = map3;
        this.LJII = function2;
    }
}
