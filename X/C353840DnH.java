package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DnH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C353840DnH {
    public final Map<?, ?> LIZ;
    public final int LIZIZ;
    public final List<Integer> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C353840DnH)) {
            return false;
        }
        C353840DnH c353840DnH = (C353840DnH) obj;
        return Intrinsics.areEqual(this.LIZ, c353840DnH.LIZ) && this.LIZIZ == c353840DnH.LIZIZ && Intrinsics.areEqual(this.LIZJ, c353840DnH.LIZJ);
    }

    public final int hashCode() {
        Map<?, ?> map = this.LIZ;
        int iHashCode = (((map == null ? 0 : map.hashCode()) * 31) + this.LIZIZ) * 31;
        List<Integer> list = this.LIZJ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CheckPayStatusParamsWrapper(checkPayStatusParams=");
        sb.append(this.LIZ);
        sb.append(", checkPayStatusTimes=");
        sb.append(this.LIZIZ);
        sb.append(", checkPayStatusTimesGaps=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C353840DnH(int i, List list, Map map) {
        this.LIZ = map;
        this.LIZIZ = i;
        this.LIZJ = list;
    }
}
