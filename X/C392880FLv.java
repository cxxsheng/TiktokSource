package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;

/* renamed from: X.0FLv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C392880FLv {
    public static final void LIZ(List<?> list, int i) {
        int size = list.size();
        if (i >= 0 && i < size) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Index ");
        sb.append(i);
        sb.append(" is out of bounds. The list has ");
        sb.append(size);
        sb.append(" elements.");
        throw new IndexOutOfBoundsException(StringBuilderCache.release(sb));
    }

    public static final void LIZIZ(List<?> list, int i, int i2) {
        int size = list.size();
        if (i <= i2) {
            if (i >= 0) {
                if (i2 <= size) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("toIndex (");
                sb.append(i2);
                sb.append(") is more than than the list size (");
                sb.append(size);
                sb.append(')');
                throw new IndexOutOfBoundsException(StringBuilderCache.release(sb));
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("fromIndex (");
            sb2.append(i);
            sb2.append(") is less than 0.");
            throw new IndexOutOfBoundsException(StringBuilderCache.release(sb2));
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Indices are out of order. fromIndex (");
        sb3.append(i);
        sb3.append(") is greater than toIndex (");
        sb3.append(i2);
        sb3.append(").");
        throw new IllegalArgumentException(StringBuilderCache.release(sb3));
    }
}
