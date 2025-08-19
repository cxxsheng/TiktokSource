package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.common.base.Preconditions;

/* renamed from: X.185E, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C185E {
    public static void LIZJ(boolean z) {
        Preconditions.checkState(z, "no calls to next() since the last call to remove()");
    }

    public static void LIZIZ(int i, String str) {
        if (i >= 0) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" cannot be negative but was: ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public static void LIZ(Object obj, Object obj2) {
        if (obj != null) {
            if (obj2 != null) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("null value in entry: ");
            sb.append(obj);
            sb.append("=null");
            throw new NullPointerException(StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("null key in entry: null=");
        sb2.append(obj2);
        throw new NullPointerException(StringBuilderCache.release(sb2));
    }
}
