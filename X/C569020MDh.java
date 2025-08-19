package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MDh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C569020MDh {
    public boolean LIZ;
    public int LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public int LJFF;
    public boolean LJI;
    public long LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public final Function0<? extends List<Aweme>> LJIIJ;
    public final Function0<Boolean> LJIIJJI;

    public C569020MDh() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C569020MDh)) {
            return false;
        }
        C569020MDh c569020MDh = (C569020MDh) obj;
        return this.LIZ == c569020MDh.LIZ && this.LIZIZ == c569020MDh.LIZIZ && this.LIZJ == c569020MDh.LIZJ && this.LIZLLL == c569020MDh.LIZLLL && this.LJ == c569020MDh.LJ && this.LJFF == c569020MDh.LJFF && this.LJI == c569020MDh.LJI && this.LJII == c569020MDh.LJII && this.LJIIIIZZ == c569020MDh.LJIIIIZZ && this.LJIIIZ == c569020MDh.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c569020MDh.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c569020MDh.LJIIJJI);
    }

    public final int hashCode() {
        int i = (((((((((((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + this.LJFF) * 31;
        int i2 = this.LJI ? 1231 : 1237;
        long j = this.LJII;
        int i3 = (((((((i + i2) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31;
        Function0<? extends List<Aweme>> function0 = this.LJIIJ;
        int iHashCode = (i3 + (function0 == null ? 0 : function0.hashCode())) * 31;
        Function0<Boolean> function02 = this.LJIIJJI;
        return iHashCode + (function02 != null ? function02.hashCode() : 0);
    }

    public final String toString() {
        return "FirstCacheConfig(enableOldCache=" + this.LIZ + ", oldCacheNum=" + this.LIZIZ + ", enableNewCache=" + this.LIZJ + ", needRefreshC2=" + this.LIZLLL + ", needLoadMoreC2=" + this.LJ + ", loadMoreReserveCount=" + this.LJFF + ", storeUnreadCacheOpt=" + this.LJI + ", oldCacheExpirationMs=" + this.LJII + ", clickedNotReplaceCache=" + this.LJIIIIZZ + ", needRemoveAndFetchC1=" + this.LJIIIZ + ", extraCache=" + this.LJIIJ + ", hasExtraCache=" + this.LJIIJJI + ')';
    }

    public C569020MDh(Object obj) {
        this.LIZ = false;
        this.LIZIZ = 7;
        this.LIZJ = false;
        this.LIZLLL = false;
        this.LJ = false;
        this.LJFF = -1;
        this.LJI = false;
        this.LJII = -1L;
        this.LJIIIIZZ = false;
        this.LJIIIZ = false;
        this.LJIIJ = null;
        this.LJIIJJI = null;
    }
}
