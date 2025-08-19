package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dGt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1048080dGt {
    public final Aweme LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final boolean LJIIIIZZ;
    public final Long LJIIIZ;
    public final int LJIIJ;
    public final boolean LJIIJJI;
    public final int LJIIL;

    public C1048080dGt() {
        this(null, null, null, null, false, null, null, null, false, null, 0, false, 0, 8191);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1048080dGt)) {
            return false;
        }
        C1048080dGt c1048080dGt = (C1048080dGt) obj;
        return Intrinsics.areEqual(this.LIZ, c1048080dGt.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1048080dGt.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1048080dGt.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1048080dGt.LIZLLL) && this.LJ == c1048080dGt.LJ && Intrinsics.areEqual(this.LJFF, c1048080dGt.LJFF) && Intrinsics.areEqual(this.LJI, c1048080dGt.LJI) && Intrinsics.areEqual(this.LJII, c1048080dGt.LJII) && this.LJIIIIZZ == c1048080dGt.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c1048080dGt.LJIIIZ) && this.LJIIJ == c1048080dGt.LJIIJ && this.LJIIJJI == c1048080dGt.LJIIJJI && this.LJIIL == c1048080dGt.LJIIL;
    }

    public final int hashCode() {
        Aweme aweme = this.LIZ;
        int iHashCode = (aweme == null ? 0 : aweme.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        String str4 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJI;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJII;
        int iHashCode7 = (((iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31;
        Long l = this.LJIIIZ;
        return ((((((iHashCode7 + (l != null ? l.hashCode() : 0)) * 31) + this.LJIIJ) * 31) + (this.LJIIJJI ? 1231 : 1237)) * 31) + this.LJIIL;
    }

    public final String toString() {
        return "EarlyRequestParam(aweme=" + this.LIZ + ", groupId=" + this.LIZIZ + ", enterFrom=" + this.LIZJ + ", eventType=" + this.LIZLLL + ", requestFromOnTouch=" + this.LJ + ", insertCids=" + this.LJFF + ", insertRefId=" + this.LJI + ", insertProductCids=" + this.LJII + ", isForceRefresh=" + this.LJIIIIZZ + ", favoriteCommentTimestamp=" + this.LJIIIZ + ", count=" + this.LJIIJ + ", isCrossActivity=" + this.LJIIJJI + ", forceLoadReplyForCid=" + this.LJIIL + ')';
    }

    public C1048080dGt(Aweme aweme, String str, String str2, String str3, boolean z, String str4, String str5, String str6, boolean z2, Long l, int i, boolean z3, int i2, int i3) {
        int i4 = i;
        boolean z4 = z3;
        aweme = (i3 & 1) != 0 ? null : aweme;
        str = (i3 & 2) != 0 ? null : str;
        str2 = (i3 & 4) != 0 ? null : str2;
        str3 = (i3 & 8) != 0 ? null : str3;
        z = (i3 & 16) != 0 ? false : z;
        str4 = (i3 & 32) != 0 ? null : str4;
        str5 = (i3 & 64) != 0 ? null : str5;
        str6 = (i3 & 128) != 0 ? null : str6;
        z2 = (i3 & 256) != 0 ? false : z2;
        Long l2 = (i3 & 512) == 0 ? l : null;
        i4 = (i3 & 1024) != 0 ? 20 : i4;
        z4 = (i3 & 2048) != 0 ? false : z4;
        int i5 = (i3 & 4096) == 0 ? i2 : 0;
        this.LIZ = aweme;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = z;
        this.LJFF = str4;
        this.LJI = str5;
        this.LJII = str6;
        this.LJIIIIZZ = z2;
        this.LJIIIZ = l2;
        this.LJIIJ = i4;
        this.LJIIJJI = z4;
        this.LJIIL = i5;
    }
}
