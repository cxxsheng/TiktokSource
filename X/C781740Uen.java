package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uen, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C781740Uen {
    public final String LIZ;
    public final Map<String, Object> LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C781740Uen() {
        this(null, 0 == true ? 1 : 0, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C781740Uen)) {
            return false;
        }
        C781740Uen c781740Uen = (C781740Uen) obj;
        return Intrinsics.areEqual(this.LIZ, c781740Uen.LIZ) && Intrinsics.areEqual(this.LIZIZ, c781740Uen.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Map<String, Object> map = this.LIZIZ;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabChangeParams(from=");
        sb.append(this.LIZ);
        sb.append(", extra=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C781740Uen(String from, Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.LIZ = from;
        this.LIZIZ = map;
    }

    public /* synthetic */ C781740Uen(String str, Map map, int i) {
        this((i & 1) != 0 ? "other" : str, (i & 2) != 0 ? null : map);
    }
}
