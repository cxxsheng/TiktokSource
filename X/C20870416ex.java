package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16ex, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20870416ex {
    public static final /* synthetic */ int LJIILLIIL = 0;
    public final int LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final boolean LJFF;
    public final Map<Long, String> LJI;
    public final Map<Long, String> LJII;
    public final Map<Long, String> LJIIIIZZ;
    public final Map<Long, String> LJIIIZ;
    public final C20891416iL LJIIJ;
    public final C20892516iW LJIIJJI;
    public final boolean LJIIL;
    public final boolean LJIILIIL;
    public final boolean LJIILJJIL;
    public final boolean LJIILL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20870416ex)) {
            return false;
        }
        C20870416ex c20870416ex = (C20870416ex) obj;
        return this.LIZ == c20870416ex.LIZ && Intrinsics.areEqual(this.LIZIZ, c20870416ex.LIZIZ) && this.LIZJ == c20870416ex.LIZJ && this.LIZLLL == c20870416ex.LIZLLL && this.LJ == c20870416ex.LJ && this.LJFF == c20870416ex.LJFF && Intrinsics.areEqual(this.LJI, c20870416ex.LJI) && Intrinsics.areEqual(this.LJII, c20870416ex.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c20870416ex.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c20870416ex.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c20870416ex.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c20870416ex.LJIIJJI) && this.LJIIL == c20870416ex.LJIIL && this.LJIILIIL == c20870416ex.LJIILIIL && this.LJIILJJIL == c20870416ex.LJIILJJIL && this.LJIILL == c20870416ex.LJIILL;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31;
        long j = this.LIZJ;
        int iHashCode2 = (((((((((((((((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode()) * 31) + this.LJIIIZ.hashCode()) * 31;
        C20891416iL c20891416iL = this.LJIIJ;
        int iHashCode3 = (iHashCode2 + (c20891416iL == null ? 0 : c20891416iL.hashCode())) * 31;
        C20892516iW c20892516iW = this.LJIIJJI;
        return ((((((((iHashCode3 + (c20892516iW != null ? c20892516iW.hashCode() : 0)) * 31) + (this.LJIIL ? 1231 : 1237)) * 31) + (this.LJIILIIL ? 1231 : 1237)) * 31) + (this.LJIILJJIL ? 1231 : 1237)) * 31) + (this.LJIILL ? 1231 : 1237);
    }

    public final String toString() {
        return "RevLinkAnchorLaunchParam(scene=" + this.LIZ + ", selfLinkerID=" + this.LIZIZ + ", channelID=" + this.LIZJ + ", containerWidth=" + this.LIZLLL + ", containerHeight=" + this.LJ + ", selfIsPKStarter=" + this.LJFF + ", rtcData=" + this.LJI + ", liveCoreData=" + this.LJII + ", indexRtcData=" + this.LJIIIIZZ + ", indexLiveCoreData=" + this.LJIIIZ + ", multiLinkAnchorLaunchContext=" + this.LJIIJ + ", pkAnchorLaunchContext=" + this.LJIIJJI + ", hasStartRtc=" + this.LJIIL + ", needJoinChannel=" + this.LJIILIIL + ", isMergeSceneSwitchData=" + this.LJIILJJIL + ", resetPKDataContext=" + this.LJIILL + ')';
    }

    public C20870416ex(int i, String selfLinkerID, long j, int i2, int i3, boolean z, Map<Long, String> rtcData, Map<Long, String> liveCoreData, Map<Long, String> indexRtcData, Map<Long, String> indexLiveCoreData, C20891416iL c20891416iL, C20892516iW c20892516iW, boolean z2, boolean z3, boolean z4, boolean z5) {
        Intrinsics.checkNotNullParameter(selfLinkerID, "selfLinkerID");
        Intrinsics.checkNotNullParameter(rtcData, "rtcData");
        Intrinsics.checkNotNullParameter(liveCoreData, "liveCoreData");
        Intrinsics.checkNotNullParameter(indexRtcData, "indexRtcData");
        Intrinsics.checkNotNullParameter(indexLiveCoreData, "indexLiveCoreData");
        this.LIZ = i;
        this.LIZIZ = selfLinkerID;
        this.LIZJ = j;
        this.LIZLLL = i2;
        this.LJ = i3;
        this.LJFF = z;
        this.LJI = rtcData;
        this.LJII = liveCoreData;
        this.LJIIIIZZ = indexRtcData;
        this.LJIIIZ = indexLiveCoreData;
        this.LJIIJ = c20891416iL;
        this.LJIIJJI = c20892516iW;
        this.LJIIL = z2;
        this.LJIILIIL = z3;
        this.LJIILJJIL = z4;
        this.LJIILL = z5;
    }
}
