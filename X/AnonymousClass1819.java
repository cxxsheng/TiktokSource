package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;

/* renamed from: X.1819, reason: invalid class name */
/* loaded from: classes39.dex */
public final class AnonymousClass1819 {
    @JvmStatic
    public static final void LIZ(int i, int i2) {
        if (i >= 0 && i < i2) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("index: ");
        sb.append(i);
        sb.append(", size: ");
        sb.append(i2);
        throw new IndexOutOfBoundsException(StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final void LIZIZ(int i, int i2) {
        if (i >= 0 && i <= i2) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("index: ");
        sb.append(i);
        sb.append(", size: ");
        sb.append(i2);
        throw new IndexOutOfBoundsException(StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final void LIZJ(int i, int i2, int i3) {
        if (i >= 0 && i2 <= i3) {
            if (i <= i2) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fromIndex: ");
            sb.append(i);
            sb.append(" > toIndex: ");
            sb.append(i2);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("fromIndex: ");
        sb2.append(i);
        sb2.append(", toIndex: ");
        sb2.append(i2);
        sb2.append(", size: ");
        sb2.append(i3);
        throw new IndexOutOfBoundsException(StringBuilderCache.release(sb2));
    }
}
