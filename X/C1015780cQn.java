package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0cQn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1015780cQn {
    public static String LIZ(AbstractC1021500ca1 abstractC1021500ca1, String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_received_ts_");
        sb.append(abstractC1021500ca1.LIZ());
        sb.append("_at_");
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }
}
