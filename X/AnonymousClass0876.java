package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0876, reason: invalid class name */
/* loaded from: classes45.dex */
public final class AnonymousClass0876 {

    @SerializedName("status_code")
    public final Integer LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    @SerializedName("e_marketing_tools")
    public final Boolean LIZJ;

    @SerializedName("desc")
    public final String LIZLLL;

    @SerializedName("marketing_tools")
    public final List<C16ZF> LJ;

    @SerializedName("link_toast_map")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnonymousClass0876)) {
            return false;
        }
        AnonymousClass0876 anonymousClass0876 = (AnonymousClass0876) obj;
        return Intrinsics.areEqual(this.LIZ, anonymousClass0876.LIZ) && Intrinsics.areEqual(this.LIZIZ, anonymousClass0876.LIZIZ) && Intrinsics.areEqual(this.LIZJ, anonymousClass0876.LIZJ) && Intrinsics.areEqual(this.LIZLLL, anonymousClass0876.LIZLLL) && Intrinsics.areEqual(this.LJ, anonymousClass0876.LJ) && Intrinsics.areEqual(this.LJFF, anonymousClass0876.LJFF);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<C16ZF> list = this.LJ;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.LJFF;
        return iHashCode5 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MarketingToolsCheckResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(", eMarketingTools=");
        sb.append(this.LIZJ);
        sb.append(", desc=");
        sb.append(this.LIZLLL);
        sb.append(", marketingTools=");
        sb.append(this.LJ);
        sb.append(", linkToastMap=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final Boolean LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LJFF;
    }

    public final List<C16ZF> LIZLLL() {
        return this.LJ;
    }

    public final Integer LJ() {
        return this.LIZ;
    }

    public AnonymousClass0876() {
        this(0, null, null, null, null, null);
    }

    public AnonymousClass0876(Integer num, String str, Boolean bool, String str2, List<C16ZF> list, String str3) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = bool;
        this.LIZLLL = str2;
        this.LJ = list;
        this.LJFF = str3;
    }
}
