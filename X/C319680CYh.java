package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CYh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319680CYh {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName(Constants.PHONE_BRAND)
    public final String LIZIZ;

    @SerializedName("versions")
    public final List<String> LIZJ;

    @SerializedName("common_bl")
    public final List<String> LIZLLL;

    @SerializedName("query_bl")
    public final List<String> LJ;

    @SerializedName("insert_bl")
    public final List<String> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319680CYh)) {
            return false;
        }
        C319680CYh c319680CYh = (C319680CYh) obj;
        return this.LIZ == c319680CYh.LIZ && Intrinsics.areEqual(this.LIZIZ, c319680CYh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c319680CYh.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c319680CYh.LIZLLL) && Intrinsics.areEqual(this.LJ, c319680CYh.LJ) && Intrinsics.areEqual(this.LJFF, c319680CYh.LJFF);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list = this.LIZJ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.LJ;
        int iHashCode4 = (iHashCode3 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<String> list4 = this.LJFF;
        return iHashCode4 + (list4 != null ? list4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MPVisitRomRule(enable=");
        sb.append(this.LIZ);
        sb.append(", brand=");
        sb.append(this.LIZIZ);
        sb.append(", versions=");
        sb.append(this.LIZJ);
        sb.append(", commonBl=");
        sb.append(this.LIZLLL);
        sb.append(", queryBl=");
        sb.append(this.LJ);
        sb.append(", insertBl=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final List<String> LIZLLL() {
        return this.LJ;
    }

    public final List<String> LJ() {
        return this.LIZJ;
    }

    public C319680CYh() {
        this(false, null, null, null, null, null);
    }

    public C319680CYh(boolean z, String str, List<String> list, List<String> list2, List<String> list3, List<String> list4) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = list;
        this.LIZLLL = list2;
        this.LJ = list3;
        this.LJFF = list4;
    }
}
