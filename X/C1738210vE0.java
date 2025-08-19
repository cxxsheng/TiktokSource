package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.ConcurrentLinkedDeque;

/* renamed from: X.0vE0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1738210vE0 {
    public static final ConcurrentLinkedDeque<C1738210vE0> LIZLLL = new ConcurrentLinkedDeque<>();
    public String LIZ = "";
    public long LIZIZ;
    public long LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("event = ");
        sb.append(this.LIZ);
        sb.append(", begin = ");
        sb.append(this.LIZIZ);
        sb.append(" end = ");
        sb.append(this.LIZJ);
        return StringBuilderCache.release(sb);
    }
}
