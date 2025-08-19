package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aIh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C933880aIh {
    public final long LIZ;
    public final int LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final String LJ;
    public final int LJFF;
    public final String LJI;
    public final String LJII;
    public final int LJIIIIZZ;
    public final long LJIIIZ;
    public final long LJIIJ;
    public final int LJIIJJI;
    public final boolean LJIIL;
    public final int LJIILIIL;
    public final Map<String, String> LJIILJJIL;
    public final Map<String, String> LJIILL;
    public final String LJIILLIIL;
    public final boolean LJIIZILJ;

    public C933880aIh() {
        this(null, null, null, 0, null, null, false, 262143);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C933880aIh)) {
            return false;
        }
        C933880aIh c933880aIh = (C933880aIh) obj;
        return this.LIZ == c933880aIh.LIZ && this.LIZIZ == c933880aIh.LIZIZ && this.LIZJ == c933880aIh.LIZJ && this.LIZLLL == c933880aIh.LIZLLL && Intrinsics.areEqual(this.LJ, c933880aIh.LJ) && this.LJFF == c933880aIh.LJFF && Intrinsics.areEqual(this.LJI, c933880aIh.LJI) && Intrinsics.areEqual(this.LJII, c933880aIh.LJII) && this.LJIIIIZZ == c933880aIh.LJIIIIZZ && this.LJIIIZ == c933880aIh.LJIIIZ && this.LJIIJ == c933880aIh.LJIIJ && this.LJIIJJI == c933880aIh.LJIIJJI && this.LJIIL == c933880aIh.LJIIL && this.LJIILIIL == c933880aIh.LJIILIIL && Intrinsics.areEqual(this.LJIILJJIL, c933880aIh.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c933880aIh.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c933880aIh.LJIILLIIL) && this.LJIIZILJ == c933880aIh.LJIIZILJ;
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ) * 31;
        long j2 = this.LIZJ;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LIZLLL;
        int iHashCode = (((((((((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + this.LJ.hashCode()) * 31) + this.LJFF) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ) * 31;
        long j4 = this.LJIIIZ;
        long j5 = this.LJIIJ;
        int i3 = (((((((((iHashCode + ((int) (j4 ^ (j4 >>> 32)))) * 31) + ((int) ((j5 >>> 32) ^ j5))) * 31) + this.LJIIJJI) * 31) + (this.LJIIL ? 1231 : 1237)) * 31) + this.LJIILIIL) * 31;
        Map<String, String> map = this.LJIILJJIL;
        int iHashCode2 = (i3 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, String> map2 = this.LJIILL;
        int iHashCode3 = (iHashCode2 + (map2 == null ? 0 : map2.hashCode())) * 31;
        String str = this.LJIILLIIL;
        return ((iHashCode3 + (str != null ? str.hashCode() : 0)) * 31) + (this.LJIIZILJ ? 1231 : 1237);
    }

    public final String toString() {
        return "LiveTabFeedChannelRequestParams(maxTime=" + this.LIZ + ", isDraw=" + this.LIZIZ + ", drawRoomId=" + this.LIZJ + ", drawRoomOwnerId=" + this.LIZLLL + ", enterSource=" + this.LJ + ", needMap=" + this.LJFF + ", sourceKey=" + this.LJI + ", actionType=" + this.LJII + ", showType=" + this.LJIIIIZZ + ", similarAnchorId=" + this.LJIIIZ + ", similarRoomId=" + this.LJIIJ + ", contentCategory=" + this.LJIIJJI + ", isLandscape=" + this.LJIIL + ", curTabId=" + this.LJIILIIL + ", queryMap=" + this.LJIILJJIL + ", fieldMap=" + this.LJIILL + ", abCutKey=" + this.LJIILLIIL + ", loadPreview=" + this.LJIIZILJ + ')';
    }

    public C933880aIh(String enterSource, String sourceKey, String actionType, int i, Map map, String str, boolean z, int i2) {
        int i3;
        int i4;
        enterSource = (i2 & 16) != 0 ? "homepage_tablive-live_cell" : enterSource;
        if ((i2 & 32) != 0) {
            i3 = 1;
        } else {
            i3 = 0;
        }
        sourceKey = (i2 & 64) != 0 ? "homepage_tablive_live_cell" : sourceKey;
        actionType = (i2 & 128) != 0 ? "refresh" : actionType;
        if ((i2 & 256) != 0) {
            i4 = 1;
        } else {
            i4 = 0;
        }
        i = (i2 & 8192) != 0 ? 1 : i;
        map = (i2 & 16384) != 0 ? null : map;
        str = (65536 & i2) != 0 ? null : str;
        z = (i2 & 131072) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(enterSource, "enterSource");
        Intrinsics.checkNotNullParameter(sourceKey, "sourceKey");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        this.LIZ = 0L;
        this.LIZIZ = 0;
        this.LIZJ = 0L;
        this.LIZLLL = 0L;
        this.LJ = enterSource;
        this.LJFF = i3;
        this.LJI = sourceKey;
        this.LJII = actionType;
        this.LJIIIIZZ = i4;
        this.LJIIIZ = 0L;
        this.LJIIJ = 0L;
        this.LJIIJJI = 0;
        this.LJIIL = false;
        this.LJIILIIL = i;
        this.LJIILJJIL = map;
        this.LJIILL = null;
        this.LJIILLIIL = str;
        this.LJIIZILJ = z;
    }
}
