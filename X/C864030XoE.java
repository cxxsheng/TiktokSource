package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XoE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C864030XoE {
    public final String LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public final CharSequence LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final long LJII;
    public final boolean LJIIIIZZ;
    public final int LJIIIZ;
    public final int LJIIJ;
    public final int LJIIJJI;
    public final C863160Xmp LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C864030XoE)) {
            return false;
        }
        C864030XoE c864030XoE = (C864030XoE) obj;
        return Intrinsics.areEqual(this.LIZ, c864030XoE.LIZ) && this.LIZIZ == c864030XoE.LIZIZ && Intrinsics.areEqual(this.LIZJ, c864030XoE.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c864030XoE.LIZLLL) && this.LJ == c864030XoE.LJ && this.LJFF == c864030XoE.LJFF && this.LJI == c864030XoE.LJI && this.LJII == c864030XoE.LJII && this.LJIIIIZZ == c864030XoE.LJIIIIZZ && this.LJIIIZ == c864030XoE.LJIIIZ && this.LJIIJ == c864030XoE.LJIIJ && this.LJIIJJI == c864030XoE.LJIIJJI && Intrinsics.areEqual(this.LJIIL, c864030XoE.LJIIL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        long j = this.LIZIZ;
        int iHashCode2 = (((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZJ.hashCode()) * 31;
        CharSequence charSequence = this.LIZLLL;
        int iHashCode3 = (((((iHashCode2 + (charSequence == null ? 0 : charSequence.hashCode())) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        int i = this.LJI ? 1231 : 1237;
        long j2 = this.LJII;
        int i2 = (((((((((((iHashCode3 + i) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31) + this.LJIIIZ) * 31) + this.LJIIJ) * 31) + this.LJIIJJI) * 31;
        C863160Xmp c863160Xmp = this.LJIIL;
        return i2 + (c863160Xmp != null ? c863160Xmp.hashCode() : 0);
    }

    public final String toString() {
        return "AvatarLiveRoomData(userId=" + this.LIZ + ", roomId=" + this.LIZIZ + ", nickname=" + this.LIZJ + ", contentDescription=" + ((Object) this.LIZLLL) + ", shouldShowLiveEffect=" + this.LJ + ", isBlock=" + this.LJFF + ", isTopViewLiveAd=" + this.LJI + ", liveItemId=" + this.LJII + ", isTopViewLiveForceLiving=" + this.LJIIIIZZ + ", isAdType=" + this.LJIIIZ + ", isWhiteAd=" + this.LJIIJ + ", liveScene=" + this.LJIIJJI + ", logData=" + this.LJIIL + ')';
    }

    public static C864030XoE LIZ(C864030XoE c864030XoE, long j) {
        String userId = c864030XoE.LIZ;
        String nickname = c864030XoE.LIZJ;
        CharSequence charSequence = c864030XoE.LIZLLL;
        boolean z = c864030XoE.LJ;
        boolean z2 = c864030XoE.LJFF;
        boolean z3 = c864030XoE.LJI;
        long j2 = c864030XoE.LJII;
        boolean z4 = c864030XoE.LJIIIIZZ;
        int i = c864030XoE.LJIIIZ;
        int i2 = c864030XoE.LJIIJ;
        int i3 = c864030XoE.LJIIJJI;
        C863160Xmp c863160Xmp = c864030XoE.LJIIL;
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(nickname, "nickname");
        return new C864030XoE(userId, j, nickname, charSequence, z, z2, z3, j2, z4, i, i2, i3, c863160Xmp);
    }

    public C864030XoE(String userId, long j, String nickname, CharSequence charSequence, boolean z, boolean z2, boolean z3, long j2, boolean z4, int i, int i2, int i3, C863160Xmp c863160Xmp) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(nickname, "nickname");
        this.LIZ = userId;
        this.LIZIZ = j;
        this.LIZJ = nickname;
        this.LIZLLL = charSequence;
        this.LJ = z;
        this.LJFF = z2;
        this.LJI = z3;
        this.LJII = j2;
        this.LJIIIIZZ = z4;
        this.LJIIIZ = i;
        this.LJIIJ = i2;
        this.LJIIJJI = i3;
        this.LJIIL = c863160Xmp;
    }
}
