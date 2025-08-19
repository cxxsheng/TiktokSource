package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.music.model.MusicTrimState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RvV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C715660RvV {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final long LJI;
    public final MusicTrimState LJII;
    public final boolean LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C715660RvV)) {
            return false;
        }
        C715660RvV c715660RvV = (C715660RvV) obj;
        return this.LIZ == c715660RvV.LIZ && this.LIZIZ == c715660RvV.LIZIZ && Intrinsics.areEqual(this.LIZJ, c715660RvV.LIZJ) && this.LIZLLL == c715660RvV.LIZLLL && this.LJ == c715660RvV.LJ && this.LJFF == c715660RvV.LJFF && this.LJI == c715660RvV.LJI && Intrinsics.areEqual(this.LJII, c715660RvV.LJII) && this.LJIIIIZZ == c715660RvV.LJIIIIZZ;
    }

    public final int hashCode() {
        int iHashCode = (((((((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ.hashCode()) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        int i = this.LJFF ? 1231 : 1237;
        long j = this.LJI;
        int i2 = (((iHashCode + i) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        MusicTrimState musicTrimState = this.LJII;
        return ((i2 + (musicTrimState == null ? 0 : musicTrimState.hashCode())) * 31) + (this.LJIIIIZZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CutResultBundle(fromLyric=");
        sb.append(this.LIZ);
        sb.append(", isRecommendClip=");
        sb.append(this.LIZIZ);
        sb.append(", musicEditedFrom=");
        sb.append(this.LIZJ);
        sb.append(", isLoopSwitchOn=");
        sb.append(this.LIZLLL);
        sb.append(", fromShareMusic=");
        sb.append(this.LJ);
        sb.append(", hasEdit=");
        sb.append(this.LJFF);
        sb.append(", musicCutPanelStayTime=");
        sb.append(this.LJI);
        sb.append(", musicTrimState=");
        sb.append(this.LJII);
        sb.append(", isTouchOutside=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C715660RvV(boolean z, boolean z2, String musicEditedFrom, boolean z3, boolean z4, boolean z5, long j, MusicTrimState musicTrimState, boolean z6) {
        Intrinsics.checkNotNullParameter(musicEditedFrom, "musicEditedFrom");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = musicEditedFrom;
        this.LIZLLL = z3;
        this.LJ = z4;
        this.LJFF = z5;
        this.LJI = j;
        this.LJII = musicTrimState;
        this.LJIIIIZZ = z6;
    }
}
