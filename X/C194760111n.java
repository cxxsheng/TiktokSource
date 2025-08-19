package X;

import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.111n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194760111n extends C111L {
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
    public final int LJJII;
    public final int LJJIII;
    public final HashMap<String, Boolean> LJJIIJ;
    public final int LJJIIJZLJL;

    public C194760111n() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C194760111n)) {
            return false;
        }
        C194760111n c194760111n = (C194760111n) obj;
        return this.LJIIIIZZ == c194760111n.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c194760111n.LJIIIZ) && this.LJIIJ == c194760111n.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, c194760111n.LJIIJJI) && this.LJIIL == c194760111n.LJIIL && this.LJIILIIL == c194760111n.LJIILIIL && this.LJIILJJIL == c194760111n.LJIILJJIL && this.LJIILL == c194760111n.LJIILL && this.LJIILLIIL == c194760111n.LJIILLIIL && this.LJIIZILJ == c194760111n.LJIIZILJ && this.LJIJ == c194760111n.LJIJ && Intrinsics.areEqual(this.LJIJI, c194760111n.LJIJI) && Intrinsics.areEqual(this.LJIJJ, c194760111n.LJIJJ) && this.LJIJJLI == c194760111n.LJIJJLI && Intrinsics.areEqual(this.LJIL, c194760111n.LJIL) && this.LJJ == c194760111n.LJJ && this.LJJI == c194760111n.LJJI && this.LJJIFFI == c194760111n.LJJIFFI && this.LJJII == c194760111n.LJJII && this.LJJIII == c194760111n.LJJIII && Intrinsics.areEqual(this.LJJIIJ, c194760111n.LJJIIJ) && this.LJJIIJZLJL == c194760111n.LJJIIJZLJL;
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
        return ((((((((((((((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + (this.LJJ ? 1231 : 1237)) * 31) + (this.LJJI ? 1231 : 1237)) * 31) + this.LJJIFFI) * 31) + this.LJJII) * 31) + this.LJJIII) * 31) + this.LJJIIJ.hashCode()) * 31) + this.LJJIIJZLJL;
    }

    public final String toString() {
        return "SelfFollowingListPayload(isHotsoonHasMore=" + this.LJIIIIZZ + ", remarkNameUser=" + this.LJIIIZ + ", vcdCount=" + this.LJIIJ + ", hotsoonText=" + this.LJIIJJI + ", hasMore=" + this.LJIIL + ", cursor=" + this.LJIILIIL + ", maxTime=" + this.LJIILJJIL + ", minTime=" + this.LJIILL + ", recommendHasMore=" + this.LJIILLIIL + ", loadTime=" + this.LJIIZILJ + ", lastLoadSize=" + this.LJIJ + ", logPb=" + this.LJIJI + ", rawListState=" + this.LJIJJ + ", footerInserted=" + this.LJIJJLI + ", storePage=" + this.LJIL + ", originIsHotsoonHasMore=" + this.LJJ + ", originDyHasMore=" + this.LJJI + ", listOrderChanged=" + this.LJJIFFI + ", total=" + this.LJJII + ", profileTotal=" + this.LJJIII + ", tempTopOrSpecialFollowUidMap=" + this.LJJIIJ + ", mixCount=" + this.LJJIIJZLJL + ')';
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

    public /* synthetic */ C194760111n(int i) {
        this(false, null, 0, "", true, 0, 0L, 0L, true, 0, 0, null, new C194764111r((List) null, false, 7), 0, null, false, true, 0, 0, 0, new HashMap(), 0);
    }

    public static C194760111n LJIIIIZZ(C194760111n c194760111n, boolean z, int i, String str, boolean z2, int i2, long j, long j2, boolean z3, int i3, int i4, LogPbBean logPbBean, C194764111r c194764111r, int i5, String str2, boolean z4, boolean z5, int i6, int i7, int i8, int i9) {
        User user;
        int i10;
        HashMap<String, Boolean> tempTopOrSpecialFollowUidMap;
        int i11 = i7;
        boolean z6 = z5;
        int i12 = i8;
        boolean z7 = z4;
        String str3 = str2;
        C194764111r rawListState = c194764111r;
        int i13 = i6;
        long j3 = j2;
        int i14 = i4;
        int i15 = i3;
        boolean z8 = z3;
        boolean z9 = z2;
        String hotsoonText = str;
        int i16 = i;
        long j4 = j;
        int i17 = i5;
        int i18 = i2;
        LogPbBean logPbBean2 = logPbBean;
        boolean z10 = z;
        if ((i9 & 1) != 0) {
            z10 = c194760111n.LJIIIIZZ;
        }
        if ((i9 & 2) != 0) {
            user = c194760111n.LJIIIZ;
        } else {
            user = null;
        }
        if ((i9 & 4) != 0) {
            i16 = c194760111n.LJIIJ;
        }
        if ((i9 & 8) != 0) {
            hotsoonText = c194760111n.LJIIJJI;
        }
        if ((i9 & 16) != 0) {
            z9 = c194760111n.LJIIL;
        }
        if ((i9 & 32) != 0) {
            i18 = c194760111n.LJIILIIL;
        }
        if ((i9 & 64) != 0) {
            j4 = c194760111n.LJIILJJIL;
        }
        if ((i9 & 128) != 0) {
            j3 = c194760111n.LJIILL;
        }
        if ((i9 & 256) != 0) {
            z8 = c194760111n.LJIILLIIL;
        }
        if ((i9 & 512) != 0) {
            i15 = c194760111n.LJIIZILJ;
        }
        if ((i9 & 1024) != 0) {
            i14 = c194760111n.LJIJ;
        }
        if ((i9 & 2048) != 0) {
            logPbBean2 = c194760111n.LJIJI;
        }
        if ((i9 & 4096) != 0) {
            rawListState = c194760111n.LJIJJ;
        }
        if ((i9 & 8192) != 0) {
            i17 = c194760111n.LJIJJLI;
        }
        if ((i9 & 16384) != 0) {
            str3 = c194760111n.LJIL;
        }
        if ((32768 & i9) != 0) {
            z7 = c194760111n.LJJ;
        }
        if ((65536 & i9) != 0) {
            z6 = c194760111n.LJJI;
        }
        if ((131072 & i9) != 0) {
            i13 = c194760111n.LJJIFFI;
        }
        if ((262144 & i9) != 0) {
            i11 = c194760111n.LJJII;
        }
        if ((524288 & i9) != 0) {
            i10 = c194760111n.LJJIII;
        } else {
            i10 = 0;
        }
        if ((1048576 & i9) != 0) {
            tempTopOrSpecialFollowUidMap = c194760111n.LJJIIJ;
        } else {
            tempTopOrSpecialFollowUidMap = null;
        }
        if ((i9 & 2097152) != 0) {
            i12 = c194760111n.LJJIIJZLJL;
        }
        c194760111n.getClass();
        Intrinsics.checkNotNullParameter(hotsoonText, "hotsoonText");
        Intrinsics.checkNotNullParameter(rawListState, "rawListState");
        Intrinsics.checkNotNullParameter(tempTopOrSpecialFollowUidMap, "tempTopOrSpecialFollowUidMap");
        C194764111r c194764111r2 = rawListState;
        return new C194760111n(z10, user, i16, hotsoonText, z9, i18, j4, j3, z8, i15, i14, logPbBean2, c194764111r2, i17, str3, z7, z6, i13, i11, i10, tempTopOrSpecialFollowUidMap, i12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C194760111n(boolean z, User user, int i, String hotsoonText, boolean z2, int i2, long j, long j2, boolean z3, int i3, int i4, LogPbBean logPbBean, C194764111r<Object> rawListState, int i5, String str, boolean z4, boolean z5, int i6, int i7, int i8, HashMap<String, Boolean> tempTopOrSpecialFollowUidMap, int i9) {
        super(z, hotsoonText, z2, j, j2, i3, i4, rawListState, i5, z4, z5);
        Intrinsics.checkNotNullParameter(hotsoonText, "hotsoonText");
        Intrinsics.checkNotNullParameter(rawListState, "rawListState");
        Intrinsics.checkNotNullParameter(tempTopOrSpecialFollowUidMap, "tempTopOrSpecialFollowUidMap");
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
        this.LJJII = i7;
        this.LJJIII = i8;
        this.LJJIIJ = tempTopOrSpecialFollowUidMap;
        this.LJJIIJZLJL = i9;
    }
}
