package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0axt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959420axt {
    public int LIZ;
    public final Map<Integer, Integer> LIZIZ = new LinkedHashMap();

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DegradeStat{cnt=");
        sb.append(this.LIZ);
        sb.append(", flagCnt=");
        sb.append(this.LIZIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
