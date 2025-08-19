package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dpx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C355500Dpx {
    public final Map<?, ?> LIZ;
    public final int LIZIZ;
    public final List<Integer> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C355500Dpx)) {
            return false;
        }
        C355500Dpx c355500Dpx = (C355500Dpx) obj;
        return Intrinsics.areEqual(this.LIZ, c355500Dpx.LIZ) && this.LIZIZ == c355500Dpx.LIZIZ && Intrinsics.areEqual(this.LIZJ, c355500Dpx.LIZJ);
    }

    public final int hashCode() {
        Map<?, ?> map = this.LIZ;
        int iHashCode = (((map == null ? 0 : map.hashCode()) * 31) + this.LIZIZ) * 31;
        List<Integer> list = this.LIZJ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CheckPayStatusParams(requestParams=");
        sb.append(this.LIZ);
        sb.append(", times=");
        sb.append(this.LIZIZ);
        sb.append(", gaps=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C355500Dpx(int i, List list, Map map) {
        this.LIZ = map;
        this.LIZIZ = i;
        this.LIZJ = list;
    }
}
