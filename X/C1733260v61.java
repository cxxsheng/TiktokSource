package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttm.player.MediaPlayer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v61, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1733260v61 {
    public int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public final Integer LJII;
    public String LJIIIIZZ;

    public C1733260v61() {
        this(0, null, null, null, null, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1733260v61)) {
            return false;
        }
        C1733260v61 c1733260v61 = (C1733260v61) obj;
        return this.LIZ == c1733260v61.LIZ && Intrinsics.areEqual(this.LIZIZ, c1733260v61.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1733260v61.LIZJ) && this.LIZLLL == c1733260v61.LIZLLL && Intrinsics.areEqual(this.LJ, c1733260v61.LJ) && Intrinsics.areEqual(this.LJFF, c1733260v61.LJFF) && Intrinsics.areEqual(this.LJI, c1733260v61.LJI) && Intrinsics.areEqual(this.LJII, c1733260v61.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1733260v61.LJIIIIZZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LIZLLL) * 31;
        String str3 = this.LJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJI;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num = this.LJII;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        String str6 = this.LJIIIIZZ;
        return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HalfChatReplyParams(policy=");
        sb.append(this.LIZ);
        sb.append(", enterFromForMob=");
        sb.append(this.LIZIZ);
        sb.append(", enterMethodForMob=");
        sb.append(this.LIZJ);
        sb.append(", enterFrom=");
        sb.append(this.LIZLLL);
        sb.append(", hintShowName=");
        sb.append(this.LJ);
        sb.append(", hintActionStr=");
        sb.append(this.LJFF);
        sb.append(", hintSuffixStr=");
        sb.append(this.LJI);
        sb.append(", halfContainerType=");
        sb.append(this.LJII);
        sb.append(", previousPage=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1733260v61(int i, String str, String str2, String str3, String str4, String str5, Integer num, int i2) {
        i = (i2 & 1) != 0 ? 1 : i;
        str = (i2 & 2) != 0 ? null : str;
        str2 = (i2 & 4) != 0 ? null : str2;
        str3 = (i2 & 16) != 0 ? null : str3;
        str4 = (i2 & 32) != 0 ? null : str4;
        str5 = (i2 & 64) != 0 ? null : str5;
        num = (i2 & 128) != 0 ? null : num;
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = 0;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = str5;
        this.LJII = num;
        this.LJIIIIZZ = null;
    }
}
