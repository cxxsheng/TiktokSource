package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mlw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C582330Mlw {

    @SerializedName("enter_type")
    public final Integer LIZ;

    @SerializedName("business_name")
    public final String LIZIZ;

    @SerializedName("rule_name")
    public final String LIZJ;

    @SerializedName("page_name_list")
    public final List<String> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C582330Mlw)) {
            return false;
        }
        C582330Mlw c582330Mlw = (C582330Mlw) obj;
        return Intrinsics.areEqual(this.LIZ, c582330Mlw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c582330Mlw.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c582330Mlw.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c582330Mlw.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.LIZLLL;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MallSearchPitayaRefreshConfig(enter_type=");
        sb.append(this.LIZ);
        sb.append(", mallSearchPitayaBusinessName=");
        sb.append(this.LIZIZ);
        sb.append(", mallSearchPitayaRuleName=");
        sb.append(this.LIZJ);
        sb.append(", pageNameList=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final List<String> LIZLLL() {
        return this.LIZLLL;
    }

    public C582330Mlw() {
        this(0, "", "", null);
    }

    public C582330Mlw(Integer num, String str, String str2, List<String> list) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = list;
    }
}
