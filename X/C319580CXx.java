package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CXx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319580CXx {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Map<String, String> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319580CXx)) {
            return false;
        }
        C319580CXx c319580CXx = (C319580CXx) obj;
        return Intrinsics.areEqual(this.LIZ, c319580CXx.LIZ) && Intrinsics.areEqual(this.LIZIZ, c319580CXx.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c319580CXx.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c319580CXx.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, String> map = this.LIZLLL;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiCpsInfoChooseEvent(cpsInfo=");
        sb.append(this.LIZ);
        sb.append(", poiContentExtra=");
        sb.append(this.LIZIZ);
        sb.append(", scenes=");
        sb.append(this.LIZJ);
        sb.append(", params=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C319580CXx(String cpsInfo, String str, String str2, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(cpsInfo, "cpsInfo");
        this.LIZ = cpsInfo;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = map;
    }
}
