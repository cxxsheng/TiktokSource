package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dGp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1048040dGp implements InterfaceC374110Ees {
    public final C1063160dfD<AbstractC1049740dJZ> LIZ;
    public final AbstractC1058070dX0 LIZIZ;

    public C1048040dGp() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1048040dGp)) {
            return false;
        }
        C1048040dGp c1048040dGp = (C1048040dGp) obj;
        return Intrinsics.areEqual(this.LIZ, c1048040dGp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1048040dGp.LIZIZ);
    }

    public final int hashCode() {
        C1063160dfD<AbstractC1049740dJZ> c1063160dfD = this.LIZ;
        int iHashCode = (c1063160dfD == null ? 0 : c1063160dfD.hashCode()) * 31;
        AbstractC1058070dX0 abstractC1058070dX0 = this.LIZIZ;
        return iHashCode + (abstractC1058070dX0 != null ? abstractC1058070dX0.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageState(pageEvent=");
        sb.append(this.LIZ);
        sb.append(", lifeCycleEvent=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1048040dGp(Object obj) {
        this.LIZ = null;
        this.LIZIZ = null;
    }
}
