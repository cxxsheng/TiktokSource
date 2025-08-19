package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cVS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1018670cVS {

    @SerializedName("type")
    public final int LIZ;

    @SerializedName("itemData")
    public final C409000Fu3 LIZIZ;

    @SerializedName("actionInfo")
    public final C1018760cVb LIZJ;

    @SerializedName("trackingParams")
    public final Map<String, Object> LIZLLL;

    @SerializedName("tabKey")
    public final String LJ;

    @SerializedName("tabName")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1018670cVS)) {
            return false;
        }
        C1018670cVS c1018670cVS = (C1018670cVS) obj;
        return this.LIZ == c1018670cVS.LIZ && Intrinsics.areEqual(this.LIZIZ, c1018670cVS.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1018670cVS.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1018670cVS.LIZLLL) && Intrinsics.areEqual(this.LJ, c1018670cVS.LJ) && Intrinsics.areEqual(this.LJFF, c1018670cVS.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31;
        C1018760cVb c1018760cVb = this.LIZJ;
        int iHashCode2 = (iHashCode + (c1018760cVb == null ? 0 : c1018760cVb.hashCode())) * 31;
        Map<String, Object> map = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        String str = this.LJ;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJFF;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ItemInfo(type=");
        sb.append(this.LIZ);
        sb.append(", itemData=");
        sb.append(this.LIZIZ);
        sb.append(", actionInfo=");
        sb.append(this.LIZJ);
        sb.append(", trackingParams=");
        sb.append(this.LIZLLL);
        sb.append(", tabKey=");
        sb.append(this.LJ);
        sb.append(", tabName=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1018760cVb LIZ() {
        return this.LIZJ;
    }

    public final C409000Fu3 LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LJFF;
    }

    public final Map<String, Object> LJ() {
        return this.LIZLLL;
    }

    public final int LJFF() {
        return this.LIZ;
    }

    public C1018670cVS(int i, C409000Fu3 itemData, C1018760cVb c1018760cVb, Map<String, ? extends Object> map, String str, String str2) {
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        this.LIZ = i;
        this.LIZIZ = itemData;
        this.LIZJ = c1018760cVb;
        this.LIZLLL = map;
        this.LJ = str;
        this.LJFF = str2;
    }
}
