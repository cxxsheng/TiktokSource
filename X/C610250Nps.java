package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: X.0Nps, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C610250Nps {
    public static final AtomicLong LIZLLL = new AtomicLong(Long.MIN_VALUE);
    public final String LIZ;
    public final String LIZIZ;
    public final Map<String, Object> LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowEvent(requestId=");
        sb.append(this.LIZ);
        sb.append(", eventName='");
        sb.append(this.LIZIZ);
        sb.append("', eventParams=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C610250Nps(String str, String str2, Map map) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = map;
    }
}
