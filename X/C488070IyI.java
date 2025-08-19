package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0IyI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C488070IyI {
    public static String LIZ(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("code:");
        sb.append(i);
        sb.append(",description:");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }
}
