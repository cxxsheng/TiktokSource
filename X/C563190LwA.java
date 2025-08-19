package X;

import com.bytedance.android.accessibilityLib_Core.config.remote.dsl.EventType;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LwA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C563190LwA {
    public final EventType LIZ;
    public final C563180Lw9 LIZIZ;
    public final Map<String, C563180Lw9> LIZJ;
    public String LIZLLL;

    public C563190LwA() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C563190LwA)) {
            return false;
        }
        C563190LwA c563190LwA = (C563190LwA) obj;
        return this.LIZ == c563190LwA.LIZ && Intrinsics.areEqual(this.LIZIZ, c563190LwA.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c563190LwA.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c563190LwA.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C563180Lw9 c563180Lw9 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c563180Lw9 == null ? 0 : c563180Lw9.hashCode())) * 31;
        Map<String, C563180Lw9> map = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        String str = this.LIZLLL;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EventConfigDsl(type='");
        sb.append(this.LIZ);
        sb.append("', label=");
        sb.append(this.LIZIZ);
        sb.append(", map=");
        sb.append(this.LIZJ);
        sb.append(", extra=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C563190LwA(EventType type, C563180Lw9 c563180Lw9, Map map) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = c563180Lw9;
        this.LIZJ = map;
        this.LIZLLL = null;
    }
}
