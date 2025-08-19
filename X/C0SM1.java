package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0SM1, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SM1 {
    public static String LIZ(C0SM9 c0sm9) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c0sm9.getName());
        sb.append('(');
        sb.append(c0sm9.hashCode());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
