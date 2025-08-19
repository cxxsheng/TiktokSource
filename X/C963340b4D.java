package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;

/* renamed from: X.0b4D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public class C963340b4D {
    public int LIZ;
    public final HashMap<Integer, Integer> LIZIZ = new HashMap<>();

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
