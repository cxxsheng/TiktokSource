package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Set;

/* renamed from: X.07tT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2048007tT {
    public static boolean LIZIZ;
    public final Set<String> LIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EventConfig{sampledService=");
        sb.append(this.LIZ);
        sb.append(", isAllSample=");
        sb.append(false);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C2048007tT(Set<String> set) {
        this.LIZ = set;
    }

    public final boolean LIZ(String str) {
        Set<String> set;
        if (LIZIZ || (set = this.LIZ) == null || !set.contains(str)) {
            return false;
        }
        return true;
    }
}
