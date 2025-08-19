package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dHQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1048410dHQ implements InterfaceC374110Ees {
    public final C1063160dfD<C1056960dVD> LIZ;
    public final C1063160dfD<Integer> LIZIZ;
    public final C1063160dfD<Integer> LIZJ;
    public final C1063160dfD<String> LIZLLL;

    public C1048410dHQ() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1048410dHQ)) {
            return false;
        }
        C1048410dHQ c1048410dHQ = (C1048410dHQ) obj;
        return Intrinsics.areEqual(this.LIZ, c1048410dHQ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1048410dHQ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1048410dHQ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1048410dHQ.LIZLLL);
    }

    public final int hashCode() {
        C1063160dfD<C1056960dVD> c1063160dfD = this.LIZ;
        int iHashCode = (c1063160dfD == null ? 0 : c1063160dfD.hashCode()) * 31;
        C1063160dfD<Integer> c1063160dfD2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1063160dfD2 == null ? 0 : c1063160dfD2.hashCode())) * 31;
        C1063160dfD<Integer> c1063160dfD3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c1063160dfD3 == null ? 0 : c1063160dfD3.hashCode())) * 31;
        C1063160dfD<String> c1063160dfD4 = this.LIZLLL;
        return iHashCode3 + (c1063160dfD4 != null ? c1063160dfD4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentPageSearchState(fullScreenChangeEvent=");
        sb.append(this.LIZ);
        sb.append(", showAnimateState=");
        sb.append(this.LIZIZ);
        sb.append(", hideAnimateState=");
        sb.append(this.LIZJ);
        sb.append(", dismissClickType=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1048410dHQ(Object obj) {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
    }
}
