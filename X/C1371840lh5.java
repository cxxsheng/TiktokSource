package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lh5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1371840lh5 extends AbstractC1371810lh2 {
    public final AbstractC1371810lh2 LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1371840lh5) && Intrinsics.areEqual(this.LIZ, ((C1371840lh5) obj).LIZ);
    }

    public final int hashCode() {
        AbstractC1371810lh2 abstractC1371810lh2 = this.LIZ;
        if (abstractC1371810lh2 == null) {
            return 0;
        }
        return abstractC1371810lh2.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Loading(backToState=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1371840lh5() {
        this(null);
    }

    public C1371840lh5(AbstractC1371810lh2 abstractC1371810lh2) {
        this.LIZ = abstractC1371810lh2;
    }
}
