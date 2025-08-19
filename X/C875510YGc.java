package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0YGc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C875510YGc {
    public static String LIZ(String str, String str2) {
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }
}
