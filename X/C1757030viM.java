package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;

/* renamed from: X.0viM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1757030viM {
    public String LIZ;
    public Map<String, String> LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ParamsSign{sign='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", signParams=");
        sb.append(this.LIZIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
