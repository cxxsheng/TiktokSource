package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oRV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1477500oRV {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final String LJI;
    public final String LJII;
    public final int LJIIIIZZ;
    public final boolean LJIIIZ;
    public final Map<String, String> LJIIJ;
    public final int LJIIJJI;
    public final C0PAY LJIIL;
    public final Long LJIILIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1477500oRV)) {
            return false;
        }
        C1477500oRV c1477500oRV = (C1477500oRV) obj;
        return Intrinsics.areEqual(this.LIZ, c1477500oRV.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1477500oRV.LIZIZ) && this.LIZJ == c1477500oRV.LIZJ && this.LIZLLL == c1477500oRV.LIZLLL && this.LJ == c1477500oRV.LJ && this.LJFF == c1477500oRV.LJFF && Intrinsics.areEqual(this.LJI, c1477500oRV.LJI) && Intrinsics.areEqual(this.LJII, c1477500oRV.LJII) && this.LJIIIIZZ == c1477500oRV.LJIIIIZZ && this.LJIIIZ == c1477500oRV.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c1477500oRV.LJIIJ) && this.LJIIJJI == c1477500oRV.LJIIJJI && Intrinsics.areEqual(this.LJIIL, c1477500oRV.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1477500oRV.LJIILIIL);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31) + this.LJIIJ.hashCode()) * 31) + this.LJIIJJI) * 31;
        C0PAY c0pay = this.LJIIL;
        int iHashCode2 = (iHashCode + (c0pay == null ? 0 : c0pay.hashCode())) * 31;
        Long l = this.LJIILIIL;
        return iHashCode2 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        return "StartParams(gameId=" + this.LIZ + ", channel=" + this.LIZIZ + ", displayWidth=" + this.LIZJ + ", displayHeight=" + this.LIZLLL + ", widthRatio=" + this.LJ + ", heightRatio=" + this.LJFF + ", token=" + this.LJI + ", openId=" + this.LJII + ", pushStreamType=" + this.LJIIIIZZ + ", useTextureView=" + this.LJIIIZ + ", extraToServer=" + this.LJIIJ + ", pushStreamMode=" + this.LJIIJJI + ", podRtcInfo=" + this.LJIIL + ", audioMixType=" + this.LJIILIIL + ')';
    }

    public C1477500oRV(String gameId, String channel, int i, int i2, int i3, int i4, String token, String openId, int i5, boolean z, Map extraToServer, C0PAY c0pay, Long l) {
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(openId, "openId");
        Intrinsics.checkNotNullParameter(extraToServer, "extraToServer");
        this.LIZ = gameId;
        this.LIZIZ = channel;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = i3;
        this.LJFF = i4;
        this.LJI = token;
        this.LJII = openId;
        this.LJIIIIZZ = i5;
        this.LJIIIZ = z;
        this.LJIIJ = extraToServer;
        this.LJIIJJI = 2;
        this.LJIIL = c0pay;
        this.LJIILIIL = l;
    }
}
