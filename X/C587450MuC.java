package X;

import com.bytedance.android.ec.hybrid.list.entity.ECParamsFromClientVO;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MuC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C587450MuC {
    public final String LIZ;
    public final List<ECParamsFromClientVO> LIZIZ;
    public final Map<String, Object> LIZJ;
    public final int LIZLLL;
    public final Map<String, Object> LJ;
    public final Map<String, Object> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C587450MuC)) {
            return false;
        }
        C587450MuC c587450MuC = (C587450MuC) obj;
        return Intrinsics.areEqual(this.LIZ, c587450MuC.LIZ) && Intrinsics.areEqual(this.LIZIZ, c587450MuC.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c587450MuC.LIZJ) && this.LIZLLL == c587450MuC.LIZLLL && Intrinsics.areEqual(this.LJ, c587450MuC.LJ) && Intrinsics.areEqual(this.LJFF, c587450MuC.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<ECParamsFromClientVO> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Map<String, Object> map = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (map == null ? 0 : map.hashCode())) * 31) + this.LIZLLL) * 31;
        Map<String, Object> map2 = this.LJ;
        int iHashCode4 = (iHashCode3 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, Object> map3 = this.LJFF;
        return iHashCode4 + (map3 != null ? map3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MallTransBffEventDataParams(eventName=");
        sb.append(this.LIZ);
        sb.append(", paramsFromClient=");
        sb.append(this.LIZIZ);
        sb.append(", fillMap=");
        sb.append(this.LIZJ);
        sb.append(", itemIndexInSection=");
        sb.append(this.LIZLLL);
        sb.append(", paramsFromGlobal=");
        sb.append(this.LJ);
        sb.append(", specialData=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C587450MuC(String str, List<ECParamsFromClientVO> list, Map<String, Object> map, int i, Map<String, ? extends Object> map2, Map<String, ? extends Object> map3) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = map;
        this.LIZLLL = i;
        this.LJ = map2;
        this.LJFF = map3;
    }
}
