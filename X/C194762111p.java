package X;

import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.111p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194762111p extends C111L {
    public final boolean LJIIIIZZ;
    public final User LJIIIZ;
    public final int LJIIJ;
    public final String LJIIJJI;
    public final boolean LJIIL;
    public final int LJIILIIL;
    public final long LJIILJJIL;
    public final long LJIILL;
    public final boolean LJIILLIIL;
    public final int LJIIZILJ;
    public final int LJIJ;
    public final LogPbBean LJIJI;
    public final C194764111r<Object> LJIJJ;
    public final int LJIJJLI;
    public final String LJIL;
    public final boolean LJJ;
    public final boolean LJJI;
    public final int LJJIFFI;

    public C194762111p() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C194762111p)) {
            return false;
        }
        C194762111p c194762111p = (C194762111p) obj;
        return this.LJIIIIZZ == c194762111p.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c194762111p.LJIIIZ) && this.LJIIJ == c194762111p.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, c194762111p.LJIIJJI) && this.LJIIL == c194762111p.LJIIL && this.LJIILIIL == c194762111p.LJIILIIL && this.LJIILJJIL == c194762111p.LJIILJJIL && this.LJIILL == c194762111p.LJIILL && this.LJIILLIIL == c194762111p.LJIILLIIL && this.LJIIZILJ == c194762111p.LJIIZILJ && this.LJIJ == c194762111p.LJIJ && Intrinsics.areEqual(this.LJIJI, c194762111p.LJIJI) && Intrinsics.areEqual(this.LJIJJ, c194762111p.LJIJJ) && this.LJIJJLI == c194762111p.LJIJJLI && Intrinsics.areEqual(this.LJIL, c194762111p.LJIL) && this.LJJ == c194762111p.LJJ && this.LJJI == c194762111p.LJJI && this.LJJIFFI == c194762111p.LJJIFFI;
    }

    public final int hashCode() {
        int i = (this.LJIIIIZZ ? 1231 : 1237) * 31;
        User user = this.LJIIIZ;
        int iHashCode = (((((((((i + (user == null ? 0 : user.hashCode())) * 31) + this.LJIIJ) * 31) + this.LJIIJJI.hashCode()) * 31) + (this.LJIIL ? 1231 : 1237)) * 31) + this.LJIILIIL) * 31;
        long j = this.LJIILJJIL;
        int i2 = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJIILL;
        int i3 = (((((((i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (this.LJIILLIIL ? 1231 : 1237)) * 31) + this.LJIIZILJ) * 31) + this.LJIJ) * 31;
        LogPbBean logPbBean = this.LJIJI;
        int iHashCode2 = (((((i3 + (logPbBean == null ? 0 : logPbBean.hashCode())) * 31) + this.LJIJJ.hashCode()) * 31) + this.LJIJJLI) * 31;
        String str = this.LJIL;
        return ((((((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + (this.LJJ ? 1231 : 1237)) * 31) + (this.LJJI ? 1231 : 1237)) * 31) + this.LJJIFFI;
    }

    public final String toString() {
        return "OtherFollowingListPayload(isHotsoonHasMore=" + this.LJIIIIZZ + ", remarkNameUser=" + this.LJIIIZ + ", vcdCount=" + this.LJIIJ + ", hotsoonText=" + this.LJIIJJI + ", hasMore=" + this.LJIIL + ", cursor=" + this.LJIILIIL + ", maxTime=" + this.LJIILJJIL + ", minTime=" + this.LJIILL + ", recommendHasMore=" + this.LJIILLIIL + ", loadTime=" + this.LJIIZILJ + ", lastLoadSize=" + this.LJIJ + ", logPb=" + this.LJIJI + ", rawListState=" + this.LJIJJ + ", footerInserted=" + this.LJIJJLI + ", storePage=" + this.LJIL + ", originIsHotsoonHasMore=" + this.LJJ + ", originDyHasMore=" + this.LJJI + ", mixCount=" + this.LJJIFFI + ')';
    }

    @Override // X.C111L
    public final int LIZ() {
        return this.LJIJJLI;
    }

    @Override // X.C111L
    public final boolean LIZIZ() {
        return this.LJIIL;
    }

    @Override // X.C111L
    public final String LIZJ() {
        return this.LJIIJJI;
    }

    @Override // X.C111L
    public final int LIZLLL() {
        return this.LJIJ;
    }

    @Override // X.C111L
    public final int LJ() {
        return this.LJIIZILJ;
    }

    @Override // X.C111L
    public final long LJFF() {
        return this.LJIILJJIL;
    }

    @Override // X.C111L
    public final C194764111r<Object> LJI() {
        return this.LJIJJ;
    }

    @Override // X.C111L
    public final boolean LJII() {
        return this.LJIIIIZZ;
    }

    public /* synthetic */ C194762111p(int i) {
        this(false, null, 0, "", true, 0, 0L, 0L, true, 0, 0, null, new C194764111r((List) null, false, 7), 0, null, false, true, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C194762111p(boolean z, User user, int i, String hotsoonText, boolean z2, int i2, long j, long j2, boolean z3, int i3, int i4, LogPbBean logPbBean, C194764111r<Object> rawListState, int i5, String str, boolean z4, boolean z5, int i6) {
        super(z, hotsoonText, z2, j, j2, i3, i4, rawListState, i5, z4, z5);
        Intrinsics.checkNotNullParameter(hotsoonText, "hotsoonText");
        Intrinsics.checkNotNullParameter(rawListState, "rawListState");
        this.LJIIIIZZ = z;
        this.LJIIIZ = user;
        this.LJIIJ = i;
        this.LJIIJJI = hotsoonText;
        this.LJIIL = z2;
        this.LJIILIIL = i2;
        this.LJIILJJIL = j;
        this.LJIILL = j2;
        this.LJIILLIIL = z3;
        this.LJIIZILJ = i3;
        this.LJIJ = i4;
        this.LJIJI = logPbBean;
        this.LJIJJ = rawListState;
        this.LJIJJLI = i5;
        this.LJIL = str;
        this.LJJ = z4;
        this.LJJI = z5;
        this.LJJIFFI = i6;
    }

    public static C194762111p LJIIIIZZ(C194762111p c194762111p, boolean z, int i, String str, boolean z2, int i2, long j, long j2, boolean z3, int i3, int i4, LogPbBean logPbBean, C194764111r c194764111r, int i5, String str2, boolean z4, boolean z5, int i6, int i7) {
        User user;
        int i8 = i6;
        boolean z6 = z5;
        boolean z7 = z4;
        String str3 = str2;
        C194764111r rawListState = c194764111r;
        int i9 = i4;
        int i10 = i3;
        boolean z8 = z3;
        long j3 = j2;
        int i11 = i5;
        long j4 = j;
        int i12 = i2;
        boolean z9 = z2;
        String hotsoonText = str;
        LogPbBean logPbBean2 = logPbBean;
        int i13 = i;
        boolean z10 = z;
        if ((i7 & 1) != 0) {
            z10 = c194762111p.LJIIIIZZ;
        }
        if ((i7 & 2) != 0) {
            user = c194762111p.LJIIIZ;
        } else {
            user = null;
        }
        if ((i7 & 4) != 0) {
            i13 = c194762111p.LJIIJ;
        }
        if ((i7 & 8) != 0) {
            hotsoonText = c194762111p.LJIIJJI;
        }
        if ((i7 & 16) != 0) {
            z9 = c194762111p.LJIIL;
        }
        if ((i7 & 32) != 0) {
            i12 = c194762111p.LJIILIIL;
        }
        if ((i7 & 64) != 0) {
            j4 = c194762111p.LJIILJJIL;
        }
        if ((i7 & 128) != 0) {
            j3 = c194762111p.LJIILL;
        }
        if ((i7 & 256) != 0) {
            z8 = c194762111p.LJIILLIIL;
        }
        if ((i7 & 512) != 0) {
            i10 = c194762111p.LJIIZILJ;
        }
        if ((i7 & 1024) != 0) {
            i9 = c194762111p.LJIJ;
        }
        if ((i7 & 2048) != 0) {
            logPbBean2 = c194762111p.LJIJI;
        }
        if ((i7 & 4096) != 0) {
            rawListState = c194762111p.LJIJJ;
        }
        if ((i7 & 8192) != 0) {
            i11 = c194762111p.LJIJJLI;
        }
        if ((i7 & 16384) != 0) {
            str3 = c194762111p.LJIL;
        }
        if ((32768 & i7) != 0) {
            z7 = c194762111p.LJJ;
        }
        if ((65536 & i7) != 0) {
            z6 = c194762111p.LJJI;
        }
        if ((i7 & 131072) != 0) {
            i8 = c194762111p.LJJIFFI;
        }
        c194762111p.getClass();
        Intrinsics.checkNotNullParameter(hotsoonText, "hotsoonText");
        Intrinsics.checkNotNullParameter(rawListState, "rawListState");
        boolean z11 = z8;
        int i14 = i10;
        return new C194762111p(z10, user, i13, hotsoonText, z9, i12, j4, j3, z11, i14, i9, logPbBean2, rawListState, i11, str3, z7, z6, i8);
    }
}
