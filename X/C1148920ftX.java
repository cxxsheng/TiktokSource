package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0ftX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1148920ftX {
    public boolean LIZ;
    public String LIZIZ = "";
    public final Map<String, Object> LIZJ = new ConcurrentHashMap();
    public final String LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{launchMode = ");
        sb.append(this.LIZLLL);
        sb.append(", isColdBoot = ");
        sb.append(this.LIZ);
        sb.append(", gdLabel = ");
        sb.append(this.LIZIZ);
        sb.append(", extra = ");
        sb.append(this.LIZJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C1148920ftX(String str) {
        this.LIZLLL = str;
    }
}
