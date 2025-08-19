package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b1n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C961840b1n implements InterfaceC374110Ees {
    public final AbstractC1058070dX0 LIZ;
    public final AbstractC1056970dVE LIZIZ;

    public C961840b1n() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C961840b1n)) {
            return false;
        }
        C961840b1n c961840b1n = (C961840b1n) obj;
        return Intrinsics.areEqual(this.LIZ, c961840b1n.LIZ) && Intrinsics.areEqual(this.LIZIZ, c961840b1n.LIZIZ);
    }

    public final int hashCode() {
        AbstractC1058070dX0 abstractC1058070dX0 = this.LIZ;
        int iHashCode = (abstractC1058070dX0 == null ? 0 : abstractC1058070dX0.hashCode()) * 31;
        AbstractC1056970dVE abstractC1056970dVE = this.LIZIZ;
        return iHashCode + (abstractC1056970dVE != null ? abstractC1056970dVE.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentEasterEggState(lifeCycleEvent=");
        sb.append(this.LIZ);
        sb.append(", pageEvent=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C961840b1n(int i) {
        this.LIZ = null;
        this.LIZIZ = null;
    }
}
