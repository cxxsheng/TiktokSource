package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FvT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409880FvT {
    public final boolean LIZ;
    public final int LIZIZ;
    public final Map<String, Boolean> LIZJ;
    public final float LIZLLL;
    public final float LJ;
    public final Map<String, String> LJFF;
    public final Map<String, Map<String, String>> LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C409880FvT)) {
            return false;
        }
        C409880FvT c409880FvT = (C409880FvT) obj;
        return this.LIZ == c409880FvT.LIZ && this.LIZIZ == c409880FvT.LIZIZ && Intrinsics.areEqual(this.LIZJ, c409880FvT.LIZJ) && Float.compare(this.LIZLLL, c409880FvT.LIZLLL) == 0 && Float.compare(this.LJ, c409880FvT.LJ) == 0 && Intrinsics.areEqual(this.LJFF, c409880FvT.LJFF) && Intrinsics.areEqual(this.LJI, c409880FvT.LJI);
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ) * 31;
        Map<String, Boolean> map = this.LIZJ;
        int iHashCode = (((((i + (map == null ? 0 : map.hashCode())) * 31) + Float.floatToIntBits(this.LIZLLL)) * 31) + Float.floatToIntBits(this.LJ)) * 31;
        Map<String, String> map2 = this.LJFF;
        int iHashCode2 = (iHashCode + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, Map<String, String>> map3 = this.LJI;
        return iHashCode2 + (map3 != null ? map3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabMetaInfo(canSlide=");
        sb.append(this.LIZ);
        sb.append(", fullShowTabCount=");
        sb.append(this.LIZIZ);
        sb.append(", tabShow=");
        sb.append(this.LIZJ);
        sb.append(", leftTabShowPercent=");
        sb.append(this.LIZLLL);
        sb.append(", rightTabShowPercent=");
        sb.append(this.LJ);
        sb.append(", eventMap=");
        sb.append(this.LJFF);
        sb.append(", tabInfoMap=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C409880FvT() {
        this(false, 0, null, 0.0f, 0.0f, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C409880FvT(boolean z, int i, Map<String, Boolean> map, float f, float f2, Map<String, String> map2, Map<String, ? extends Map<String, String>> map3) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = map;
        this.LIZLLL = f;
        this.LJ = f2;
        this.LJFF = map2;
        this.LJI = map3;
    }
}
