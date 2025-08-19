package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FC1, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FC1 {
    public final Object LIZ;

    public final int hashCode() {
        Object obj = this.LIZ;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AsyncTypefaceResult(result=");
        sb.append(obj);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        Object obj2 = this.LIZ;
        if (!(obj instanceof C0FC1) || !Intrinsics.areEqual(obj2, ((C0FC1) obj).LIZ)) {
            return false;
        }
        return true;
    }
}
