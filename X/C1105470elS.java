package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.campaign.api.coin.common.type.ReplaceType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0elS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1105470elS {
    public final Integer LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final ReplaceType LJFF;
    public final String LJI;
    public final C1105480elT LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1105470elS)) {
            return false;
        }
        C1105470elS c1105470elS = (C1105470elS) obj;
        return Intrinsics.areEqual(this.LIZ, c1105470elS.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1105470elS.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1105470elS.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1105470elS.LIZLLL) && Intrinsics.areEqual(this.LJ, c1105470elS.LJ) && this.LJFF == c1105470elS.LJFF && Intrinsics.areEqual(this.LJI, c1105470elS.LJI) && Intrinsics.areEqual(this.LJII, c1105470elS.LJII);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.LJFF.hashCode()) * 31;
        String str5 = this.LJI;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        C1105480elT c1105480elT = this.LJII;
        return iHashCode6 + (c1105480elT != null ? c1105480elT.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoinFollowTaskSuccessBean(amount=");
        sb.append(this.LIZ);
        sb.append(", bubbleSchema=");
        sb.append(this.LIZIZ);
        sb.append(", toast=");
        sb.append(this.LIZJ);
        sb.append(", finishedScene=");
        sb.append(this.LIZLLL);
        sb.append(", uid=");
        sb.append(this.LJ);
        sb.append(", replaceType=");
        sb.append(this.LJFF);
        sb.append(", topic=");
        sb.append(this.LJI);
        sb.append(", popup=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1105470elS(Integer num, String str, String str2, String str3, String str4, C1105480elT c1105480elT, int i) {
        ReplaceType replaceType;
        str3 = (i & 16) != 0 ? null : str3;
        if ((i & 32) != 0) {
            replaceType = ReplaceType.F_COIN_FEED;
        } else {
            replaceType = null;
        }
        str4 = (i & 64) != 0 ? null : str4;
        c1105480elT = (i & 128) != 0 ? null : c1105480elT;
        Intrinsics.checkNotNullParameter(replaceType, "replaceType");
        this.LIZ = num;
        this.LIZIZ = "";
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = replaceType;
        this.LJI = str4;
        this.LJII = c1105480elT;
    }
}
