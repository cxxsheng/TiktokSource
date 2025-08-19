package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xa6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C855270Xa6 extends AbstractC855340XaD {
    public final C855190XZy LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C855270Xa6) && Intrinsics.areEqual(this.LIZ, ((C855270Xa6) obj).LIZ);
    }

    public final int hashCode() {
        C855190XZy c855190XZy = this.LIZ;
        if (c855190XZy == null) {
            return 0;
        }
        return c855190XZy.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DoubleColumnPreviewItem(cover=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C855270Xa6(C855190XZy c855190XZy) {
        this.LIZ = c855190XZy;
    }
}
