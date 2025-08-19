package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0AzK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C284870AzK {
    public static String LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_timestamp");
        return StringBuilderCache.release(sb);
    }
}
