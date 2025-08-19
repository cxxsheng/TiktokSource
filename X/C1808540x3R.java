package X;

import O.O;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0x3R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1808540x3R {
    public final String LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final int LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final boolean LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1808540x3R)) {
            return false;
        }
        C1808540x3R c1808540x3R = (C1808540x3R) obj;
        return Intrinsics.areEqual(this.LIZ, c1808540x3R.LIZ) && this.LIZIZ == c1808540x3R.LIZIZ && this.LIZJ == c1808540x3R.LIZJ && this.LIZLLL == c1808540x3R.LIZLLL && Intrinsics.areEqual(this.LJ, c1808540x3R.LJ) && Intrinsics.areEqual(this.LJFF, c1808540x3R.LJFF) && this.LJI == c1808540x3R.LJI && Intrinsics.areEqual(this.LJII, c1808540x3R.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1808540x3R.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1808540x3R.LJIIIZ) && this.LJIIJ == c1808540x3R.LJIIJ;
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI) * 31;
        String str = this.LJII;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJIIIIZZ;
        return ((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LJIIIZ.hashCode()) * 31) + (this.LJIIJ ? 1231 : 1237);
    }

    public final String toString() {
        return O.C("MiniAppShortVideoPublishEvent(creationId=", this.LIZ, ", isPublishFinalSuccess=", Boolean.valueOf(this.LIZIZ), ", isPublishCancel=", Boolean.valueOf(this.LIZJ), ", hasAnchorAttach=", Boolean.valueOf(this.LIZLLL), ", usedStickerId=", this.LJ, ", shareBgmId=", this.LJFF, ", shareBgmStatusCode=", Integer.valueOf(this.LJI), ", anchorAppId=", this.LJII, ", groupId=", this.LJIIIIZZ, ", type=", this.LJIIIZ, ", isFromShortCutPublish=", Boolean.valueOf(this.LJIIJ), ')');
    }

    public C1808540x3R(String creationId, boolean z, boolean z2, boolean z3, String usedStickerId, String shareBgmId, int i, String str, String str2, String type, boolean z4) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(usedStickerId, "usedStickerId");
        Intrinsics.checkNotNullParameter(shareBgmId, "shareBgmId");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = creationId;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = z3;
        this.LJ = usedStickerId;
        this.LJFF = shareBgmId;
        this.LJI = i;
        this.LJII = str;
        this.LJIIIIZZ = str2;
        this.LJIIIZ = type;
        this.LJIIJ = z4;
    }
}
