package X;

import com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pxg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C666050Pxg extends C663070Pss {
    public final int LJIJJ;
    public LinkmicPositionItem LJIJJLI;
    public C662760PsN LJIL;
    public final boolean LJJ;
    public final boolean LJJI;
    public boolean LJJIFFI;
    public boolean LJJII;
    public final boolean LJJIII;
    public final boolean LJJIIJ;

    @Override // X.C663070Pss
    public final void LJIIJ() {
        this.LJJII = true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C666050Pxg)) {
            return false;
        }
        C666050Pxg c666050Pxg = (C666050Pxg) obj;
        return this.LJIJJ == c666050Pxg.LJIJJ && Intrinsics.areEqual(this.LJIJJLI, c666050Pxg.LJIJJLI) && Intrinsics.areEqual(this.LJIL, c666050Pxg.LJIL) && this.LJJ == c666050Pxg.LJJ && this.LJJI == c666050Pxg.LJJI && this.LJJIFFI == c666050Pxg.LJJIFFI && this.LJJII == c666050Pxg.LJJII && this.LJJIII == c666050Pxg.LJJIII && this.LJJIIJ == c666050Pxg.LJJIIJ;
    }

    public final int hashCode() {
        int i = this.LJIJJ * 31;
        LinkmicPositionItem linkmicPositionItem = this.LJIJJLI;
        int iHashCode = (i + (linkmicPositionItem == null ? 0 : linkmicPositionItem.hashCode())) * 31;
        C662760PsN c662760PsN = this.LJIL;
        return ((((((((((((iHashCode + (c662760PsN != null ? c662760PsN.hashCode() : 0)) * 31) + (this.LJJ ? 1231 : 1237)) * 31) + (this.LJJI ? 1231 : 1237)) * 31) + (this.LJJIFFI ? 1231 : 1237)) * 31) + (this.LJJII ? 1231 : 1237)) * 31) + (this.LJJIII ? 1231 : 1237)) * 31) + (this.LJJIIJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LastEmptyItemData(position=");
        sb.append(this.LJIJJ);
        sb.append(", positionNameItem=");
        sb.append(this.LJIJJLI);
        sb.append(", friendOnlineInviteeInfo=");
        sb.append(this.LJIL);
        sb.append(", isPaidLinkOn=");
        sb.append(this.LJJ);
        sb.append(", isGuestBattleShowing=");
        sb.append(this.LJJI);
        sb.append(", isSelfInteracting=");
        sb.append(this.LJJIFFI);
        sb.append(", isInviteGuideOn=");
        sb.append(this.LJJII);
        sb.append(", isFromFeed=");
        sb.append(this.LJJIII);
        sb.append(", isThemedCompetitionOn=");
        sb.append(this.LJJIIJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.C663070Pss
    public final C662760PsN LIZ() {
        return this.LJIL;
    }

    @Override // X.C663070Pss
    public final int LIZIZ() {
        return this.LJIJJ;
    }

    @Override // X.C663070Pss
    public final LinkmicPositionItem LIZJ() {
        return this.LJIJJLI;
    }

    @Override // X.C663070Pss
    public final boolean LIZLLL() {
        return this.LJJIII;
    }

    @Override // X.C663070Pss
    public final boolean LJ() {
        return this.LJJI;
    }

    @Override // X.C663070Pss
    public final boolean LJFF() {
        return this.LJJII;
    }

    @Override // X.C663070Pss
    public final boolean LJI() {
        return this.LJJ;
    }

    @Override // X.C663070Pss
    public final boolean LJII() {
        return this.LJJIFFI;
    }

    @Override // X.C663070Pss
    public final boolean LJIIIIZZ() {
        return this.LJJIIJ;
    }

    @Override // X.C663070Pss
    public final void LJIIIZ(C662760PsN c662760PsN) {
        this.LJIL = c662760PsN;
    }

    @Override // X.C663070Pss
    public final void LJIIJJI(LinkmicPositionItem linkmicPositionItem) {
        this.LJIJJLI = linkmicPositionItem;
    }

    @Override // X.C663070Pss
    public final void LJIIL(boolean z) {
        this.LJJIFFI = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C666050Pxg(int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i2) {
        boolean z6 = z4;
        boolean z7 = z2;
        boolean z8 = z3;
        boolean z9 = z5;
        boolean z10 = (i2 & 8) != 0 ? false : z;
        z7 = (i2 & 16) != 0 ? false : z7;
        z8 = (i2 & 32) != 0 ? false : z8;
        z6 = (i2 & 128) != 0 ? false : z6;
        z9 = (i2 & 256) != 0 ? false : z9;
        super(i, null, null, z10, z7, z8, false, z6, z9, 512);
        this.LJIJJ = i;
        this.LJIJJLI = null;
        this.LJIL = null;
        this.LJJ = z10;
        this.LJJI = z7;
        this.LJJIFFI = z8;
        this.LJJII = false;
        this.LJJIII = z6;
        this.LJJIIJ = z9;
    }
}
