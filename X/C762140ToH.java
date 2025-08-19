package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ToH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C762140ToH {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final C762150ToI LIZLLL;
    public final C762160ToJ LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C762140ToH)) {
            return false;
        }
        C762140ToH c762140ToH = (C762140ToH) obj;
        return this.LIZ == c762140ToH.LIZ && this.LIZIZ == c762140ToH.LIZIZ && this.LIZJ == c762140ToH.LIZJ && Intrinsics.areEqual(this.LIZLLL, c762140ToH.LIZLLL) && Intrinsics.areEqual(this.LJ, c762140ToH.LJ);
    }

    public final int hashCode() {
        int i = (((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        C762150ToI c762150ToI = this.LIZLLL;
        int iHashCode = (i + (c762150ToI == null ? 0 : c762150ToI.hashCode())) * 31;
        C762160ToJ c762160ToJ = this.LJ;
        return iHashCode + (c762160ToJ != null ? c762160ToJ.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FusionRenderBorderState(isRatioVertical=");
        sb.append(this.LIZ);
        sb.append(", isFromUser=");
        sb.append(this.LIZIZ);
        sb.append(", showMaskFrame=");
        sb.append(this.LIZJ);
        sb.append(", startAnimInfo=");
        sb.append(this.LIZLLL);
        sb.append(", endAnimInfo=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C762140ToH(boolean z, boolean z2, boolean z3, C762150ToI c762150ToI, C762160ToJ c762160ToJ) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = c762150ToI;
        this.LJ = c762160ToJ;
    }

    public static C762140ToH LIZ(C762140ToH c762140ToH, boolean z, boolean z2, boolean z3, C762150ToI c762150ToI, C762160ToJ c762160ToJ, int i) {
        C762160ToJ c762160ToJ2 = c762160ToJ;
        C762150ToI c762150ToI2 = c762150ToI;
        boolean z4 = z3;
        boolean z5 = z2;
        boolean z6 = z;
        if ((i & 1) != 0) {
            z6 = c762140ToH.LIZ;
        }
        if ((i & 2) != 0) {
            z5 = c762140ToH.LIZIZ;
        }
        if ((i & 4) != 0) {
            z4 = c762140ToH.LIZJ;
        }
        if ((i & 8) != 0) {
            c762150ToI2 = c762140ToH.LIZLLL;
        }
        if ((i & 16) != 0) {
            c762160ToJ2 = c762140ToH.LJ;
        }
        c762140ToH.getClass();
        return new C762140ToH(z6, z5, z4, c762150ToI2, c762160ToJ2);
    }
}
