package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o6E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1464310o6E {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final long LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final int LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final boolean LJIIJ;
    public final C1466870oAM LJIIJJI;
    public final List<Integer> LJIIL;
    public final String LJIILIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1464310o6E)) {
            return false;
        }
        C1464310o6E c1464310o6E = (C1464310o6E) obj;
        return this.LIZ == c1464310o6E.LIZ && Intrinsics.areEqual(this.LIZIZ, c1464310o6E.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1464310o6E.LIZJ) && this.LIZLLL == c1464310o6E.LIZLLL && Intrinsics.areEqual(this.LJ, c1464310o6E.LJ) && Intrinsics.areEqual(this.LJFF, c1464310o6E.LJFF) && this.LJI == c1464310o6E.LJI && Intrinsics.areEqual(this.LJII, c1464310o6E.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1464310o6E.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1464310o6E.LJIIIZ) && this.LJIIJ == c1464310o6E.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, c1464310o6E.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1464310o6E.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1464310o6E.LJIILIIL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        long j = this.LIZLLL;
        int iHashCode2 = (((((((((((((((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode()) * 31) + this.LJIIIZ.hashCode()) * 31) + (this.LJIIJ ? 1231 : 1237)) * 31;
        C1466870oAM c1466870oAM = this.LJIIJJI;
        return ((((iHashCode2 + (c1466870oAM == null ? 0 : c1466870oAM.hashCode())) * 31) + this.LJIIL.hashCode()) * 31) + this.LJIILIIL.hashCode();
    }

    public final String toString() {
        return "XplayGameItem(interactId=" + this.LIZ + ", appId=" + this.LIZIZ + ", gameName=" + this.LIZJ + ", gameId=" + this.LIZLLL + ", gameIconUrl=" + this.LJ + ", schema=" + this.LJFF + ", businessType=" + this.LJI + ", developer=" + this.LJII + ", version=" + this.LJIIIIZZ + ", unityVersion=" + this.LJIIIZ + ", isDebugUnity=" + this.LJIIJ + ", xplayInfo=" + this.LJIIJJI + ", supportLiveScene=" + this.LJIIL + ", playRule=" + this.LJIILIIL + ')';
    }

    public C1464310o6E(int i, String appId, String gameName, long j, String gameIconUrl, String schema, int i2, String developer, String version, String unityVersion, boolean z, C1466870oAM c1466870oAM, List<Integer> supportLiveScene, String playRule) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(gameName, "gameName");
        Intrinsics.checkNotNullParameter(gameIconUrl, "gameIconUrl");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(developer, "developer");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(unityVersion, "unityVersion");
        Intrinsics.checkNotNullParameter(supportLiveScene, "supportLiveScene");
        Intrinsics.checkNotNullParameter(playRule, "playRule");
        this.LIZ = i;
        this.LIZIZ = appId;
        this.LIZJ = gameName;
        this.LIZLLL = j;
        this.LJ = gameIconUrl;
        this.LJFF = schema;
        this.LJI = i2;
        this.LJII = developer;
        this.LJIIIIZZ = version;
        this.LJIIIZ = unityVersion;
        this.LJIIJ = z;
        this.LJIIJJI = c1466870oAM;
        this.LJIIL = supportLiveScene;
        this.LJIILIIL = playRule;
    }
}
