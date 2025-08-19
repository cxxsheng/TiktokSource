package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CYb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319620CYb {
    public final Map<String, Object> LIZ;
    public final Boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319620CYb)) {
            return false;
        }
        C319620CYb c319620CYb = (C319620CYb) obj;
        return Intrinsics.areEqual(this.LIZ, c319620CYb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c319620CYb.LIZIZ);
    }

    public final int hashCode() {
        Map<String, Object> map = this.LIZ;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UpdateGlobalDataParams(data=");
        sb.append(this.LIZ);
        sb.append(", needNotify=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C319620CYb(Boolean bool, Map map) {
        this.LIZ = map;
        this.LIZIZ = bool;
    }
}
