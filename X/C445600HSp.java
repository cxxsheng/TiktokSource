package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0HSp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C445600HSp {
    public static final String LIZ(long j) {
        long j2 = 1073741824;
        if (j > j2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(j / j2);
            sb.append("GB");
            return StringBuilderCache.release(sb);
        }
        long j3 = 1048576;
        if (j > j3) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(j / j3);
            sb2.append("MB");
            return StringBuilderCache.release(sb2);
        }
        long j4 = 1024;
        if (j > j4) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(j / j4);
            sb3.append("KB");
            return StringBuilderCache.release(sb3);
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(j);
        sb4.append('B');
        return StringBuilderCache.release(sb4);
    }
}
