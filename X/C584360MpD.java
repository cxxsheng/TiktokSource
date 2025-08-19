package X;

import com.bytedance.android.shopping.mall.feed.help.ECMallGulPrefetch;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MpD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C584360MpD {

    @SerializedName("page_name")
    public final List<String> LIZ;

    @SerializedName("after_wind_vane_page")
    public final List<String> LIZIZ;

    @SerializedName("use_fetch_type")
    public final Integer LIZJ;

    @SerializedName("un_expose_skew")
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C584360MpD)) {
            return false;
        }
        C584360MpD c584360MpD = (C584360MpD) obj;
        return Intrinsics.areEqual(this.LIZ, c584360MpD.LIZ) && Intrinsics.areEqual(this.LIZIZ, c584360MpD.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c584360MpD.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c584360MpD.LIZLLL);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZLLL;
        return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FetchGYLByBehaviorConfig(pageName=");
        sb.append(this.LIZ);
        sb.append(", afterWindVanePage=");
        sb.append(this.LIZIZ);
        sb.append(", useFetchType=");
        sb.append(this.LIZJ);
        sb.append(", unExposeSkew=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZIZ() {
        return this.LIZ;
    }

    public final Integer LIZJ() {
        return this.LIZLLL;
    }

    public C584360MpD() {
        this(null, null, null, 2);
    }

    public final int LIZ(String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Lazy<C584280Mp5> lazy = ECMallGulPrefetch.LJII;
        Integer numLJ = ECMallGulPrefetch.Companion.LIZ().LJ();
        if (numLJ != null && numLJ.intValue() == 1) {
            return 0;
        }
        List<String> list = this.LIZIZ;
        if (list != null && list.contains(pageName)) {
            return 2;
        }
        List<String> list2 = this.LIZ;
        if (list2 == null || !list2.contains(pageName)) {
            return 0;
        }
        return 1;
    }

    public C584360MpD(List<String> list, List<String> list2, Integer num, Integer num2) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = num;
        this.LIZLLL = num2;
    }
}
