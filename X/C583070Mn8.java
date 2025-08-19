package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mn8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C583070Mn8 {
    public final Map<String, Object> LIZ;
    public final String LIZIZ;
    public final Map<String, String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C583070Mn8)) {
            return false;
        }
        C583070Mn8 c583070Mn8 = (C583070Mn8) obj;
        return Intrinsics.areEqual(this.LIZ, c583070Mn8.LIZ) && Intrinsics.areEqual(this.LIZIZ, c583070Mn8.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c583070Mn8.LIZJ);
    }

    public final int hashCode() {
        Map<String, Object> map = this.LIZ;
        int iHashCode = (((map == null ? 0 : map.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31;
        Map<String, String> map2 = this.LIZJ;
        return iHashCode + (map2 != null ? map2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MallHomepageNetApplierConfig(queryMap=");
        sb.append(this.LIZ);
        sb.append(", btm=");
        sb.append(this.LIZIZ);
        sb.append(", grassParams=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C583070Mn8(String btm, Map map, Map map2) {
        Intrinsics.checkNotNullParameter(btm, "btm");
        this.LIZ = map;
        this.LIZIZ = btm;
        this.LIZJ = map2;
    }
}
