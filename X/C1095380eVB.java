package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0eVB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1095380eVB {
    public static void LIZ(int i, Object[] objArr) {
        for (int i2 = 0; i2 < i; i2++) {
            if (objArr[i2] == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("at index ");
                sb.append(i2);
                throw new NullPointerException(StringBuilderCache.release(sb));
            }
        }
    }
}
