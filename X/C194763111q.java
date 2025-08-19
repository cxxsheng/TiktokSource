package X;

import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.111q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194763111q extends AnonymousClass1110 {
    public final boolean LIZ;
    public final int LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final boolean LJ;
    public final int LJFF;
    public final int LJI;
    public final LogPbBean LJII;
    public final boolean LJIIIIZZ;
    public final int LJIIIZ;
    public final String LJIIJ;
    public final C194764111r<Object> LJIIJJI;
    public final int LJIIL;
    public final String LJIILIIL;
    public final boolean LJIILJJIL;
    public final boolean LJIILL;
    public final int LJIILLIIL;

    public C194763111q() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C194763111q)) {
            return false;
        }
        C194763111q c194763111q = (C194763111q) obj;
        return this.LIZ == c194763111q.LIZ && this.LIZIZ == c194763111q.LIZIZ && this.LIZJ == c194763111q.LIZJ && this.LIZLLL == c194763111q.LIZLLL && this.LJ == c194763111q.LJ && this.LJFF == c194763111q.LJFF && this.LJI == c194763111q.LJI && Intrinsics.areEqual(this.LJII, c194763111q.LJII) && this.LJIIIIZZ == c194763111q.LJIIIIZZ && this.LJIIIZ == c194763111q.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c194763111q.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c194763111q.LJIIJJI) && this.LJIIL == c194763111q.LJIIL && Intrinsics.areEqual(this.LJIILIIL, c194763111q.LJIILIIL) && this.LJIILJJIL == c194763111q.LJIILJJIL && this.LJIILL == c194763111q.LJIILL && this.LJIILLIIL == c194763111q.LJIILLIIL;
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ) * 31;
        long j = this.LIZJ;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZLLL;
        int i3 = (((((((i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (this.LJ ? 1231 : 1237)) * 31) + this.LJFF) * 31) + this.LJI) * 31;
        LogPbBean logPbBean = this.LJII;
        int iHashCode = (((((((((((i3 + (logPbBean == null ? 0 : logPbBean.hashCode())) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31) + this.LJIIIZ) * 31) + this.LJIIJ.hashCode()) * 31) + this.LJIIJJI.hashCode()) * 31) + this.LJIIL) * 31;
        String str = this.LJIILIIL;
        return ((((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + (this.LJIILJJIL ? 1231 : 1237)) * 31) + (this.LJIILL ? 1231 : 1237)) * 31) + this.LJIILLIIL;
    }

    public final String toString() {
        return "OtherFollowerListPayload(hasMore=" + this.LIZ + ", cursor=" + this.LIZIZ + ", maxTime=" + this.LIZJ + ", minTime=" + this.LIZLLL + ", recommendHasMore=" + this.LJ + ", loadTime=" + this.LJFF + ", lastLoadSize=" + this.LJI + ", logPb=" + this.LJII + ", isHotsoonHasMore=" + this.LJIIIIZZ + ", vcdCount=" + this.LJIIIZ + ", hotsoonText=" + this.LJIIJ + ", rawListState=" + this.LJIIJJI + ", footerInserted=" + this.LJIIL + ", storePage=" + this.LJIILIIL + ", originIsHotsoonHasMore=" + this.LJIILJJIL + ", originDyHasMore=" + this.LJIILL + ", mixCount=" + this.LJIILLIIL + ')';
    }

    @Override // X.AnonymousClass1110
    public final int LIZ() {
        return this.LJIIL;
    }

    @Override // X.AnonymousClass1110
    public final boolean LIZIZ() {
        return this.LIZ;
    }

    @Override // X.AnonymousClass1110
    public final String LIZJ() {
        return this.LJIIJ;
    }

    @Override // X.AnonymousClass1110
    public final int LIZLLL() {
        return this.LJI;
    }

    @Override // X.AnonymousClass1110
    public final int LJ() {
        return this.LJFF;
    }

    @Override // X.AnonymousClass1110
    public final boolean LJFF() {
        return this.LJIILL;
    }

    @Override // X.AnonymousClass1110
    public final boolean LJI() {
        return this.LJIILJJIL;
    }

    @Override // X.AnonymousClass1110
    public final C194764111r<Object> LJII() {
        return this.LJIIJJI;
    }

    @Override // X.AnonymousClass1110
    public final boolean LJIIIIZZ() {
        return this.LJIIIIZZ;
    }

    public /* synthetic */ C194763111q(int i) {
        this(true, 0, 0L, 0L, true, 0, 0, null, false, 0, "", new C194764111r((List) null, false, 7), 0, null, false, true, 0);
    }

    public C194763111q(boolean z, int i, long j, long j2, boolean z2, int i2, int i3, LogPbBean logPbBean, boolean z3, int i4, String hotsoonText, C194764111r<Object> rawListState, int i5, String str, boolean z4, boolean z5, int i6) {
        Intrinsics.checkNotNullParameter(hotsoonText, "hotsoonText");
        Intrinsics.checkNotNullParameter(rawListState, "rawListState");
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = j;
        this.LIZLLL = j2;
        this.LJ = z2;
        this.LJFF = i2;
        this.LJI = i3;
        this.LJII = logPbBean;
        this.LJIIIIZZ = z3;
        this.LJIIIZ = i4;
        this.LJIIJ = hotsoonText;
        this.LJIIJJI = rawListState;
        this.LJIIL = i5;
        this.LJIILIIL = str;
        this.LJIILJJIL = z4;
        this.LJIILL = z5;
        this.LJIILLIIL = i6;
    }

    public static C194763111q LJIIIZ(C194763111q c194763111q, boolean z, int i, long j, boolean z2, int i2, int i3, boolean z3, int i4, String str, C194764111r c194764111r, int i5, String str2, boolean z4, boolean z5, int i6, int i7) {
        long j2;
        LogPbBean logPbBean;
        int i8 = i6;
        String hotsoonText = str;
        int i9 = i4;
        String str3 = str2;
        int i10 = i2;
        boolean z6 = z2;
        int i11 = i5;
        boolean z7 = z3;
        long j3 = j;
        C194764111r rawListState = c194764111r;
        boolean z8 = z5;
        int i12 = i;
        boolean z9 = z4;
        int i13 = i3;
        boolean z10 = z;
        if ((i7 & 1) != 0) {
            z10 = c194763111q.LIZ;
        }
        if ((i7 & 2) != 0) {
            i12 = c194763111q.LIZIZ;
        }
        if ((i7 & 4) != 0) {
            j3 = c194763111q.LIZJ;
        }
        if ((i7 & 8) != 0) {
            j2 = c194763111q.LIZLLL;
        } else {
            j2 = 0;
        }
        if ((i7 & 16) != 0) {
            z6 = c194763111q.LJ;
        }
        if ((i7 & 32) != 0) {
            i10 = c194763111q.LJFF;
        }
        if ((i7 & 64) != 0) {
            i13 = c194763111q.LJI;
        }
        if ((i7 & 128) != 0) {
            logPbBean = c194763111q.LJII;
        } else {
            logPbBean = null;
        }
        if ((i7 & 256) != 0) {
            z7 = c194763111q.LJIIIIZZ;
        }
        if ((i7 & 512) != 0) {
            i9 = c194763111q.LJIIIZ;
        }
        if ((i7 & 1024) != 0) {
            hotsoonText = c194763111q.LJIIJ;
        }
        if ((i7 & 2048) != 0) {
            rawListState = c194763111q.LJIIJJI;
        }
        if ((i7 & 4096) != 0) {
            i11 = c194763111q.LJIIL;
        }
        if ((i7 & 8192) != 0) {
            str3 = c194763111q.LJIILIIL;
        }
        if ((i7 & 16384) != 0) {
            z9 = c194763111q.LJIILJJIL;
        }
        if ((32768 & i7) != 0) {
            z8 = c194763111q.LJIILL;
        }
        if ((i7 & LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP) != 0) {
            i8 = c194763111q.LJIILLIIL;
        }
        c194763111q.getClass();
        Intrinsics.checkNotNullParameter(hotsoonText, "hotsoonText");
        Intrinsics.checkNotNullParameter(rawListState, "rawListState");
        int i14 = i13;
        String str4 = hotsoonText;
        return new C194763111q(z10, i12, j3, j2, z6, i10, i14, logPbBean, z7, i9, str4, rawListState, i11, str3, z9, z8, i8);
    }
}
