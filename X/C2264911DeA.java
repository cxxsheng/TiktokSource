package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ttm.player.MediaPlayer;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DeA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2264911DeA {
    public final String LIZ;
    public final List<Aweme> LIZIZ;
    public final Integer LIZJ;
    public final Long LIZLLL;
    public final Long LJ;
    public final Long LJFF;
    public final String LJI;
    public final Integer LJII;
    public final String LJIIIIZZ;

    public C2264911DeA() {
        this(null, null, null, null, null, null, null, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2264911DeA)) {
            return false;
        }
        C2264911DeA c2264911DeA = (C2264911DeA) obj;
        return Intrinsics.areEqual(this.LIZ, c2264911DeA.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2264911DeA.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2264911DeA.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2264911DeA.LIZLLL) && Intrinsics.areEqual(this.LJ, c2264911DeA.LJ) && Intrinsics.areEqual(this.LJFF, c2264911DeA.LJFF) && Intrinsics.areEqual(this.LJI, c2264911DeA.LJI) && Intrinsics.areEqual(this.LJII, c2264911DeA.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c2264911DeA.LJIIIIZZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<Aweme> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Long l = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (l3 == null ? 0 : l3.hashCode())) * 31;
        String str2 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.LJII;
        int iHashCode8 = (iHashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str3 = this.LJIIIIZZ;
        return iHashCode8 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CastInnerListResponseModel(path=");
        sb.append(this.LIZ);
        sb.append(", awemeList=");
        sb.append(this.LIZIZ);
        sb.append(", hasMore=");
        sb.append(this.LIZJ);
        sb.append(", cursor=");
        sb.append(this.LIZLLL);
        sb.append(", maxCursor=");
        sb.append(this.LJ);
        sb.append(", minCursor=");
        sb.append(this.LJFF);
        sb.append(", state=");
        sb.append(this.LJI);
        sb.append(", statusCode=");
        sb.append(this.LJII);
        sb.append(", statusMsg=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2264911DeA(String str, List list, Integer num, Long l, Long l2, Long l3, String str2, Integer num2, String str3, int i) {
        str = (i & 1) != 0 ? null : str;
        list = (i & 2) != 0 ? null : list;
        num = (i & 4) != 0 ? null : num;
        l = (i & 8) != 0 ? null : l;
        l2 = (i & 16) != 0 ? null : l2;
        l3 = (i & 32) != 0 ? null : l3;
        str2 = (i & 64) != 0 ? null : str2;
        num2 = (i & 128) != 0 ? null : num2;
        str3 = (i & 256) != 0 ? null : str3;
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = num;
        this.LIZLLL = l;
        this.LJ = l2;
        this.LJFF = l3;
        this.LJI = str2;
        this.LJII = num2;
        this.LJIIIIZZ = str3;
    }
}
