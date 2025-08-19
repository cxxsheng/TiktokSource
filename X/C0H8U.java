package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0H8U, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H8U {
    public static final String LIZ;
    public static final String LIZIZ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("/proc/self/task/");
        int i = C0H7P.LIZ;
        sb.append(i);
        sb.append("/status");
        LIZ = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("/proc/self/task/");
        sb2.append(i);
        sb2.append("/schedstat");
        LIZIZ = StringBuilderCache.release(sb2);
    }
}
