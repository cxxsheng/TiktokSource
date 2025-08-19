package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Df8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C348790Df8 {
    public final C348900DfJ LIZ;
    public final C348770Df6 LIZIZ;
    public final C348980DfR LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C348790Df8)) {
            return false;
        }
        C348790Df8 c348790Df8 = (C348790Df8) obj;
        return Intrinsics.areEqual(this.LIZ, c348790Df8.LIZ) && Intrinsics.areEqual(this.LIZIZ, c348790Df8.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c348790Df8.LIZJ);
    }

    public final int hashCode() {
        C348900DfJ c348900DfJ = this.LIZ;
        int iHashCode = (c348900DfJ == null ? 0 : c348900DfJ.hashCode()) * 31;
        C348770Df6 c348770Df6 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c348770Df6 == null ? 0 : c348770Df6.hashCode())) * 31;
        C348980DfR c348980DfR = this.LIZJ;
        return iHashCode2 + (c348980DfR != null ? c348980DfR.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupTitleOptimizeVO(specTitleVO=");
        sb.append(this.LIZ);
        sb.append(", chartEntryVO=");
        sb.append(this.LIZIZ);
        sb.append(", switchModeOptimizeVO=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C348790Df8(C348900DfJ c348900DfJ, C348770Df6 c348770Df6, C348980DfR c348980DfR) {
        this.LIZ = c348900DfJ;
        this.LIZIZ = c348770Df6;
        this.LIZJ = c348980DfR;
    }
}
