package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yHm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1855870yHm {
    public final boolean LIZ;
    public final float LIZIZ;
    public final int LIZJ;
    public final C504940JkP LIZLLL;
    public final C504940JkP LJ;
    public final C504950JkQ LJFF;

    public final int hashCode() {
        int iFloatToIntBits = (((((this.LIZ ? 1231 : 1237) * 31) + Float.floatToIntBits(this.LIZIZ)) * 31) + this.LIZJ) * 31;
        C504940JkP c504940JkP = this.LIZLLL;
        int iHashCode = (iFloatToIntBits + (c504940JkP == null ? 0 : c504940JkP.hashCode())) * 31;
        C504940JkP c504940JkP2 = this.LJ;
        int iHashCode2 = (iHashCode + (c504940JkP2 == null ? 0 : c504940JkP2.hashCode())) * 31;
        C504950JkQ c504950JkQ = this.LJFF;
        return iHashCode2 + (c504950JkQ != null ? c504950JkQ.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IncentiveProgressState(isEstablished=");
        sb.append(this.LIZ);
        sb.append(", progress=");
        sb.append(this.LIZIZ);
        sb.append(", specialBonus=");
        sb.append(this.LIZJ);
        sb.append(", coolDownStatusConfig=");
        sb.append(this.LIZLLL);
        sb.append(", activationStatusConfig=");
        sb.append(this.LJ);
        sb.append(", suppressionInfoConfig=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1855870yHm() {
        this(false, 0.0f, 0, null, null, null);
    }

    public final boolean equals(Object obj) {
        C1855870yHm c1855870yHm;
        if (obj instanceof C1855870yHm) {
            c1855870yHm = (C1855870yHm) obj;
        } else {
            c1855870yHm = null;
        }
        if (c1855870yHm == null || c1855870yHm.LIZ != this.LIZ || c1855870yHm.LIZIZ != this.LIZIZ || c1855870yHm.LIZJ != this.LIZJ || !Intrinsics.areEqual(c1855870yHm.LIZLLL, this.LIZLLL) || !Intrinsics.areEqual(c1855870yHm.LJ, this.LJ) || !Intrinsics.areEqual(c1855870yHm.LJFF, this.LJFF)) {
            return false;
        }
        return true;
    }

    public C1855870yHm(boolean z, float f, int i, C504940JkP c504940JkP, C504940JkP c504940JkP2, C504950JkQ c504950JkQ) {
        this.LIZ = z;
        this.LIZIZ = f;
        this.LIZJ = i;
        this.LIZLLL = c504940JkP;
        this.LJ = c504940JkP2;
        this.LJFF = c504950JkQ;
    }
}
