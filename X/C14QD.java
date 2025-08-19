package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14QD, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14QD {
    public final List<C2324321Frn> LIZ;
    public final String LIZIZ;
    public final C14QC LIZJ;
    public final C1919830zww LIZLLL;
    public final C19913012ov LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14QD)) {
            return false;
        }
        C14QD c14qd = (C14QD) obj;
        return Intrinsics.areEqual(this.LIZ, c14qd.LIZ) && Intrinsics.areEqual(this.LIZIZ, c14qd.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c14qd.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c14qd.LIZLLL) && Intrinsics.areEqual(this.LJ, c14qd.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        C14QC c14qc = this.LIZJ;
        int iHashCode2 = (iHashCode + (c14qc == null ? 0 : c14qc.hashCode())) * 31;
        C1919830zww c1919830zww = this.LIZLLL;
        return ((iHashCode2 + (c1919830zww != null ? c1919830zww.hashCode() : 0)) * 31) + this.LJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NetCardWarpper(cardList=");
        sb.append(this.LIZ);
        sb.append(", op=");
        sb.append(this.LIZIZ);
        sb.append(", moreCard=");
        sb.append(this.LIZJ);
        sb.append(", feedbackTag=");
        sb.append(this.LIZLLL);
        sb.append(", showInfo=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C14QD(List<C2324321Frn> cardList, String op, C14QC c14qc, C1919830zww c1919830zww, C19913012ov showInfo) {
        Intrinsics.checkNotNullParameter(cardList, "cardList");
        Intrinsics.checkNotNullParameter(op, "op");
        Intrinsics.checkNotNullParameter(showInfo, "showInfo");
        this.LIZ = cardList;
        this.LIZIZ = op;
        this.LIZJ = c14qc;
        this.LIZLLL = c1919830zww;
        this.LJ = showInfo;
    }
}
