package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CWk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319190CWk {
    public final boolean LIZ;
    public final Map<String, Object> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319190CWk)) {
            return false;
        }
        C319190CWk c319190CWk = (C319190CWk) obj;
        return this.LIZ == c319190CWk.LIZ && Intrinsics.areEqual(this.LIZIZ, c319190CWk.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Map<String, Object> map = this.LIZIZ;
        return i + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecoverResult(result=");
        sb.append(this.LIZ);
        sb.append(", mobParams=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C319190CWk(boolean z, Map<String, ? extends Object> map) {
        this.LIZ = z;
        this.LIZIZ = map;
    }
}
