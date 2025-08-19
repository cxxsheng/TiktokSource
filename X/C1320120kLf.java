package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.model.HotSpotBoardTabStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kLf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1320120kLf {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final HotSpotBoardTabStruct LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final String LJII;
    public final int LJIIIIZZ;
    public final int LJIIIZ;

    public C1320120kLf() {
        this(null, null, null, null, null, false, null, 0, 0, 1023);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1320120kLf)) {
            return false;
        }
        C1320120kLf c1320120kLf = (C1320120kLf) obj;
        return Intrinsics.areEqual(this.LIZ, c1320120kLf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1320120kLf.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1320120kLf.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1320120kLf.LIZLLL) && Intrinsics.areEqual(this.LJ, c1320120kLf.LJ) && this.LJFF == c1320120kLf.LJFF && this.LJI == c1320120kLf.LJI && Intrinsics.areEqual(this.LJII, c1320120kLf.LJII) && this.LJIIIIZZ == c1320120kLf.LJIIIIZZ && this.LJIIIZ == c1320120kLf.LJIIIZ;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31;
        HotSpotBoardTabStruct hotSpotBoardTabStruct = this.LJ;
        int iHashCode4 = (((((iHashCode3 + (hotSpotBoardTabStruct == null ? 0 : hotSpotBoardTabStruct.hashCode())) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237)) * 31;
        String str3 = this.LJII;
        return ((((iHashCode4 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.LJIIIIZZ) * 31) + this.LJIIIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HotSpotsFetchReqParams(currentWord=");
        sb.append(this.LIZ);
        sb.append(", parentWord=");
        sb.append(this.LIZIZ);
        sb.append(", sentenceId=");
        sb.append(this.LIZJ);
        sb.append(", trendEntryWord=");
        sb.append(this.LIZLLL);
        sb.append(", channelInfo=");
        sb.append(this.LJ);
        sb.append(", needBoardTab=");
        sb.append(this.LJFF);
        sb.append(", needAwemes=");
        sb.append(this.LJI);
        sb.append(", hotListParam=");
        sb.append(this.LJII);
        sb.append(", loadType=");
        sb.append(this.LJIIIIZZ);
        sb.append(", pinnedTop=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1320120kLf(String currentWord, String str, String str2, String trendEntryWord, HotSpotBoardTabStruct hotSpotBoardTabStruct, boolean z, String str3, int i, int i2, int i3) {
        currentWord = (i3 & 1) != 0 ? "" : currentWord;
        str = (i3 & 2) != 0 ? "" : str;
        str2 = (i3 & 4) != 0 ? "" : str2;
        trendEntryWord = (i3 & 8) != 0 ? "" : trendEntryWord;
        hotSpotBoardTabStruct = (i3 & 16) != 0 ? null : hotSpotBoardTabStruct;
        z = (i3 & 32) != 0 ? false : z;
        str3 = (i3 & 128) != 0 ? "" : str3;
        i = (i3 & 256) != 0 ? 1 : i;
        i2 = (i3 & 512) != 0 ? 0 : i2;
        Intrinsics.checkNotNullParameter(currentWord, "currentWord");
        Intrinsics.checkNotNullParameter(trendEntryWord, "trendEntryWord");
        this.LIZ = currentWord;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = trendEntryWord;
        this.LJ = hotSpotBoardTabStruct;
        this.LJFF = z;
        this.LJI = false;
        this.LJII = str3;
        this.LJIIIIZZ = i;
        this.LJIIIZ = i2;
    }
}
