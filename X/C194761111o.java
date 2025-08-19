package X;

import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.111o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194761111o extends AnonymousClass1110 {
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
    public final List<Integer> LJIIZILJ;
    public final int LJIJ;
    public final int LJIJI;
    public final C111J LJIJJ;
    public final C964380b5t LJIJJLI;
    public final List<String> LJIL;

    public C194761111o() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C194761111o)) {
            return false;
        }
        C194761111o c194761111o = (C194761111o) obj;
        return this.LIZ == c194761111o.LIZ && this.LIZIZ == c194761111o.LIZIZ && this.LIZJ == c194761111o.LIZJ && this.LIZLLL == c194761111o.LIZLLL && this.LJ == c194761111o.LJ && this.LJFF == c194761111o.LJFF && this.LJI == c194761111o.LJI && Intrinsics.areEqual(this.LJII, c194761111o.LJII) && this.LJIIIIZZ == c194761111o.LJIIIIZZ && this.LJIIIZ == c194761111o.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c194761111o.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c194761111o.LJIIJJI) && this.LJIIL == c194761111o.LJIIL && Intrinsics.areEqual(this.LJIILIIL, c194761111o.LJIILIIL) && this.LJIILJJIL == c194761111o.LJIILJJIL && this.LJIILL == c194761111o.LJIILL && this.LJIILLIIL == c194761111o.LJIILLIIL && Intrinsics.areEqual(this.LJIIZILJ, c194761111o.LJIIZILJ) && this.LJIJ == c194761111o.LJIJ && this.LJIJI == c194761111o.LJIJI && Intrinsics.areEqual(this.LJIJJ, c194761111o.LJIJJ) && Intrinsics.areEqual(this.LJIJJLI, c194761111o.LJIJJLI) && Intrinsics.areEqual(this.LJIL, c194761111o.LJIL);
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
        int iHashCode2 = (((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.LJIILJJIL ? 1231 : 1237)) * 31) + (this.LJIILL ? 1231 : 1237)) * 31) + this.LJIILLIIL) * 31) + this.LJIIZILJ.hashCode()) * 31) + this.LJIJ) * 31) + this.LJIJI) * 31;
        C111J c111j = this.LJIJJ;
        int iHashCode3 = (iHashCode2 + (c111j == null ? 0 : c111j.hashCode())) * 31;
        C964380b5t c964380b5t = this.LJIJJLI;
        int iHashCode4 = (iHashCode3 + (c964380b5t == null ? 0 : c964380b5t.hashCode())) * 31;
        List<String> list = this.LJIL;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        return "SelfFollowerListPayload(hasMore=" + this.LIZ + ", cursor=" + this.LIZIZ + ", maxTime=" + this.LIZJ + ", minTime=" + this.LIZLLL + ", recommendHasMore=" + this.LJ + ", loadTime=" + this.LJFF + ", lastLoadSize=" + this.LJI + ", logPb=" + this.LJII + ", isHotsoonHasMore=" + this.LJIIIIZZ + ", vcdCount=" + this.LJIIIZ + ", hotsoonText=" + this.LJIIJ + ", rawListState=" + this.LJIIJJI + ", footerInserted=" + this.LJIIL + ", storePage=" + this.LJIILIIL + ", originIsHotsoonHasMore=" + this.LJIILJJIL + ", originDyHasMore=" + this.LJIILL + ", followerRemoved=" + this.LJIILLIIL + ", fansGroup=" + this.LJIIZILJ + ", followerAdded=" + this.LJIJ + ", mixCount=" + this.LJIJI + ", mixStatInfo=" + this.LJIJJ + ", fansAnalysisEntrance=" + this.LJIJJLI + ", newFansUidList=" + this.LJIL + ')';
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

    public /* synthetic */ C194761111o(int i) {
        this(true, 0, 0L, 0L, true, 0, 0, null, false, 0, "", new C194764111r((List) null, false, 7), 0, null, false, true, 0, CollectionsKt__CollectionsKt.emptyList(), 0, 0, null, null, new ArrayList());
    }

    public C194761111o(boolean z, int i, long j, long j2, boolean z2, int i2, int i3, LogPbBean logPbBean, boolean z3, int i4, String hotsoonText, C194764111r<Object> rawListState, int i5, String str, boolean z4, boolean z5, int i6, List<Integer> fansGroup, int i7, int i8, C111J c111j, C964380b5t c964380b5t, List<String> list) {
        Intrinsics.checkNotNullParameter(hotsoonText, "hotsoonText");
        Intrinsics.checkNotNullParameter(rawListState, "rawListState");
        Intrinsics.checkNotNullParameter(fansGroup, "fansGroup");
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
        this.LJIIZILJ = fansGroup;
        this.LJIJ = i7;
        this.LJIJI = i8;
        this.LJIJJ = c111j;
        this.LJIJJLI = c964380b5t;
        this.LJIL = list;
    }

    public static C194761111o LJIIIZ(C194761111o c194761111o, boolean z, int i, long j, boolean z2, int i2, int i3, boolean z3, int i4, String str, C194764111r c194764111r, int i5, String str2, boolean z4, boolean z5, int i6, List list, int i7, int i8, C111J c111j, C964380b5t c964380b5t, List list2, int i9) {
        long j2;
        LogPbBean logPbBean;
        C964380b5t c964380b5t2 = c964380b5t;
        int i10 = i7;
        List fansGroup = list;
        int i11 = i6;
        List list3 = list2;
        String hotsoonText = str;
        int i12 = i4;
        int i13 = i8;
        String str3 = str2;
        int i14 = i2;
        boolean z6 = z2;
        int i15 = i5;
        boolean z7 = z3;
        long j3 = j;
        C194764111r rawListState = c194764111r;
        boolean z8 = z5;
        int i16 = i;
        boolean z9 = z4;
        int i17 = i3;
        C111J c111j2 = c111j;
        boolean z10 = z;
        if ((i9 & 1) != 0) {
            z10 = c194761111o.LIZ;
        }
        if ((i9 & 2) != 0) {
            i16 = c194761111o.LIZIZ;
        }
        if ((i9 & 4) != 0) {
            j3 = c194761111o.LIZJ;
        }
        if ((i9 & 8) != 0) {
            j2 = c194761111o.LIZLLL;
        } else {
            j2 = 0;
        }
        if ((i9 & 16) != 0) {
            z6 = c194761111o.LJ;
        }
        if ((i9 & 32) != 0) {
            i14 = c194761111o.LJFF;
        }
        if ((i9 & 64) != 0) {
            i17 = c194761111o.LJI;
        }
        if ((i9 & 128) != 0) {
            logPbBean = c194761111o.LJII;
        } else {
            logPbBean = null;
        }
        if ((i9 & 256) != 0) {
            z7 = c194761111o.LJIIIIZZ;
        }
        if ((i9 & 512) != 0) {
            i12 = c194761111o.LJIIIZ;
        }
        if ((i9 & 1024) != 0) {
            hotsoonText = c194761111o.LJIIJ;
        }
        if ((i9 & 2048) != 0) {
            rawListState = c194761111o.LJIIJJI;
        }
        if ((i9 & 4096) != 0) {
            i15 = c194761111o.LJIIL;
        }
        if ((i9 & 8192) != 0) {
            str3 = c194761111o.LJIILIIL;
        }
        if ((i9 & 16384) != 0) {
            z9 = c194761111o.LJIILJJIL;
        }
        if ((32768 & i9) != 0) {
            z8 = c194761111o.LJIILL;
        }
        if ((65536 & i9) != 0) {
            i11 = c194761111o.LJIILLIIL;
        }
        if ((131072 & i9) != 0) {
            fansGroup = c194761111o.LJIIZILJ;
        }
        if ((262144 & i9) != 0) {
            i10 = c194761111o.LJIJ;
        }
        if ((524288 & i9) != 0) {
            i13 = c194761111o.LJIJI;
        }
        if ((1048576 & i9) != 0) {
            c111j2 = c194761111o.LJIJJ;
        }
        if ((2097152 & i9) != 0) {
            c964380b5t2 = c194761111o.LJIJJLI;
        }
        if ((i9 & 4194304) != 0) {
            list3 = c194761111o.LJIL;
        }
        c194761111o.getClass();
        Intrinsics.checkNotNullParameter(hotsoonText, "hotsoonText");
        Intrinsics.checkNotNullParameter(rawListState, "rawListState");
        Intrinsics.checkNotNullParameter(fansGroup, "fansGroup");
        String str4 = hotsoonText;
        return new C194761111o(z10, i16, j3, j2, z6, i14, i17, logPbBean, z7, i12, str4, rawListState, i15, str3, z9, z8, i11, fansGroup, i10, i13, c111j2, c964380b5t2, list3);
    }
}
