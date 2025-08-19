package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0TRJ, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TRJ {
    public static final String LIZ(int[] iArr) {
        if (iArr == null || iArr.length != 2) {
            return "null*null";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(iArr[0]);
        sb.append('*');
        sb.append(iArr[1]);
        return StringBuilderCache.release(sb);
    }
}
