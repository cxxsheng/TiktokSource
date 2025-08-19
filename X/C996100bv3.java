package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttm.player.MediaPlayer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bv3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C996100bv3 {
    public final C965940b8P LIZ;
    public final Boolean LIZIZ;
    public Boolean LIZJ;
    public final C997220bwr LIZLLL;
    public Boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public Boolean LJII;
    public boolean LJIIIIZZ;

    public C996100bv3() {
        this(null, null, null, null, null, false, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C996100bv3)) {
            return false;
        }
        C996100bv3 c996100bv3 = (C996100bv3) obj;
        return Intrinsics.areEqual(this.LIZ, c996100bv3.LIZ) && Intrinsics.areEqual(this.LIZIZ, c996100bv3.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c996100bv3.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c996100bv3.LIZLLL) && Intrinsics.areEqual(this.LJ, c996100bv3.LJ) && this.LJFF == c996100bv3.LJFF && this.LJI == c996100bv3.LJI && Intrinsics.areEqual(this.LJII, c996100bv3.LJII) && this.LJIIIIZZ == c996100bv3.LJIIIIZZ;
    }

    public final int hashCode() {
        C965940b8P c965940b8P = this.LIZ;
        int iHashCode = (c965940b8P == null ? 0 : c965940b8P.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        C997220bwr c997220bwr = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c997220bwr == null ? 0 : c997220bwr.hashCode())) * 31;
        Boolean bool3 = this.LJ;
        int iHashCode5 = (((((iHashCode4 + (bool3 == null ? 0 : bool3.hashCode())) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237)) * 31;
        Boolean bool4 = this.LJII;
        return ((iHashCode5 + (bool4 != null ? bool4.hashCode() : 0)) * 31) + (this.LJIIIIZZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PerformanceOpt(jatoOpt=");
        sb.append(this.LIZ);
        sb.append(", buildViewTreeForceInMainThread=");
        sb.append(this.LIZIZ);
        sb.append(", forceDoFrameWhenLoad=");
        sb.append(this.LIZJ);
        sb.append(", preMeasureSpec=");
        sb.append(this.LIZLLL);
        sb.append(", nextFrameDoTempTask=");
        sb.append(this.LJ);
        sb.append(", buildViewTreeForceInThread=");
        sb.append(this.LJFF);
        sb.append(", buildViewTreeForceInThreadV2=");
        sb.append(this.LJI);
        sb.append(", enableParallelViewTreeBuild=");
        sb.append(this.LJII);
        sb.append(", enableBreakMainThreadMsg=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C996100bv3(C965940b8P c965940b8P, Boolean bool, Boolean bool2, C997220bwr c997220bwr, Boolean bool3, boolean z, int i) {
        c965940b8P = (i & 1) != 0 ? null : c965940b8P;
        bool = (i & 2) != 0 ? null : bool;
        bool2 = (i & 4) != 0 ? null : bool2;
        c997220bwr = (i & 8) != 0 ? null : c997220bwr;
        bool3 = (i & 16) != 0 ? null : bool3;
        z = (i & 32) != 0 ? false : z;
        this.LIZ = c965940b8P;
        this.LIZIZ = bool;
        this.LIZJ = bool2;
        this.LIZLLL = c997220bwr;
        this.LJ = bool3;
        this.LJFF = z;
        this.LJI = false;
        this.LJII = null;
        this.LJIIIIZZ = false;
    }
}
