package X;

import android.graphics.RectF;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WnC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C837910WnC {
    public final RectF LIZ;
    public final C1194990h5q LIZIZ;

    public C837910WnC() {
        this(null, null, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C837910WnC)) {
            return false;
        }
        C837910WnC c837910WnC = (C837910WnC) obj;
        return Intrinsics.areEqual(this.LIZ, c837910WnC.LIZ) && Intrinsics.areEqual(this.LIZIZ, c837910WnC.LIZIZ);
    }

    public final int hashCode() {
        RectF rectF = this.LIZ;
        int iHashCode = (rectF == null ? 0 : rectF.hashCode()) * 31;
        C1194990h5q c1194990h5q = this.LIZIZ;
        return iHashCode + (c1194990h5q != null ? c1194990h5q.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SelectorItem(dataRectF=");
        sb.append(this.LIZ);
        sb.append(", rsDataInfo=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C837910WnC(RectF rectF, C1194990h5q c1194990h5q, int i) {
        rectF = (i & 1) != 0 ? null : rectF;
        c1194990h5q = (i & 2) != 0 ? null : c1194990h5q;
        this.LIZ = rectF;
        this.LIZIZ = c1194990h5q;
    }
}
