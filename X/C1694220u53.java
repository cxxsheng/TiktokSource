package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u53, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1694220u53 {
    public final int LIZ;
    public final List<Integer> LIZIZ;
    public final List<String> LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final Integer LJFF;
    public final Map<String, String> LJI;
    public final int LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1694220u53)) {
            return false;
        }
        C1694220u53 c1694220u53 = (C1694220u53) obj;
        return this.LIZ == c1694220u53.LIZ && Intrinsics.areEqual(this.LIZIZ, c1694220u53.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1694220u53.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1694220u53.LIZLLL) && Intrinsics.areEqual(this.LJ, c1694220u53.LJ) && Intrinsics.areEqual(this.LJFF, c1694220u53.LJFF) && Intrinsics.areEqual(this.LJI, c1694220u53.LJI) && this.LJII == c1694220u53.LJII;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        List<Integer> list = this.LIZIZ;
        int iHashCode = (((i + (list == null ? 0 : list.hashCode())) * 31) + this.LIZJ.hashCode()) * 31;
        String str = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LJFF;
        return ((((iHashCode3 + (num != null ? num.hashCode() : 0)) * 31) + this.LJI.hashCode()) * 31) + this.LJII;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("rightType=");
        sb.append(this.LIZ);
        sb.append(", episodes=");
        sb.append(this.LIZIZ);
        sb.append(", contentId=");
        sb.append(this.LIZLLL);
        sb.append(", parentContentId=");
        sb.append(this.LJ);
        sb.append(", contentType=");
        sb.append(this.LJFF);
        return StringBuilderCache.release(sb);
    }

    public C1694220u53(List list, List unlockAids, String str, String str2, Integer num, Map logMap, int i) {
        Intrinsics.checkNotNullParameter(unlockAids, "unlockAids");
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        this.LIZ = 1;
        this.LIZIZ = list;
        this.LIZJ = unlockAids;
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = num;
        this.LJI = logMap;
        this.LJII = i;
    }

    public /* synthetic */ C1694220u53(List list, List list2, String str, String str2, Integer num, Map map, int i, int i2) {
        this((i2 & 2) != 0 ? null : list, (i2 & 4) != 0 ? new ArrayList() : list2, (i2 & 8) != 0 ? null : str, (i2 & 16) != 0 ? null : str2, (i2 & 32) == 0 ? num : null, (i2 & 64) != 0 ? MapsKt__MapsKt.emptyMap() : map, (i2 & 128) != 0 ? -1 : i);
    }
}
