package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Msi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C586530Msi {
    public final boolean LIZ;
    public final Map<String, Object> LIZIZ;
    public final Function1<C587130Mtg, Unit> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C586530Msi)) {
            return false;
        }
        C586530Msi c586530Msi = (C586530Msi) obj;
        return this.LIZ == c586530Msi.LIZ && Intrinsics.areEqual(this.LIZIZ, c586530Msi.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c586530Msi.LIZJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Map<String, Object> map = this.LIZIZ;
        return ((i + (map == null ? 0 : map.hashCode())) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FavRefreshParams(requestButRefresh=");
        sb.append(this.LIZ);
        sb.append(", insertParams=");
        sb.append(this.LIZIZ);
        sb.append(", requestResult=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C586530Msi(Map map, Function1 requestResult, boolean z) {
        Intrinsics.checkNotNullParameter(requestResult, "requestResult");
        this.LIZ = z;
        this.LIZIZ = map;
        this.LIZJ = requestResult;
    }
}
