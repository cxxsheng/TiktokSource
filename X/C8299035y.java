package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.035y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8299035y {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("ignore_pages")
    public final List<C01NN> LIZIZ;

    @SerializedName("special_pages")
    public final List<C18QL> LIZJ;

    @SerializedName("special_fragment")
    public final List<C319040CVv> LIZLLL;

    @SerializedName("need_report_app_log")
    public final boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8299035y)) {
            return false;
        }
        C8299035y c8299035y = (C8299035y) obj;
        return this.LIZ == c8299035y.LIZ && Intrinsics.areEqual(this.LIZIZ, c8299035y.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c8299035y.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c8299035y.LIZLLL) && this.LJ == c8299035y.LJ;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        List<C01NN> list = this.LIZIZ;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        List<C18QL> list2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<C319040CVv> list3 = this.LIZLLL;
        return ((iHashCode2 + (list3 != null ? list3.hashCode() : 0)) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PageContainerData(enable=");
        sb.append(this.LIZ);
        sb.append(", ignorePages=");
        sb.append(this.LIZIZ);
        sb.append(", specialPages=");
        sb.append(this.LIZJ);
        sb.append(", specialFragment=");
        sb.append(this.LIZLLL);
        sb.append(", needReportAppLog=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C01NN> LIZ() {
        return this.LIZIZ;
    }

    public final List<C319040CVv> LIZIZ() {
        return this.LIZLLL;
    }

    public final List<C18QL> LIZJ() {
        return this.LIZJ;
    }

    public C8299035y() {
        this(false, null, null, null, false);
    }

    public C8299035y(boolean z, List<C01NN> list, List<C18QL> list2, List<C319040CVv> list3, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = list;
        this.LIZJ = list2;
        this.LIZLLL = list3;
        this.LJ = z2;
    }
}
