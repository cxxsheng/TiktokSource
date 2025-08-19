package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0GTa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C420230GTa {
    public static final String LIZ(int i) {
        int i2 = i / 24;
        int i3 = i % 24;
        if (i3 == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i2);
            sb.append(" 天");
            return StringBuilderCache.release(sb);
        }
        if (i2 == 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(i3);
            sb2.append(" 小时");
            return StringBuilderCache.release(sb2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(i2);
        sb3.append(" 天 ");
        sb3.append(i3);
        sb3.append(" 小时");
        return StringBuilderCache.release(sb3);
    }
}
