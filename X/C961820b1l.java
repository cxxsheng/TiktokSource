package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b1l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C961820b1l implements InterfaceC374110Ees {
    public final AbstractC1056970dVE LIZ;

    public C961820b1l() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C961820b1l) && Intrinsics.areEqual(this.LIZ, ((C961820b1l) obj).LIZ);
    }

    public final int hashCode() {
        AbstractC1056970dVE abstractC1056970dVE = this.LIZ;
        if (abstractC1056970dVE == null) {
            return 0;
        }
        return abstractC1056970dVE.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentPadState(pageEvent=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C961820b1l(int i) {
        this.LIZ = null;
    }
}
