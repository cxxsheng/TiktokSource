package X;

import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hUP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1210220hUP {
    public final String LIZ;
    public final String LIZIZ;
    public final Map<String, String> LIZJ;
    public final Map<String, Object> LIZLLL;
    public final PageFinder LJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1210220hUP() {
        this((String) null, (String) (0 == true ? 1 : 0), (Map) (0 == true ? 1 : 0), (PageFinder) (0 == true ? 1 : 0), 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1210220hUP)) {
            return false;
        }
        C1210220hUP c1210220hUP = (C1210220hUP) obj;
        return Intrinsics.areEqual(this.LIZ, c1210220hUP.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1210220hUP.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1210220hUP.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1210220hUP.LIZLLL) && Intrinsics.areEqual(this.LJ, c1210220hUP.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, String> map = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, Object> map2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (map2 == null ? 0 : map2.hashCode())) * 31;
        PageFinder pageFinder = this.LJ;
        return iHashCode4 + (pageFinder != null ? pageFinder.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchAiShareConfig(enterFrom=");
        sb.append(this.LIZ);
        sb.append(", enterFromSecond=");
        sb.append(this.LIZIZ);
        sb.append(", reqExtra=");
        sb.append(this.LIZJ);
        sb.append(", logExtra=");
        sb.append(this.LIZLLL);
        sb.append(", pageFinder=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1210220hUP(String str, String str2, Map map, PageFinder pageFinder, int i) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (Map<String, String>) ((i & 4) != 0 ? null : map), (Map<String, ? extends Object>) null, (i & 16) != 0 ? null : pageFinder);
    }

    public C1210220hUP(String str, String str2, Map<String, String> map, Map<String, ? extends Object> map2, PageFinder pageFinder) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = map;
        this.LIZLLL = map2;
        this.LJ = pageFinder;
    }
}
