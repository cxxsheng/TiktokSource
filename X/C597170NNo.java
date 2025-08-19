package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NNo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C597170NNo implements C090S {
    public final Map<String, Object> LIZ;
    public final Map<String, Object> LIZIZ;
    public final Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C597170NNo)) {
            return false;
        }
        C597170NNo c597170NNo = (C597170NNo) obj;
        return Intrinsics.areEqual(this.LIZ, c597170NNo.LIZ) && Intrinsics.areEqual(this.LIZIZ, c597170NNo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c597170NNo.LIZJ);
    }

    public final int hashCode() {
        Map<String, Object> map = this.LIZ;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Map<String, Object> map2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (map2 == null ? 0 : map2.hashCode())) * 31;
        Integer num = this.LIZJ;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShopRefreshFilterEvent(filterParams=");
        sb.append(this.LIZ);
        sb.append(", clientState=");
        sb.append(this.LIZIZ);
        sb.append(", tabId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C597170NNo(Integer num, Map map, Map map2) {
        this.LIZ = map;
        this.LIZIZ = map2;
        this.LIZJ = num;
    }
}
