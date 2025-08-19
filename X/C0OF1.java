package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.playback.ReplayCards;
import com.bytedance.android.ec.model.response.ECRitTag;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OF1, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OF1 implements InterfaceC374030Eek {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public C0OFQ LIZJ;
    public final C0OFG LIZLLL;
    public final ECUrlModel LJ;
    public final String LJFF;
    public final ECRitTag LJI;
    public final C620240OEh LJII;
    public final C620370OEu LJIIIIZZ;
    public final C0OFI LJIIIZ;
    public final C620380OEv LJIIJ;
    public final C620270OEk LJIIJJI;
    public final ReplayCards LJIIL;
    public final C0OFQ LJIILIIL;
    public final C620300OEn LJIILJJIL;
    public final boolean LJIILL;

    public C0OF1() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0OF1)) {
            return false;
        }
        C0OF1 c0of1 = (C0OF1) obj;
        return this.LIZ == c0of1.LIZ && this.LIZIZ == c0of1.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0of1.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0of1.LIZLLL) && Intrinsics.areEqual(this.LJ, c0of1.LJ) && Intrinsics.areEqual(this.LJFF, c0of1.LJFF) && Intrinsics.areEqual(this.LJI, c0of1.LJI) && Intrinsics.areEqual(this.LJII, c0of1.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c0of1.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c0of1.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c0of1.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c0of1.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c0of1.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c0of1.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c0of1.LJIILJJIL) && this.LJIILL == c0of1.LJIILL;
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        C0OFQ c0ofq = this.LIZJ;
        int iHashCode = (i + (c0ofq == null ? 0 : c0ofq.hashCode())) * 31;
        C0OFG c0ofg = this.LIZLLL;
        int iHashCode2 = (iHashCode + (c0ofg == null ? 0 : c0ofg.hashCode())) * 31;
        ECUrlModel eCUrlModel = this.LJ;
        int iHashCode3 = (iHashCode2 + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31;
        String str = this.LJFF;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        ECRitTag eCRitTag = this.LJI;
        int iHashCode5 = (iHashCode4 + (eCRitTag == null ? 0 : eCRitTag.hashCode())) * 31;
        C620240OEh c620240OEh = this.LJII;
        int iHashCode6 = (iHashCode5 + (c620240OEh == null ? 0 : c620240OEh.hashCode())) * 31;
        C620370OEu c620370OEu = this.LJIIIIZZ;
        int iHashCode7 = (iHashCode6 + (c620370OEu == null ? 0 : c620370OEu.hashCode())) * 31;
        C0OFI c0ofi = this.LJIIIZ;
        int iHashCode8 = (iHashCode7 + (c0ofi == null ? 0 : c0ofi.hashCode())) * 31;
        C620380OEv c620380OEv = this.LJIIJ;
        int iHashCode9 = (iHashCode8 + (c620380OEv == null ? 0 : c620380OEv.hashCode())) * 31;
        C620270OEk c620270OEk = this.LJIIJJI;
        int iHashCode10 = (iHashCode9 + (c620270OEk == null ? 0 : c620270OEk.hashCode())) * 31;
        ReplayCards replayCards = this.LJIIL;
        int iHashCode11 = (iHashCode10 + (replayCards == null ? 0 : replayCards.hashCode())) * 31;
        C0OFQ c0ofq2 = this.LJIILIIL;
        int iHashCode12 = (iHashCode11 + (c0ofq2 == null ? 0 : c0ofq2.hashCode())) * 31;
        C620300OEn c620300OEn = this.LJIILJJIL;
        return ((iHashCode12 + (c620300OEn != null ? c620300OEn.hashCode() : 0)) * 31) + (this.LJIILL ? 1231 : 1237);
    }

    public final String toString() {
        return "ExplainPlaybackState(isLoading=" + this.LIZ + ", showBackToLive=" + this.LIZIZ + ", videoInfoEntity=" + this.LIZJ + ", promotionInfo=" + this.LIZLLL + ", backgroundPic=" + this.LJ + ", headerTitle=" + this.LJFF + ", commentaryTag=" + this.LJI + ", topRightButtonEntity=" + this.LJII + ", bottomEnterLiveEntity=" + this.LJIIIIZZ + ", authorInfoEntity=" + this.LJIIIZ + ", replayViewCntEntity=" + this.LJIIJ + ", bottomLivingButtonEntity=" + this.LJIIJJI + ", replayCards=" + this.LJIIL + ", videoInfoEntityV2=" + this.LJIILIIL + ", interactionEntity=" + this.LJIILJJIL + ", showCart=" + this.LJIILL + ')';
    }

    public /* synthetic */ C0OF1(int i) {
        this(true, false, null, null, null, null, null, null, null, null, null, null, null, null, null, false);
    }

    public C0OF1(boolean z, boolean z2, C0OFQ c0ofq, C0OFG c0ofg, ECUrlModel eCUrlModel, String str, ECRitTag eCRitTag, C620240OEh c620240OEh, C620370OEu c620370OEu, C0OFI c0ofi, C620380OEv c620380OEv, C620270OEk c620270OEk, ReplayCards replayCards, C0OFQ c0ofq2, C620300OEn c620300OEn, boolean z3) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = c0ofq;
        this.LIZLLL = c0ofg;
        this.LJ = eCUrlModel;
        this.LJFF = str;
        this.LJI = eCRitTag;
        this.LJII = c620240OEh;
        this.LJIIIIZZ = c620370OEu;
        this.LJIIIZ = c0ofi;
        this.LJIIJ = c620380OEv;
        this.LJIIJJI = c620270OEk;
        this.LJIIL = replayCards;
        this.LJIILIIL = c0ofq2;
        this.LJIILJJIL = c620300OEn;
        this.LJIILL = z3;
    }

    public static C0OF1 LIZ(C0OF1 c0of1, boolean z, boolean z2, C0OFQ c0ofq, C0OFG c0ofg, ECUrlModel eCUrlModel, String str, ECRitTag eCRitTag, C620240OEh c620240OEh, C620370OEu c620370OEu, C0OFI c0ofi, C620380OEv c620380OEv, C620270OEk c620270OEk, ReplayCards replayCards, C0OFQ c0ofq2, C620300OEn c620300OEn, boolean z3, int i) {
        boolean z4 = z3;
        C620300OEn c620300OEn2 = c620300OEn;
        C0OFQ c0ofq3 = c0ofq2;
        ReplayCards replayCards2 = replayCards;
        C620270OEk c620270OEk2 = c620270OEk;
        C620380OEv c620380OEv2 = c620380OEv;
        C0OFI c0ofi2 = c0ofi;
        C620370OEu c620370OEu2 = c620370OEu;
        C620240OEh c620240OEh2 = c620240OEh;
        ECRitTag eCRitTag2 = eCRitTag;
        String str2 = str;
        ECUrlModel eCUrlModel2 = eCUrlModel;
        C0OFG c0ofg2 = c0ofg;
        C0OFQ c0ofq4 = c0ofq;
        boolean z5 = z2;
        boolean z6 = z;
        if ((i & 1) != 0) {
            z6 = c0of1.LIZ;
        }
        if ((i & 2) != 0) {
            z5 = c0of1.LIZIZ;
        }
        if ((i & 4) != 0) {
            c0ofq4 = c0of1.LIZJ;
        }
        if ((i & 8) != 0) {
            c0ofg2 = c0of1.LIZLLL;
        }
        if ((i & 16) != 0) {
            eCUrlModel2 = c0of1.LJ;
        }
        if ((i & 32) != 0) {
            str2 = c0of1.LJFF;
        }
        if ((i & 64) != 0) {
            eCRitTag2 = c0of1.LJI;
        }
        if ((i & 128) != 0) {
            c620240OEh2 = c0of1.LJII;
        }
        if ((i & 256) != 0) {
            c620370OEu2 = c0of1.LJIIIIZZ;
        }
        if ((i & 512) != 0) {
            c0ofi2 = c0of1.LJIIIZ;
        }
        if ((i & 1024) != 0) {
            c620380OEv2 = c0of1.LJIIJ;
        }
        if ((i & 2048) != 0) {
            c620270OEk2 = c0of1.LJIIJJI;
        }
        if ((i & 4096) != 0) {
            replayCards2 = c0of1.LJIIL;
        }
        if ((i & 8192) != 0) {
            c0ofq3 = c0of1.LJIILIIL;
        }
        if ((i & 16384) != 0) {
            c620300OEn2 = c0of1.LJIILJJIL;
        }
        if ((i & 32768) != 0) {
            z4 = c0of1.LJIILL;
        }
        c0of1.getClass();
        return new C0OF1(z6, z5, c0ofq4, c0ofg2, eCUrlModel2, str2, eCRitTag2, c620240OEh2, c620370OEu2, c0ofi2, c620380OEv2, c620270OEk2, replayCards2, c0ofq3, c620300OEn2, z4);
    }
}
