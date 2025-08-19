package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;

/* renamed from: X.0Z4T, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z4T {
    public final HashMap<String, Long> LIZ = new HashMap<>();
    public final HashMap<String, Long> LIZIZ = new HashMap<>();

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Metric(map=");
        sb.append(this.LIZ);
        sb.append(", start=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
