package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oH7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1471060oH7 {

    @SerializedName("productId")
    public final String LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZIZ;

    @SerializedName("imgUrl")
    public final String LIZJ;

    @SerializedName("introductionList")
    public final List<C1471120oHD> LIZLLL;

    @SerializedName("labelList")
    public final List<C1471130oHE> LJ;

    @SerializedName("price")
    public final C1471160oHH LJFF;

    @SerializedName("actionText")
    public final String LJI;

    @SerializedName("isShow")
    public final boolean LJII;

    @SerializedName("jumpSetting")
    public final C1471090oHA LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1471060oH7)) {
            return false;
        }
        C1471060oH7 c1471060oH7 = (C1471060oH7) obj;
        return Intrinsics.areEqual(this.LIZ, c1471060oH7.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1471060oH7.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1471060oH7.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1471060oH7.LIZLLL) && Intrinsics.areEqual(this.LJ, c1471060oH7.LJ) && Intrinsics.areEqual(this.LJFF, c1471060oH7.LJFF) && Intrinsics.areEqual(this.LJI, c1471060oH7.LJI) && this.LJII == c1471060oH7.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c1471060oH7.LJIIIIZZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<C1471120oHD> list = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        List<C1471130oHE> list2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        C1471160oHH c1471160oHH = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c1471160oHH == null ? 0 : c1471160oHH.hashCode())) * 31;
        String str4 = this.LJI;
        int iHashCode7 = (((iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31) + (this.LJII ? 1231 : 1237)) * 31;
        C1471090oHA c1471090oHA = this.LJIIIIZZ;
        return iHashCode7 + (c1471090oHA != null ? c1471090oHA.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MemoryProductInfo(productId=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", imgUrl=");
        sb.append(this.LIZJ);
        sb.append(", introductionList=");
        sb.append(this.LIZLLL);
        sb.append(", labelList=");
        sb.append(this.LJ);
        sb.append(", price=");
        sb.append(this.LJFF);
        sb.append(", actionText=");
        sb.append(this.LJI);
        sb.append(", isShow=");
        sb.append(this.LJII);
        sb.append(", jumpSetting=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1471060oH7() {
        this(null, null, null, null, null, null, null, false, null);
    }

    public C1471060oH7(String str, String str2, String str3, List<C1471120oHD> list, List<C1471130oHE> list2, C1471160oHH c1471160oHH, String str4, boolean z, C1471090oHA c1471090oHA) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = list;
        this.LJ = list2;
        this.LJFF = c1471160oHH;
        this.LJI = str4;
        this.LJII = z;
        this.LJIIIIZZ = c1471090oHA;
    }
}
