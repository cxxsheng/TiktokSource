package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xcn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1830460xcn {
    public final String LIZ;
    public final String LIZIZ;
    public final Map<String, Object> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1830460xcn)) {
            return false;
        }
        C1830460xcn c1830460xcn = (C1830460xcn) obj;
        return Intrinsics.areEqual(this.LIZ, c1830460xcn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1830460xcn.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1830460xcn.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Map<String, Object> map = this.LIZJ;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RefreshEvent(from=");
        sb.append(this.LIZ);
        sb.append(", groupId=");
        sb.append(this.LIZIZ);
        sb.append(", extras=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1830460xcn(String from, String str, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.LIZ = from;
        this.LIZIZ = str;
        this.LIZJ = map;
    }
}
