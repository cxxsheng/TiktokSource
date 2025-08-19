package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0df4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1063070df4 implements InterfaceC374110Ees {
    public final C1063160dfD<AbstractC1049740dJZ> LIZ;
    public final AbstractC1058070dX0 LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1063070df4)) {
            return false;
        }
        C1063070df4 c1063070df4 = (C1063070df4) obj;
        return Intrinsics.areEqual(this.LIZ, c1063070df4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1063070df4.LIZIZ);
    }

    public final int hashCode() {
        C1063160dfD<AbstractC1049740dJZ> c1063160dfD = this.LIZ;
        int iHashCode = (c1063160dfD == null ? 0 : c1063160dfD.hashCode()) * 31;
        AbstractC1058070dX0 abstractC1058070dX0 = this.LIZIZ;
        return iHashCode + (abstractC1058070dX0 != null ? abstractC1058070dX0.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioCommentPreviewState(pageEvent=");
        sb.append(this.LIZ);
        sb.append(", lifeCycleEvent=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1063070df4() {
        this(null, null);
    }

    public C1063070df4(C1063160dfD<AbstractC1049740dJZ> c1063160dfD, AbstractC1058070dX0 abstractC1058070dX0) {
        this.LIZ = c1063160dfD;
        this.LIZIZ = abstractC1058070dX0;
    }
}
