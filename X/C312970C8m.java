package X;

import com.bytedance.android.live.browser.jsbridge.base.PaidLinkMicApplyParamModel;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkMatchType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C8m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C312970C8m {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public final int LIZLLL;
    public final LinkMatchType LJ;
    public final boolean LJFF;
    public final String LJI;
    public String LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public int LJIILIIL;
    public InterfaceC270600AcJ LJIILJJIL;
    public PaidLinkMicApplyParamModel.PaidLinkMicApplyPaidLinkmicDiscountInfo LJIILL;
    public boolean LJIILLIIL;
    public int LJIIZILJ;

    public C312970C8m() {
        this(0, 0, 0, 0, null, false, null, null, 0, 0, 0, false, false, 0, null, null, 0, 262143);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C312970C8m)) {
            return false;
        }
        C312970C8m c312970C8m = (C312970C8m) obj;
        return this.LIZ == c312970C8m.LIZ && this.LIZIZ == c312970C8m.LIZIZ && this.LIZJ == c312970C8m.LIZJ && this.LIZLLL == c312970C8m.LIZLLL && this.LJ == c312970C8m.LJ && this.LJFF == c312970C8m.LJFF && Intrinsics.areEqual(this.LJI, c312970C8m.LJI) && Intrinsics.areEqual(this.LJII, c312970C8m.LJII) && this.LJIIIIZZ == c312970C8m.LJIIIIZZ && this.LJIIIZ == c312970C8m.LJIIIZ && this.LJIIJ == c312970C8m.LJIIJ && this.LJIIJJI == c312970C8m.LJIIJJI && this.LJIIL == c312970C8m.LJIIL && this.LJIILIIL == c312970C8m.LJIILIIL && Intrinsics.areEqual(this.LJIILJJIL, c312970C8m.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c312970C8m.LJIILL) && this.LJIILLIIL == c312970C8m.LJIILLIIL && this.LJIIZILJ == c312970C8m.LJIIZILJ;
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((((((((((((((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ.hashCode()) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ) * 31) + this.LJIIIZ) * 31) + this.LJIIJ) * 31) + (this.LJIIJJI ? 1231 : 1237)) * 31) + (this.LJIIL ? 1231 : 1237)) * 31) + this.LJIILIIL) * 31;
        InterfaceC270600AcJ interfaceC270600AcJ = this.LJIILJJIL;
        int iHashCode2 = (iHashCode + (interfaceC270600AcJ == null ? 0 : interfaceC270600AcJ.hashCode())) * 31;
        PaidLinkMicApplyParamModel.PaidLinkMicApplyPaidLinkmicDiscountInfo paidLinkMicApplyPaidLinkmicDiscountInfo = this.LJIILL;
        return ((((iHashCode2 + (paidLinkMicApplyPaidLinkmicDiscountInfo != null ? paidLinkMicApplyPaidLinkmicDiscountInfo.hashCode() : 0)) * 31) + (this.LJIILLIIL ? 1231 : 1237)) * 31) + this.LJIIZILJ;
    }

    public final String toString() {
        return "ApplyParams(position=" + this.LIZ + ", applySource=" + this.LIZIZ + ", applyType=" + this.LIZJ + ", layout=" + this.LIZLLL + ", matchType=" + this.LJ + ", isFollowApply=" + this.LJFF + ", taskName=" + this.LJI + ", fromSource=" + this.LJII + ", teamId=" + this.LJIIIIZZ + ", paidCount=" + this.LJIIIZ + ", limitTime=" + this.LJIIJ + ", isAnonymous=" + this.LJIIJJI + ", useMemberBenefits=" + this.LJIIL + ", memberDiscountAmount=" + this.LJIILIIL + ", applyCallback=" + this.LJIILJJIL + ", linkmicDiscountInfo=" + this.LJIILL + ", jumpFollow=" + this.LJIILLIIL + ", linkType=" + this.LJIIZILJ + ')';
    }

    public C312970C8m(int i, int i2, int i3, int i4, LinkMatchType linkMatchType, boolean z, String str, String str2, int i5, int i6, int i7, boolean z2, boolean z3, int i8, InterfaceC270600AcJ interfaceC270600AcJ, PaidLinkMicApplyParamModel.PaidLinkMicApplyPaidLinkmicDiscountInfo paidLinkMicApplyPaidLinkmicDiscountInfo, int i9, int i10) {
        int i11 = i3;
        int i12 = i2;
        String taskName = str;
        boolean z4 = z;
        LinkMatchType matchType = linkMatchType;
        int i13 = i4;
        boolean z5 = z2;
        int i14 = i7;
        int i15 = i6;
        int i16 = i5;
        int i17 = i9;
        InterfaceC270600AcJ interfaceC270600AcJ2 = interfaceC270600AcJ;
        int i18 = i8;
        boolean z6 = z3;
        int i19 = (i10 & 1) != 0 ? -1 : i;
        i12 = (i10 & 2) != 0 ? 100 : i12;
        i11 = (i10 & 4) != 0 ? 0 : i11;
        i13 = (i10 & 8) != 0 ? 0 : i13;
        matchType = (i10 & 16) != 0 ? LinkMatchType.NONE : matchType;
        z4 = (i10 & 32) != 0 ? false : z4;
        taskName = (i10 & 64) != 0 ? "" : taskName;
        String fromSource = (i10 & 128) == 0 ? str2 : "";
        i16 = (i10 & 256) != 0 ? 0 : i16;
        i15 = (i10 & 512) != 0 ? 0 : i15;
        i14 = (i10 & 1024) != 0 ? 0 : i14;
        z5 = (i10 & 2048) != 0 ? false : z5;
        z6 = (i10 & 4096) != 0 ? false : z6;
        i18 = (i10 & 8192) != 0 ? 0 : i18;
        interfaceC270600AcJ2 = (i10 & 16384) != 0 ? null : interfaceC270600AcJ2;
        PaidLinkMicApplyParamModel.PaidLinkMicApplyPaidLinkmicDiscountInfo paidLinkMicApplyPaidLinkmicDiscountInfo2 = (32768 & i10) == 0 ? paidLinkMicApplyPaidLinkmicDiscountInfo : null;
        i17 = (i10 & 131072) != 0 ? 0 : i17;
        Intrinsics.checkNotNullParameter(matchType, "matchType");
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        Intrinsics.checkNotNullParameter(fromSource, "fromSource");
        this.LIZ = i19;
        this.LIZIZ = i12;
        this.LIZJ = i11;
        this.LIZLLL = i13;
        this.LJ = matchType;
        this.LJFF = z4;
        this.LJI = taskName;
        this.LJII = fromSource;
        this.LJIIIIZZ = i16;
        this.LJIIIZ = i15;
        this.LJIIJ = i14;
        this.LJIIJJI = z5;
        this.LJIIL = z6;
        this.LJIILIIL = i18;
        this.LJIILJJIL = interfaceC270600AcJ2;
        this.LJIILL = paidLinkMicApplyPaidLinkmicDiscountInfo2;
        this.LJIILLIIL = false;
        this.LJIIZILJ = i17;
    }
}
