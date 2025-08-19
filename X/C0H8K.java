package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0H8K, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H8K {
    public static final /* synthetic */ int LIZ = 0;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("/proc/self/task/");
        sb.append(C0H7P.LIZ);
        sb.append("/stat");
        StringBuilderCache.release(sb);
    }
}
