package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cN4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1013470cN4 {
    public final List<C1005970cAy> LIZ;
    public final Map<String, Object> LIZIZ;
    public final Map<String, Object> LIZJ;
    public final String LIZLLL;
    public final InterfaceC1021480cZz LJ;
    public final boolean LJFF;
    public final List<C964830b6c> LJI;
    public final InterfaceC1005380cA1 LJII;
    public final C968590bCg LJIIIIZZ;
    public final String LJIIIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1013470cN4() {
        this(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, false, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 1023);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1013470cN4)) {
            return false;
        }
        C1013470cN4 c1013470cN4 = (C1013470cN4) obj;
        return Intrinsics.areEqual(this.LIZ, c1013470cN4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1013470cN4.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1013470cN4.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1013470cN4.LIZLLL) && Intrinsics.areEqual(this.LJ, c1013470cN4.LJ) && this.LJFF == c1013470cN4.LJFF && Intrinsics.areEqual(this.LJI, c1013470cN4.LJI) && Intrinsics.areEqual(this.LJII, c1013470cN4.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1013470cN4.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1013470cN4.LJIIIZ);
    }

    public final int hashCode() {
        List<C1005970cAy> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Map<String, Object> map = this.LIZIZ;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, Object> map2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (map2 == null ? 0 : map2.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        InterfaceC1021480cZz interfaceC1021480cZz = this.LJ;
        int iHashCode5 = (((iHashCode4 + (interfaceC1021480cZz == null ? 0 : interfaceC1021480cZz.hashCode())) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        List<C964830b6c> list2 = this.LJI;
        int iHashCode6 = (iHashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
        InterfaceC1005380cA1 interfaceC1005380cA1 = this.LJII;
        int iHashCode7 = (iHashCode6 + (interfaceC1005380cA1 == null ? 0 : interfaceC1005380cA1.hashCode())) * 31;
        C968590bCg c968590bCg = this.LJIIIIZZ;
        int iHashCode8 = (iHashCode7 + (c968590bCg == null ? 0 : c968590bCg.hashCode())) * 31;
        String str2 = this.LJIIIZ;
        return iHashCode8 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RequestExtra(scenes=");
        sb.append(this.LIZ);
        sb.append(", triggerExtra=");
        sb.append(this.LIZIZ);
        sb.append(", reqParams=");
        sb.append(this.LIZJ);
        sb.append(", eventVersion=");
        sb.append(this.LIZLLL);
        sb.append(", requestListener=");
        sb.append(this.LJ);
        sb.append(", isFromRetry=");
        sb.append(this.LJFF);
        sb.append(", verifyParams=");
        sb.append(this.LJI);
        sb.append(", requestContext=");
        sb.append(this.LJII);
        sb.append(", delayRequestBubbleMsg=");
        sb.append(this.LJIIIIZZ);
        sb.append(", bizSource=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static C1013470cN4 LIZ(C1013470cN4 c1013470cN4, List list) {
        Map<String, Object> map = c1013470cN4.LIZIZ;
        Map<String, Object> map2 = c1013470cN4.LIZJ;
        String str = c1013470cN4.LIZLLL;
        InterfaceC1021480cZz interfaceC1021480cZz = c1013470cN4.LJ;
        boolean z = c1013470cN4.LJFF;
        List<C964830b6c> list2 = c1013470cN4.LJI;
        InterfaceC1005380cA1 interfaceC1005380cA1 = c1013470cN4.LJII;
        C968590bCg c968590bCg = c1013470cN4.LJIIIIZZ;
        String str2 = c1013470cN4.LJIIIZ;
        c1013470cN4.getClass();
        return new C1013470cN4(list, map, map2, str, interfaceC1021480cZz, z, list2, interfaceC1005380cA1, c968590bCg, str2);
    }

    public C1013470cN4(List<C1005970cAy> list, Map<String, ? extends Object> map, Map<String, ? extends Object> map2, String str, InterfaceC1021480cZz interfaceC1021480cZz, boolean z, List<C964830b6c> list2, InterfaceC1005380cA1 interfaceC1005380cA1, C968590bCg c968590bCg, String str2) {
        this.LIZ = list;
        this.LIZIZ = map;
        this.LIZJ = map2;
        this.LIZLLL = str;
        this.LJ = interfaceC1021480cZz;
        this.LJFF = z;
        this.LJI = list2;
        this.LJII = interfaceC1005380cA1;
        this.LJIIIIZZ = c968590bCg;
        this.LJIIIZ = str2;
    }
}
