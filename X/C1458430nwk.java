package X;

import com.bytedance.android.live.broadcast.api.gamepromote.GameStageType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nwk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1458430nwk {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final GameStageType LJFF;
    public final String LJI;
    public final String LJII;
    public final long LJIIIIZZ;
    public final Boolean LJIIIZ;
    public final boolean LJIIJ;
    public boolean LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1458430nwk)) {
            return false;
        }
        C1458430nwk c1458430nwk = (C1458430nwk) obj;
        return Intrinsics.areEqual(this.LIZ, c1458430nwk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1458430nwk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1458430nwk.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1458430nwk.LIZLLL) && Intrinsics.areEqual(this.LJ, c1458430nwk.LJ) && this.LJFF == c1458430nwk.LJFF && Intrinsics.areEqual(this.LJI, c1458430nwk.LJI) && Intrinsics.areEqual(this.LJII, c1458430nwk.LJII) && this.LJIIIIZZ == c1458430nwk.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c1458430nwk.LJIIIZ) && this.LJIIJ == c1458430nwk.LJIIJ && this.LJIIJJI == c1458430nwk.LJIIJJI;
    }

    public final int hashCode() {
        int iHashCode = ((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31;
        GameStageType gameStageType = this.LJFF;
        int iHashCode2 = (((((iHashCode + (gameStageType == null ? 0 : gameStageType.hashCode())) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31;
        long j = this.LJIIIIZZ;
        int i = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
        Boolean bool = this.LJIIIZ;
        return ((((i + (bool != null ? bool.hashCode() : 0)) * 31) + (this.LJIIJ ? 1231 : 1237)) * 31) + (this.LJIIJJI ? 1231 : 1237);
    }

    public final String toString() {
        return "SimpleItemData(gameId=" + this.LIZ + ", iconUrl=" + this.LIZIZ + ", name=" + this.LIZJ + ", promotionStatus=" + this.LIZLLL + ", gameName=" + this.LJ + ", gameStage=" + this.LJFF + ", propName=" + this.LJI + ", propId=" + this.LJII + ", bizMode=" + this.LJIIIIZZ + ", isPromoted=" + this.LJIIIZ + ", disableIntroduce=" + this.LJIIJ + ", enableTeamBtn=" + this.LJIIJJI + ')';
    }

    public static C1458430nwk LIZ(C1458430nwk c1458430nwk, String str, Boolean bool, int i) {
        String gameId;
        String iconUrl;
        String name;
        String gameName;
        GameStageType gameStageType;
        String propName;
        long j;
        boolean z;
        boolean z2;
        Boolean bool2 = bool;
        String promotionStatus = str;
        String propId = null;
        if ((i & 1) != 0) {
            gameId = c1458430nwk.LIZ;
        } else {
            gameId = null;
        }
        if ((i & 2) != 0) {
            iconUrl = c1458430nwk.LIZIZ;
        } else {
            iconUrl = null;
        }
        if ((i & 4) != 0) {
            name = c1458430nwk.LIZJ;
        } else {
            name = null;
        }
        if ((i & 8) != 0) {
            promotionStatus = c1458430nwk.LIZLLL;
        }
        if ((i & 16) != 0) {
            gameName = c1458430nwk.LJ;
        } else {
            gameName = null;
        }
        if ((i & 32) != 0) {
            gameStageType = c1458430nwk.LJFF;
        } else {
            gameStageType = null;
        }
        if ((i & 64) != 0) {
            propName = c1458430nwk.LJI;
        } else {
            propName = null;
        }
        if ((i & 128) != 0) {
            propId = c1458430nwk.LJII;
        }
        if ((i & 256) != 0) {
            j = c1458430nwk.LJIIIIZZ;
        } else {
            j = 0;
        }
        if ((i & 512) != 0) {
            bool2 = c1458430nwk.LJIIIZ;
        }
        if ((i & 1024) != 0) {
            z = c1458430nwk.LJIIJ;
        } else {
            z = false;
        }
        if ((i & 2048) != 0) {
            z2 = c1458430nwk.LJIIJJI;
        } else {
            z2 = false;
        }
        c1458430nwk.getClass();
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(promotionStatus, "promotionStatus");
        Intrinsics.checkNotNullParameter(gameName, "gameName");
        Intrinsics.checkNotNullParameter(propName, "propName");
        Intrinsics.checkNotNullParameter(propId, "propId");
        return new C1458430nwk(gameId, iconUrl, name, promotionStatus, gameName, gameStageType, propName, propId, j, bool2, z, z2);
    }

    public C1458430nwk(String gameId, String iconUrl, String name, String promotionStatus, String gameName, GameStageType gameStageType, String propName, String propId, long j, Boolean bool, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(promotionStatus, "promotionStatus");
        Intrinsics.checkNotNullParameter(gameName, "gameName");
        Intrinsics.checkNotNullParameter(propName, "propName");
        Intrinsics.checkNotNullParameter(propId, "propId");
        this.LIZ = gameId;
        this.LIZIZ = iconUrl;
        this.LIZJ = name;
        this.LIZLLL = promotionStatus;
        this.LJ = gameName;
        this.LJFF = gameStageType;
        this.LJI = propName;
        this.LJII = propId;
        this.LJIIIIZZ = j;
        this.LJIIIZ = bool;
        this.LJIIJ = z;
        this.LJIIJJI = z2;
    }

    public /* synthetic */ C1458430nwk(String str, String str2, String str3, String str4, String str5, GameStageType gameStageType, String str6, String str7, long j, Boolean bool, boolean z, boolean z2, int i) {
        this(str, str2, str3, str4, str5, (i & 32) != 0 ? null : gameStageType, (i & 64) != 0 ? "" : str6, (i & 128) == 0 ? str7 : "", (i & 256) != 0 ? -1L : j, (i & 512) != 0 ? Boolean.TRUE : bool, (i & 1024) != 0 ? false : z, (i & 2048) != 0 ? true : z2);
    }
}
