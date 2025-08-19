package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xRa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1823510xRa {
    public final C1823500xRZ LIZ;
    public final C1759070vle LIZIZ;
    public final C1823530xRc LIZJ;
    public final C1823520xRb LIZLLL;
    public final C958740awn LJ;
    public final C958740awn LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1823510xRa)) {
            return false;
        }
        C1823510xRa c1823510xRa = (C1823510xRa) obj;
        return Intrinsics.areEqual(this.LIZ, c1823510xRa.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1823510xRa.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1823510xRa.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1823510xRa.LIZLLL) && Intrinsics.areEqual(this.LJ, c1823510xRa.LJ) && Intrinsics.areEqual(this.LJFF, c1823510xRa.LJFF);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C1759070vle c1759070vle = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1759070vle == null ? 0 : c1759070vle.hashCode())) * 31;
        C1823530xRc c1823530xRc = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c1823530xRc == null ? 0 : c1823530xRc.hashCode())) * 31;
        C1823520xRb c1823520xRb = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c1823520xRb == null ? 0 : c1823520xRb.hashCode())) * 31;
        C958740awn c958740awn = this.LJ;
        int iHashCode5 = (iHashCode4 + (c958740awn == null ? 0 : c958740awn.hashCode())) * 31;
        C958740awn c958740awn2 = this.LJFF;
        return iHashCode5 + (c958740awn2 != null ? c958740awn2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XrOverallPerformanceEntity(commonParam=");
        sb.append(this.LIZ);
        sb.append(", memoryEntity=");
        sb.append(this.LIZIZ);
        sb.append(", pssMemoryEntity=");
        sb.append(this.LIZJ);
        sb.append(", batteryEntity=");
        sb.append(this.LIZLLL);
        sb.append(", localRtcParam=");
        sb.append(this.LJ);
        sb.append(", remoteRtcParam=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1823510xRa(C1823500xRZ commonParam, C1759070vle c1759070vle, C1823530xRc c1823530xRc, C1823520xRb c1823520xRb, C958740awn c958740awn, C958740awn c958740awn2) {
        Intrinsics.checkNotNullParameter(commonParam, "commonParam");
        this.LIZ = commonParam;
        this.LIZIZ = c1759070vle;
        this.LIZJ = c1823530xRc;
        this.LIZLLL = c1823520xRb;
        this.LJ = c958740awn;
        this.LJFF = c958740awn2;
    }
}
