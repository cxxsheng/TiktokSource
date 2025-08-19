package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dDw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1046250dDw implements InterfaceC374110Ees {
    public final C1063160dfD<AbstractC1049740dJZ> LIZ;
    public final AbstractC1058070dX0 LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1046250dDw)) {
            return false;
        }
        C1046250dDw c1046250dDw = (C1046250dDw) obj;
        return Intrinsics.areEqual(this.LIZ, c1046250dDw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1046250dDw.LIZIZ);
    }

    public final int hashCode() {
        C1063160dfD<AbstractC1049740dJZ> c1063160dfD = this.LIZ;
        int iHashCode = (c1063160dfD == null ? 0 : c1063160dfD.hashCode()) * 31;
        AbstractC1058070dX0 abstractC1058070dX0 = this.LIZIZ;
        return iHashCode + (abstractC1058070dX0 != null ? abstractC1058070dX0.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultipleImagesPreviewState(pageEvent=");
        sb.append(this.LIZ);
        sb.append(", lifeCycleEvent=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1046250dDw() {
        this(null, null);
    }

    public C1046250dDw(C1063160dfD<AbstractC1049740dJZ> c1063160dfD, AbstractC1058070dX0 abstractC1058070dX0) {
        this.LIZ = c1063160dfD;
        this.LIZIZ = abstractC1058070dX0;
    }
}
