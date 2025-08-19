package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CYR, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CYR {
    public final String LIZ;
    public final Map<String, Object> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CYR)) {
            return false;
        }
        C0CYR c0cyr = (C0CYR) obj;
        return Intrinsics.areEqual(this.LIZ, c0cyr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0cyr.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Map<String, Object> map = this.LIZIZ;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SignalWrapper(name=");
        sb.append(this.LIZ);
        sb.append(", param=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0CYR(String name, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = name;
        this.LIZIZ = map;
    }
}
