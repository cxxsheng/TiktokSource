package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0RvD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C715480RvD {
    public static String LIZ(int i) {
        if (i < 10) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('0');
            sb.append(i);
            return StringBuilderCache.release(sb);
        }
        return String.valueOf(i);
    }

    public static String LIZIZ(int i) {
        if (i < 3600) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LIZ(i / 60));
            sb.append(':');
            sb.append(LIZ(i % 60));
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(LIZ(i / 3600));
        sb2.append(':');
        sb2.append(LIZIZ(i % 3600));
        return StringBuilderCache.release(sb2);
    }
}
