package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0IyJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C488080IyJ {
    public static String LIZ(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("code:");
        sb.append(i);
        sb.append(",description:");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }
}
