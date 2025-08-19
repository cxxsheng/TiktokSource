package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aHX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C933160aHX implements InterfaceC374080Eep {
    public static final /* synthetic */ int LJIILLIIL = 0;
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final C0APH LJFF;
    public final C933190aHa LJI;
    public final C932890aH6 LJII;
    public final C932910aH8 LJIIIIZZ;
    public final C932900aH7 LJIIIZ;
    public final C933140aHV LJIIJ;
    public final C932580aGb LJIIJJI;
    public final int LJIIL;
    public final C932920aH9 LJIILIIL;
    public final boolean LJIILJJIL;
    public final C932930aHA LJIILL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C933160aHX)) {
            return false;
        }
        C933160aHX c933160aHX = (C933160aHX) obj;
        return this.LIZ == c933160aHX.LIZ && this.LIZIZ == c933160aHX.LIZIZ && this.LIZJ == c933160aHX.LIZJ && this.LIZLLL == c933160aHX.LIZLLL && this.LJ == c933160aHX.LJ && Intrinsics.areEqual(this.LJFF, c933160aHX.LJFF) && Intrinsics.areEqual(this.LJI, c933160aHX.LJI) && Intrinsics.areEqual(this.LJII, c933160aHX.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c933160aHX.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c933160aHX.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c933160aHX.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c933160aHX.LJIIJJI) && this.LJIIL == c933160aHX.LJIIL && Intrinsics.areEqual(this.LJIILIIL, c933160aHX.LJIILIIL) && this.LJIILJJIL == c933160aHX.LJIILJJIL && Intrinsics.areEqual(this.LJIILL, c933160aHX.LJIILL);
    }

    public final int hashCode() {
        int i = (((((((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        C0APH c0aph = this.LJFF;
        int iHashCode = (i + (c0aph == null ? 0 : c0aph.hashCode())) * 31;
        C933190aHa c933190aHa = this.LJI;
        int iHashCode2 = (iHashCode + (c933190aHa == null ? 0 : c933190aHa.hashCode())) * 31;
        C932890aH6 c932890aH6 = this.LJII;
        int iHashCode3 = (iHashCode2 + (c932890aH6 == null ? 0 : c932890aH6.hashCode())) * 31;
        C932910aH8 c932910aH8 = this.LJIIIIZZ;
        int iHashCode4 = (iHashCode3 + (c932910aH8 == null ? 0 : c932910aH8.hashCode())) * 31;
        C932900aH7 c932900aH7 = this.LJIIIZ;
        int iHashCode5 = (((iHashCode4 + (c932900aH7 == null ? 0 : c932900aH7.hashCode())) * 31) + this.LJIIJ.hashCode()) * 31;
        C932580aGb c932580aGb = this.LJIIJJI;
        int iHashCode6 = (((iHashCode5 + (c932580aGb == null ? 0 : c932580aGb.hashCode())) * 31) + this.LJIIL) * 31;
        C932920aH9 c932920aH9 = this.LJIILIIL;
        int iHashCode7 = (((iHashCode6 + (c932920aH9 == null ? 0 : c932920aH9.hashCode())) * 31) + (this.LJIILJJIL ? 1231 : 1237)) * 31;
        C932930aHA c932930aHA = this.LJIILL;
        return iHashCode7 + (c932930aHA != null ? c932930aHA.hashCode() : 0);
    }

    public final String toString() {
        return "LiveTabFeedChannelPageUIState(isRefreshing=" + this.LIZ + ", isError=" + this.LIZIZ + ", isEmpty=" + this.LIZJ + ", isFeedLoaded=" + this.LIZLLL + ", isRevisitLoaded=" + this.LJ + ", curTabItem=" + this.LJFF + ", previewData=" + this.LJI + ", componentOftenWatchData=" + this.LJII + ", componentPasterData=" + this.LJIIIIZZ + ", componentTabData=" + this.LJIIIZ + ", extraInfo=" + this.LJIIJ + ", feedFollowUpInfo=" + this.LJIIJJI + ", watchLayer=" + this.LJIIL + ", componentAppointmentData=" + this.LJIILIIL + ", needPin=" + this.LJIILJJIL + ", componentOperationData=" + this.LJIILL + ')';
    }

    public /* synthetic */ C933160aHX(C0APH c0aph, C932890aH6 c932890aH6, C932910aH8 c932910aH8, C932900aH7 c932900aH7, int i) {
        C933140aHV c933140aHV;
        int i2;
        C932890aH6 c932890aH62 = c932890aH6;
        C932900aH7 c932900aH72 = c932900aH7;
        C932910aH8 c932910aH82 = c932910aH8;
        C0APH c0aph2 = (i & 32) != 0 ? null : c0aph;
        c932890aH62 = (i & 128) != 0 ? null : c932890aH62;
        c932910aH82 = (i & 256) != 0 ? null : c932910aH82;
        c932900aH72 = (i & 512) != 0 ? null : c932900aH72;
        if ((i & 1024) != 0) {
            c933140aHV = new C933140aHV(null, null);
        } else {
            c933140aHV = null;
        }
        if ((i & 4096) != 0) {
            i2 = -1;
        } else {
            i2 = 0;
        }
        this(false, false, false, false, false, c0aph2, null, c932890aH62, c932910aH82, c932900aH72, c933140aHV, null, i2, null, false, null);
    }

    public C933160aHX(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, C0APH c0aph, C933190aHa c933190aHa, C932890aH6 c932890aH6, C932910aH8 c932910aH8, C932900aH7 c932900aH7, C933140aHV extraInfo, C932580aGb c932580aGb, int i, C932920aH9 c932920aH9, boolean z6, C932930aHA c932930aHA) {
        Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = z5;
        this.LJFF = c0aph;
        this.LJI = c933190aHa;
        this.LJII = c932890aH6;
        this.LJIIIIZZ = c932910aH8;
        this.LJIIIZ = c932900aH7;
        this.LJIIJ = extraInfo;
        this.LJIIJJI = c932580aGb;
        this.LJIIL = i;
        this.LJIILIIL = c932920aH9;
        this.LJIILJJIL = z6;
        this.LJIILL = c932930aHA;
    }

    public static C933160aHX LIZ(C933160aHX c933160aHX, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, C0APH c0aph, C933190aHa c933190aHa, C932890aH6 c932890aH6, C932910aH8 c932910aH8, C932900aH7 c932900aH7, C933140aHV c933140aHV, C932580aGb c932580aGb, int i, C932920aH9 c932920aH9, boolean z6, C932930aHA c932930aHA, int i2) {
        C932930aHA c932930aHA2 = c932930aHA;
        boolean z7 = z6;
        C932920aH9 c932920aH92 = c932920aH9;
        int i3 = i;
        C932580aGb c932580aGb2 = c932580aGb;
        C933140aHV extraInfo = c933140aHV;
        C932900aH7 c932900aH72 = c932900aH7;
        C932910aH8 c932910aH82 = c932910aH8;
        C932890aH6 c932890aH62 = c932890aH6;
        C933190aHa c933190aHa2 = c933190aHa;
        C0APH c0aph2 = c0aph;
        boolean z8 = z5;
        boolean z9 = z4;
        boolean z10 = z3;
        boolean z11 = z2;
        boolean z12 = z;
        if ((i2 & 1) != 0) {
            z12 = c933160aHX.LIZ;
        }
        if ((i2 & 2) != 0) {
            z11 = c933160aHX.LIZIZ;
        }
        if ((i2 & 4) != 0) {
            z10 = c933160aHX.LIZJ;
        }
        if ((i2 & 8) != 0) {
            z9 = c933160aHX.LIZLLL;
        }
        if ((i2 & 16) != 0) {
            z8 = c933160aHX.LJ;
        }
        if ((i2 & 32) != 0) {
            c0aph2 = c933160aHX.LJFF;
        }
        if ((i2 & 64) != 0) {
            c933190aHa2 = c933160aHX.LJI;
        }
        if ((i2 & 128) != 0) {
            c932890aH62 = c933160aHX.LJII;
        }
        if ((i2 & 256) != 0) {
            c932910aH82 = c933160aHX.LJIIIIZZ;
        }
        if ((i2 & 512) != 0) {
            c932900aH72 = c933160aHX.LJIIIZ;
        }
        if ((i2 & 1024) != 0) {
            extraInfo = c933160aHX.LJIIJ;
        }
        if ((i2 & 2048) != 0) {
            c932580aGb2 = c933160aHX.LJIIJJI;
        }
        if ((i2 & 4096) != 0) {
            i3 = c933160aHX.LJIIL;
        }
        if ((i2 & 8192) != 0) {
            c932920aH92 = c933160aHX.LJIILIIL;
        }
        if ((i2 & 16384) != 0) {
            z7 = c933160aHX.LJIILJJIL;
        }
        if ((i2 & 32768) != 0) {
            c932930aHA2 = c933160aHX.LJIILL;
        }
        c933160aHX.getClass();
        Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
        return new C933160aHX(z12, z11, z10, z9, z8, c0aph2, c933190aHa2, c932890aH62, c932910aH82, c932900aH72, extraInfo, c932580aGb2, i3, c932920aH92, z7, c932930aHA2);
    }
}
