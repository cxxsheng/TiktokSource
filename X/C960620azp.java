package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0azp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C960620azp {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(long j, long j2) {
        if (j < j2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("0:1:");
            sb.append(j);
            sb.append(':');
            sb.append(j2);
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("0:1:");
        sb2.append(j2);
        sb2.append(':');
        sb2.append(j);
        return StringBuilderCache.release(sb2);
    }
}
