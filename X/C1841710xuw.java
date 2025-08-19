package X;

import android.graphics.drawable.Drawable;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xuw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1841710xuw {
    public final Drawable LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;

    public C1841710xuw() {
        this(false, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1841710xuw)) {
            return false;
        }
        C1841710xuw c1841710xuw = (C1841710xuw) obj;
        return Intrinsics.areEqual(this.LIZ, c1841710xuw.LIZ) && this.LIZIZ == c1841710xuw.LIZIZ && this.LIZJ == c1841710xuw.LIZJ;
    }

    public final int hashCode() {
        Drawable drawable = this.LIZ;
        return ((((drawable == null ? 0 : drawable.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchHeadListParams(headDrawable=");
        sb.append(this.LIZ);
        sb.append(", isReverse=");
        sb.append(this.LIZIZ);
        sb.append(", clickCancel=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1841710xuw(boolean z, int i) {
        boolean z2;
        if ((i & 2) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        z = (i & 4) != 0 ? false : z;
        this.LIZ = null;
        this.LIZIZ = z2;
        this.LIZJ = z;
    }
}
