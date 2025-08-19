package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0o21, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1461700o21 {
    public static String LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_all");
        return StringBuilderCache.release(sb);
    }

    public static String LIZIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_error");
        return StringBuilderCache.release(sb);
    }
}
