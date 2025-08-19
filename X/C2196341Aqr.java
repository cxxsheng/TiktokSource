package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttm.player.MediaPlayer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Aqr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2196341Aqr {
    public final String LIZ;
    public final String LIZIZ;
    public final Integer LIZJ;
    public final Long LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final Boolean LJI;
    public final Boolean LJII;
    public final Integer LJIIIIZZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C2196341Aqr() {
        this(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2196341Aqr)) {
            return false;
        }
        C2196341Aqr c2196341Aqr = (C2196341Aqr) obj;
        return Intrinsics.areEqual(this.LIZ, c2196341Aqr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2196341Aqr.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2196341Aqr.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2196341Aqr.LIZLLL) && Intrinsics.areEqual(this.LJ, c2196341Aqr.LJ) && Intrinsics.areEqual(this.LJFF, c2196341Aqr.LJFF) && Intrinsics.areEqual(this.LJI, c2196341Aqr.LJI) && Intrinsics.areEqual(this.LJII, c2196341Aqr.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c2196341Aqr.LJIIIIZZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Long l = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.LJI;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LJII;
        int iHashCode8 = (iHashCode7 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Integer num2 = this.LJIIIIZZ;
        return iHashCode8 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LogDownloadMusicDetailParams(audioType=");
        sb.append(this.LIZ);
        sb.append(", groupType=");
        sb.append(this.LIZIZ);
        sb.append(", hitStrategy=");
        sb.append(this.LIZJ);
        sb.append(", hitStrategyV2=");
        sb.append(this.LIZLLL);
        sb.append(", videoType=");
        sb.append(this.LJ);
        sb.append(", tickerIconType=");
        sb.append(this.LJFF);
        sb.append(", isMerge=");
        sb.append(this.LJI);
        sb.append(", isPgcMusicDetail=");
        sb.append(this.LJII);
        sb.append(", addedSongCnt=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C2196341Aqr(String str, String str2, Integer num, Long l, String str3, String str4, int i) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : l, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : str4, null, null, null);
    }

    public C2196341Aqr(String str, String str2, Integer num, Long l, String str3, String str4, Boolean bool, Boolean bool2, Integer num2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = num;
        this.LIZLLL = l;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = bool;
        this.LJII = bool2;
        this.LJIIIIZZ = num2;
    }
}
