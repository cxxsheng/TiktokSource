package X;

import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisode;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0szG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1652190szG {
    public final long LIZ;
    public final long LIZIZ;
    public final int LIZJ;
    public final boolean LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final IEpisode LJI;
    public final long LJII;
    public final int LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1652190szG)) {
            return false;
        }
        C1652190szG c1652190szG = (C1652190szG) obj;
        return this.LIZ == c1652190szG.LIZ && this.LIZIZ == c1652190szG.LIZIZ && this.LIZJ == c1652190szG.LIZJ && this.LIZLLL == c1652190szG.LIZLLL && Intrinsics.areEqual(this.LJ, c1652190szG.LJ) && Intrinsics.areEqual(this.LJFF, c1652190szG.LJFF) && Intrinsics.areEqual(this.LJI, c1652190szG.LJI) && this.LJII == c1652190szG.LJII && this.LJIIIIZZ == c1652190szG.LJIIIIZZ;
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.LIZIZ;
        int i2 = (((((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.LIZJ) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        String str = this.LJ;
        int iHashCode = (i2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJFF;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        IEpisode iEpisode = this.LJI;
        int iHashCode3 = iEpisode != null ? iEpisode.hashCode() : 0;
        long j3 = this.LJII;
        return ((((iHashCode2 + iHashCode3) * 31) + ((int) ((j3 >>> 32) ^ j3))) * 31) + this.LJIIIIZZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GiftListRequestParam(roomId=");
        sb.append(this.LIZ);
        sb.append(", toRoomId=");
        sb.append(this.LIZIZ);
        sb.append(", scene=");
        sb.append(this.LIZJ);
        sb.append(", isAnchor=");
        sb.append(this.LIZLLL);
        sb.append(", secAnchorId=");
        sb.append(this.LJ);
        sb.append(", secToUserId=");
        sb.append(this.LJFF);
        sb.append(", episode=");
        sb.append(this.LJI);
        sb.append(", giftId=");
        sb.append(this.LJII);
        sb.append(", roomType=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1652190szG(long j, long j2, int i, boolean z, String str, String str2, IEpisode iEpisode, long j3, int i2) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = i;
        this.LIZLLL = z;
        this.LJ = str;
        this.LJFF = str2;
        this.LJI = iEpisode;
        this.LJII = j3;
        this.LJIIIIZZ = i2;
    }
}
