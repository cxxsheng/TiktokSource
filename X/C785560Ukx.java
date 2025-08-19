package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ukx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C785560Ukx<L> extends AbstractC785550Ukw {
    public final L LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C785560Ukx) && Intrinsics.areEqual(this.LIZ, ((C785560Ukx) obj).LIZ);
    }

    public final int hashCode() {
        L l = this.LIZ;
        if (l == null) {
            return 0;
        }
        return l.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Left(a=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C785560Ukx(L l) {
        this.LIZ = l;
    }
}
