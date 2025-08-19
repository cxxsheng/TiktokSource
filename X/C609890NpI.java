package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: X.0NpI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C609890NpI {
    public static final AtomicLong LIZ = new AtomicLong(Long.MIN_VALUE);

    public static String LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("window");
        sb.append('_');
        sb.append(LIZ.getAndIncrement());
        return StringBuilderCache.release(sb);
    }
}
