package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0FLu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C392870FLu {
    public static final Object LIZ = new Object();

    public static final void LIZ(int i, int i2) {
        if (i >= 0 && i < i2) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("index (");
        sb.append(i);
        sb.append(") is out of bound of [0, ");
        sb.append(i2);
        sb.append(')');
        throw new IndexOutOfBoundsException(StringBuilderCache.release(sb));
    }
}
