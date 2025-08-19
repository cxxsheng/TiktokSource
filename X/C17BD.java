package X;

import com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17BD, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17BD {
    public final int LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final AbsLivePlayerView LIZLLL;
    public final boolean LJ;
    public final C17NH LJFF;
    public final String LJI;
    public final C171D LJII;
    public final C902250ZKy LJIIIIZZ;
    public final C17CN LJIIIZ;
    public final C21031617Bv LJIIJ;
    public final boolean LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17BD)) {
            return false;
        }
        C17BD c17bd = (C17BD) obj;
        return this.LIZ == c17bd.LIZ && this.LIZIZ == c17bd.LIZIZ && this.LIZJ == c17bd.LIZJ && Intrinsics.areEqual(this.LIZLLL, c17bd.LIZLLL) && this.LJ == c17bd.LJ && Intrinsics.areEqual(this.LJFF, c17bd.LJFF) && Intrinsics.areEqual(this.LJI, c17bd.LJI) && Intrinsics.areEqual(this.LJII, c17bd.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c17bd.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c17bd.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c17bd.LJIIJ) && this.LJIIJJI == c17bd.LJIIJJI;
    }

    public final int hashCode() {
        int iHashCode = ((((((((((this.LIZ * 31) + this.LIZIZ) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL.hashCode()) * 31) + (this.LJ ? 1231 : 1237)) * 31) + this.LJFF.hashCode()) * 31;
        String str = this.LJI;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        C171D c171d = this.LJII;
        int iHashCode3 = (iHashCode2 + (c171d == null ? 0 : c171d.hashCode())) * 31;
        C902250ZKy c902250ZKy = this.LJIIIIZZ;
        int iHashCode4 = (((iHashCode3 + (c902250ZKy == null ? 0 : c902250ZKy.hashCode())) * 31) + this.LJIIIZ.hashCode()) * 31;
        C21031617Bv c21031617Bv = this.LJIIJ;
        return ((iHashCode4 + (c21031617Bv != null ? c21031617Bv.hashCode() : 0)) * 31) + (this.LJIIJJI ? 1231 : 1237);
    }

    public final String toString() {
        return "StreamTransferParamValid(containerWidth=" + this.LIZ + ", containerHeight=" + this.LIZIZ + ", isFullScreen=" + this.LIZJ + ", playerView=" + this.LIZLLL + ", isPortrait=" + this.LJ + ", liveMode=" + this.LJFF + ", sei=" + this.LJI + ", seiCache=" + this.LJII + ", seiOptExtra=" + this.LJIIIIZZ + ", statusBarOption=" + this.LJIIIZ + ", componentsOption=" + this.LJIIJ + ", allowRotateScreen=" + this.LJIIJJI + ')';
    }

    public C17BD(int i, int i2, boolean z, AbsLivePlayerView playerView, boolean z2, C17NH liveMode, String str, C171D c171d, C902250ZKy c902250ZKy, C17CN statusBarOption, C21031617Bv c21031617Bv, boolean z3) {
        Intrinsics.checkNotNullParameter(playerView, "playerView");
        Intrinsics.checkNotNullParameter(liveMode, "liveMode");
        Intrinsics.checkNotNullParameter(statusBarOption, "statusBarOption");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = z;
        this.LIZLLL = playerView;
        this.LJ = z2;
        this.LJFF = liveMode;
        this.LJI = str;
        this.LJII = c171d;
        this.LJIIIIZZ = c902250ZKy;
        this.LJIIIZ = statusBarOption;
        this.LJIIJ = c21031617Bv;
        this.LJIIJJI = z3;
    }
}
