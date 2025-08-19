package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0lGX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1355380lGX {
    public final C20157113nC LIZ = new C20157113nC();
    public final Map<String, C20157113nC> LIZIZ = new LinkedHashMap();

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{stat=");
        sb.append(this.LIZ);
        sb.append(",threadCpuSpeed=");
        sb.append(this.LIZIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C1355380lGX(C20157213nD c20157213nD) {
    }
}
